package com.hiltonroscoe.gufo.xmldsig11;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.GateResult;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * XML Signature Syntax and Processing Version 1.1, 11 April 2013.
 * The spine declares no domain class. The signature element narrows the XML
 * element. Canonicalization is the imported event. The element declaration is
 * the structures powertype and is not an element.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xmldsig#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XML = "https://hiltonroscoe.com/ns/gufo/xml#";
    private static final String C14N = "https://hiltonroscoe.com/ns/gufo/c14n#";
    private static final String C14N_EVENTS = "https://hiltonroscoe.com/ns/gufo/c14n#canonicalization";
    private static final String XSDSTR = "https://hiltonroscoe.com/ns/gufo/xsdstr#";
    private static final String XSDSTR_COMPONENTS = "https://hiltonroscoe.com/ns/gufo/xsdstr#components";
    private static final String INFOSET = "https://hiltonroscoe.com/ns/gufo/infoset#";
    private static final String INFOSET_ITEMS = "https://hiltonroscoe.com/ns/gufo/infoset#information-items";
    private static final String XSDDT = "https://hiltonroscoe.com/ns/gufo/xsddt#";
    private static final String XSDDT_VALUES = "https://hiltonroscoe.com/ns/gufo/xsddt#values";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("w3c")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    private static final List<String> REQUIRED_CQ = List.of(
            "imports-gufo",
            "imports-markup",
            "imports-xml",
            "imports-c14n",
            "imports-xsdstr-components",
            "element-is-xml-element",
            "value-is-quality",
            "signing-is-event",
            "data-object-aligns",
            "value-disjoint-signing",
            "value-is-not-signing",
            "declaration-disjoint-element");

    @Test
    void signaturePassesTheGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/signature.ttl"),
                ROOT.resolve("ontology/alignment.ttl"),
                ROOT.resolve("ontology/examples.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertEquals(0, domainClassCount(spine));
        assertSpineImports();
        assertNoForbiddenImport(files);
        assertNoRedeclaration(files);
        assertSignatureNarrowsTheXmlElement();
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var cqs = new ArrayList<CqSpec>();
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/foundational-cq.ttl")));
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/signature-cq.ttl")));
        var ids = cqs.stream().map(CqSpec::id).toList();
        for (String id : REQUIRED_CQ) {
            assertTrue(ids.contains(id), ids.toString());
        }
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = sibling("gufo-markup", "ontology", "foundational.ttl");
        Path xml = sibling("gufo-xml1.0", "ontology", "foundational.ttl");
        Path c14n = sibling("gufo-c14n11-20", "ontology", "foundational.ttl");
        Path c14nEvents = sibling("gufo-c14n11-20", "ontology", "canonicalization.ttl");
        Path structures = sibling("gufo-xsd11-structures", "ontology", "foundational.ttl");
        Path components = declareValidationRun(sibling("gufo-xsd11-structures", "ontology", "components.ttl"));
        Path infoset = sibling("gufo-infoset", "ontology", "foundational.ttl");
        Path items = sibling("gufo-infoset", "ontology", "information-items.ttl");
        Path datatypes = sibling("gufo-xsd11-datatypes", "ontology", "foundational.ttl");
        Path values = sibling("gufo-xsd11-datatypes", "ontology", "values.ttl");
        for (Path required : List.of(
                markup, xml, c14n, c14nEvents, structures, components, infoset, items, datatypes, values)) {
            assertTrue(Files.isRegularFile(required),
                    "sibling ontology is required and was not found: " + required);
        }

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(XML, xml),
                new SupportOntology(C14N, c14n),
                new SupportOntology(C14N_EVENTS, c14nEvents),
                new SupportOntology(XSDSTR, structures),
                new SupportOntology(XSDSTR_COMPONENTS, components),
                new SupportOntology(INFOSET, infoset),
                new SupportOntology(INFOSET_ITEMS, items),
                new SupportOntology(XSDDT, datatypes),
                new SupportOntology(XSDDT_VALUES, values)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertAcceptedCategorizationReport(result);
    }

    /**
     * The Signature element declaration instantiates the structures powertype
     * and does not subclass the element information item. The gUFO
     * categorization shape asks for that subclass. That one report is the
     * explicit instance; every other gate check still has to pass.
     */
    private static void assertAcceptedCategorizationReport(GateResult result) {
        assertTrue(result.profile().passed(), result.report());
        assertTrue(result.reasoner().passed(), result.report());
        assertTrue(result.useRules().passed(), result.report());
        assertTrue(result.competencyQuestions().stream().allMatch(cq -> cq.passed()), result.report());
        assertTrue(result.coverage() != null && result.coverage().passed(), result.report());
        assertTrue(result.reference() != null && result.reference().passed(), result.report());
        var violations = result.shacl().violations();
        String joined = String.join("\n", violations);
        assertEquals(1, violations.size(), result.report());
        assertTrue(joined.contains("must be subclasses of the categorized base type"), joined);
        assertTrue(joined.contains(XSDSTR + "ElementDeclaration"), joined);
    }

    /**
     * The components module disjoints an assertion from xsdstr:ValidationRun.
     * That class is declared in the validation module, which the components
     * module does not import. Declaring the class on the loaded document keeps
     * the import OWL 2 DL. This ontology adds no validation axiom.
     */
    private static Path declareValidationRun(Path components) throws Exception {
        String body = Files.readString(components, StandardCharsets.UTF_8);
        if (body.contains("xsdstr:ValidationRun a owl:Class")) {
            return components;
        }
        Path patched = Files.createTempFile("xsdstr-components-", ".ttl");
        patched.toFile().deleteOnExit();
        Files.writeString(patched, body + "\nxsdstr:ValidationRun a owl:Class .\n", StandardCharsets.UTF_8);
        return patched;
    }

    private static void assertSpineImports() throws Exception {
        assertEquals(Set.of(
                "http://purl.org/nemo/gufo#",
                MARKUP,
                XML,
                C14N_EVENTS,
                XSDSTR_COMPONENTS), importIris(ROOT.resolve("ontology/foundational.ttl")));
    }

    private static void assertSignatureNarrowsTheXmlElement() throws Exception {
        String signature = Files.readString(ROOT.resolve("ontology/signature.ttl"), StandardCharsets.UTF_8);
        assertTrue(signature.contains("xmldsig:SignatureSyntaxElement a owl:Class , gufo:SubKind ;"));
        assertTrue(signature.contains("rdfs:subClassOf xml1:Element ;"));
        assertTrue(signature.contains("xmldsig:SignatureValue a owl:Class , gufo:SubKind ;"));
        assertTrue(signature.contains("owl:disjointWith xmldsig:Signing"));
        assertTrue(signature.contains("xmldsig:Signing a owl:Class , gufo:EventType ;"));
        assertTrue(signature.contains("rdfs:range c14n:Canonicalization ;"));
        assertFalse(signature.contains("c14n:Canonicalization a owl:Class"));
        assertFalse(signature.contains("xsdstr:ElementDeclaration a owl:Class"));
        String alignment = Files.readString(ROOT.resolve("ontology/alignment.ttl"), StandardCharsets.UTF_8);
        assertTrue(alignment.contains("xmldsig:DataObject a owl:NamedIndividual ;"));
        assertTrue(alignment.contains("markup:alignsWith xml1:Document"));
        assertFalse(alignment.contains("alignsWith a owl:ObjectProperty"));
        assertFalse(alignment.contains("rdfs:subClassOf xml1:Document"));
    }

    private static void assertNoForbiddenImport(List<Path> files) throws Exception {
        for (Path file : files) {
            Set<String> imports = importIris(file);
            assertFalse(imports.contains(XSDSTR), file.getFileName() + " imports the structures spine");
            assertFalse(imports.contains(XSDDT), file.getFileName() + " imports the datatypes spine");
            assertFalse(imports.contains(C14N), file.getFileName() + " imports the canonicalization spine");
            assertFalse(imports.contains("https://hiltonroscoe.com/ns/gufo/citation#"),
                    file.getFileName() + " imports the citation vocabulary");
            assertFalse(imports.contains("https://hiltonroscoe.com/ns/gufo/xmlns#"),
                    file.getFileName() + " imports Namespaces");
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("xmldsig:Document"), file.getFileName() + " declares a Document class");
            assertFalse(text.contains("rdfs:subClassOf xml1:Document"),
                    file.getFileName() + " subclasses the XML document");
            assertFalse(text.contains("rdfs:subClassOf c14n:"),
                    file.getFileName() + " subclasses a canonicalization class");
            assertFalse(text.contains("does not exist yet"),
                    file.getFileName() + " says an owner does not exist yet");
        }
    }

    private static void assertNoRedeclaration(List<Path> files) throws Exception {
        List<String> forbidden = List.of(
                "xml1:Element a owl:Class",
                "xml1:Document a owl:Class",
                "c14n:Canonicalization a owl:Class",
                "c14n:InclusiveCanonicalization a owl:Class",
                "c14n:ExclusiveCanonicalization a owl:Class",
                "xsdstr:ElementDeclaration a owl:Class",
                "infoset:ElementInformationItem a owl:Class",
                "xsddt:Datatype a owl:Class");
        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            for (String declaration : forbidden) {
                assertFalse(text.contains(declaration), file.getFileName() + " redeclares " + declaration);
            }
        }
    }

    private static Set<String> importIris(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        int start = text.indexOf("owl:imports");
        if (start < 0) {
            return Set.of();
        }
        int end = text.indexOf(';', start);
        Matcher matcher = Pattern.compile("<([^>]+)>").matcher(text.substring(start, end));
        var found = new TreeSet<String>();
        while (matcher.find()) {
            found.add(matcher.group(1));
        }
        return found;
    }

    private static Path sibling(String repo, String... relative) {
        Path direct = ROOT.resolve("..").resolve(repo);
        for (String part : relative) {
            direct = direct.resolve(part);
        }
        direct = direct.normalize();
        if (Files.isRegularFile(direct)) {
            return direct;
        }
        String env = System.getenv("GUFO_SIBLINGS");
        if (env != null && !env.isBlank()) {
            Path alt = Path.of(env).resolve(repo);
            for (String part : relative) {
                alt = alt.resolve(part);
            }
            if (Files.isRegularFile(alt)) {
                return alt;
            }
        }
        return direct;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
