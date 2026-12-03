package com.hiltonroscoe.gufo.xmldsig11;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille text is the Event-B source. The test generates the Rodin save.
 * {@link EventBText} reads that save, rejects a formula outside the fragment,
 * and checks the coverage-row guards and actions. The walks check the four
 * laws: one digest is calculated, one signature value is calculated, a
 * reference matches when the digest qualities are the same, and a signature
 * confirms when the signature qualities are the same.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final String CLOSURE = "https://hiltonroscoe.com/ns/gufo/xmldsig#signature";
    private static final String SPINE = "https://hiltonroscoe.com/ns/gufo/xmldsig#";
    private static final Pattern RATIONALE = Pattern.compile("ebcov:rationale \"([^\"]*)\"");

    @Test
    void reasonedModulesDoNotNameTheEventBVocabulary() throws Exception {
        for (String file : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/signature.ttl",
                "ontology/alignment.ttl",
                "ontology/examples.ttl",
                "ontology/citations.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl",
                "cq/signature-cq.ttl",
                "cq/citations-cq.ttl")) {
            String text = Files.readString(ROOT.resolve(file), StandardCharsets.UTF_8);
            assertFalse(text.contains(VOCABULARY), file);
            assertFalse(text.contains("eventb/"), file);
        }
    }

    @Test
    void registriesDoNotImportTheClosure() throws Exception {
        try (var paths = Files.list(ROOT.resolve("eventb"))) {
            for (Path file : paths.filter(path -> path.toString().endsWith(".ttl")).toList()) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertTrue(text.contains("owl:imports <" + VOCABULARY + ">"), file.toString());
                assertFalse(text.contains("owl:imports <" + CLOSURE + ">"), file.toString());
                assertFalse(text.contains("owl:imports <" + SPINE + ">"), file.toString());
                Matcher rationales = RATIONALE.matcher(text);
                assertTrue(rationales.find(), file.toString());
                rationales.reset();
                while (rationales.find()) {
                    assertTrue(rationales.group(1).startsWith("event: "), file + " " + rationales.group(1));
                }
            }
        }
    }

    @Test
    void rejectedFormulasStayRejected() {
        var inequality = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parsePredicate("generated\u2260stated"));
        assertTrue(inequality.getMessage().contains("not Event-B text"), inequality.getMessage());
        var union = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parseAssignment("children \u2254 children \u222A {reference}"));
        assertTrue(union.getMessage().contains("not Event-B text"), union.getMessage());
        var lessThan = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parsePredicate("length<half"));
        assertTrue(lessThan.getMessage().contains("not Event-B text"), lessThan.getMessage());
        var bound = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parsePredicate("length<larger"));
        assertTrue(bound.getMessage().contains("not Event-B text"), bound.getMessage());
    }

    @Test
    void digestRowsMatchTheRodinText() throws Exception {
        walk(
                "eventb/reference-generation",
                "eventb/reference-generation-coverage.ttl",
                "ReferenceGeneration_flag.bum",
                "digest",
                "digested",
                "digestTaken",
                List.of(
                        "xmldsig:EventB-digest-data",
                        "xmldsig:EventB-digest-phase",
                        "xmldsig:EventB-digest",
                        "xmldsig:EventB-digest-flag",
                        "xmldsig:EventB-digest-glue",
                        "xmldsig:EventB-digest-taken"),
                "phase=digested\u21D4digestTaken=TRUE",
                List.of("phase=pending", "data\u2208DataObject"));
    }

    @Test
    void signatureRowsMatchTheRodinText() throws Exception {
        walk(
                "eventb/signature-generation",
                "eventb/signature-generation-coverage.ttl",
                "SignatureGeneration_flag.bum",
                "sign",
                "signed",
                "valueTaken",
                List.of(
                        "xmldsig:EventB-sign-phase",
                        "xmldsig:EventB-sign",
                        "xmldsig:EventB-sign-flag",
                        "xmldsig:EventB-sign-glue",
                        "xmldsig:EventB-value-taken"),
                "phase=signed\u21D4valueTaken=TRUE",
                List.of("phase=pending", "references\u2208BOOL", "references=TRUE",
                        "canonical\u2208BOOL", "canonical=TRUE"));
    }

    @Test
    void referenceValidationRowsMatchTheRodinText() throws Exception {
        walk(
                "eventb/reference-validation",
                "eventb/reference-validation-coverage.ttl",
                "ReferenceValidation_flag.bum",
                "match",
                "matched",
                "digestMatched",
                List.of(
                        "xmldsig:EventB-match-digest",
                        "xmldsig:EventB-match-phase",
                        "xmldsig:EventB-match",
                        "xmldsig:EventB-match-flag",
                        "xmldsig:EventB-match-glue",
                        "xmldsig:EventB-digest-matched"),
                "phase=matched\u21D4digestMatched=TRUE",
                List.of("phase=pending", "generated\u2208DigestValue", "stated\u2208DigestValue",
                        "generated=stated", "identified\u2208BOOL", "identified=TRUE",
                        "transformed\u2208BOOL", "transformed=TRUE",
                        "canonical\u2208BOOL", "canonical=TRUE"));
    }

    @Test
    void signatureValidationRowsMatchTheRodinText() throws Exception {
        walk(
                "eventb/signature-validation",
                "eventb/signature-validation-coverage.ttl",
                "SignatureValidation_flag.bum",
                "confirm",
                "confirmed",
                "valueMatched",
                List.of(
                        "xmldsig:EventB-confirm-value",
                        "xmldsig:EventB-confirm-phase",
                        "xmldsig:EventB-confirm",
                        "xmldsig:EventB-confirm-flag",
                        "xmldsig:EventB-confirm-glue",
                        "xmldsig:EventB-value-matched"),
                "phase=confirmed\u21D4valueMatched=TRUE",
                List.of("phase=pending", "computed\u2208SignatureValue", "stated\u2208SignatureValue",
                        "computed=stated", "canonical\u2208BOOL", "canonical=TRUE"));
    }

    private static void walk(
            String development,
            String registryPath,
            String concreteFile,
            String event,
            String after,
            String flag,
            List<String> ids,
            String glue,
            List<String> guards) throws Exception {
        Path project = CamilleProject.generate(ROOT.resolve(development));
        String registry = Files.readString(ROOT.resolve(registryPath), StandardCharsets.UTF_8);
        Set<String> found = EventBText.check(project, registry, "xmldsig:EventB-");
        for (String id : ids) {
            assertTrue(found.contains(id), id);
        }
        Map<String, ElementSpec> concrete = components(project.resolve(concreteFile));
        assertEquals(glue, concrete.get("glue").predicate);
        assertEquals(guards, concrete.get(event).guards);
        assertEquals(event, concrete.get(event).refines);
        String machine = Files.readString(project.resolve(concreteFile), StandardCharsets.UTF_8);
        assertFalse(machine.contains("\u2260"));
        assertFalse(machine.contains("\u222A"));
        State start = apply(new State("pending", false), concrete.get("INITIALISATION").actions, flag);
        Set<State> seen = new LinkedHashSet<>();
        ArrayDeque<State> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            State state = pending.remove();
            if (!seen.add(state)) {
                continue;
            }
            assertTrue(state.phase.equals(after) == state.flag, state.toString());
            if (enabled(concrete.get(event), state)) {
                pending.add(apply(state, concrete.get(event).actions, flag));
            }
        }
        assertEquals(Set.of(new State("pending", false), new State(after, true)), seen);
    }

    private static boolean enabled(ElementSpec event, State state) {
        for (String guard : event.guards) {
            if (guard.startsWith("phase=")) {
                if (!state.phase.equals(guard.substring("phase=".length()))) {
                    return false;
                }
            } else if (guard.contains("\u2208") || guard.contains("=")) {
                continue;
            } else {
                throw new AssertionError("unparsed guard " + guard);
            }
        }
        return true;
    }

    private static State apply(State state, List<String> actions, String flag) {
        State current = state;
        for (String action : actions) {
            if (action.startsWith("phase \u2254 ")) {
                current = new State(action.substring("phase \u2254 ".length()), current.flag);
            } else if (action.equals(flag + " \u2254 FALSE")) {
                current = new State(current.phase, false);
            } else if (action.equals(flag + " \u2254 TRUE")) {
                current = new State(current.phase, true);
            } else {
                throw new AssertionError("unparsed action " + action);
            }
        }
        return current;
    }

    private static Map<String, ElementSpec> components(Path file) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        Document document = factory.newDocumentBuilder().parse(file.toFile());
        Map<String, ElementSpec> specs = new LinkedHashMap<>();
        collect(document.getDocumentElement(), specs);
        return specs;
    }

    private static void collect(Element element, Map<String, ElementSpec> specs) {
        String label = element.getAttribute("org.eventb.core.label");
        String identifier = element.getAttribute("org.eventb.core.identifier");
        String name = !label.isBlank() ? label : identifier;
        if (!name.isBlank() && element.hasAttribute("org.eventb.core.predicate")
                && element.getTagName().endsWith(".invariant")) {
            specs.put(name, new ElementSpec(element.getAttribute("org.eventb.core.predicate"), List.of(), List.of(), ""));
        } else if (!name.isBlank() && element.getTagName().endsWith(".event")) {
            specs.put(name, eventSpec(element));
        }
        NodeList children = element.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child instanceof Element nested) {
                collect(nested, specs);
            }
        }
    }

    private static ElementSpec eventSpec(Element event) {
        List<String> guards = new ArrayList<>();
        List<String> actions = new ArrayList<>();
        String refines = "";
        NodeList children = event.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (!(child instanceof Element nested)) {
                continue;
            }
            if (nested.getTagName().endsWith(".guard")) {
                guards.add(nested.getAttribute("org.eventb.core.predicate"));
            } else if (nested.getTagName().endsWith(".action")) {
                actions.add(nested.getAttribute("org.eventb.core.assignment"));
            } else if (nested.getTagName().endsWith(".refinesEvent")) {
                refines = nested.getAttribute("org.eventb.core.target");
            }
        }
        return new ElementSpec("", guards, actions, refines);
    }

    private record State(String phase, boolean flag) {
    }

    private record ElementSpec(String predicate, List<String> guards, List<String> actions, String refines) {
    }
}
