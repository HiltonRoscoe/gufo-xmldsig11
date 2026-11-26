package com.hiltonroscoe.gufo.xmldsig11;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Citation records. This is the only gate that loads the citation vocabulary.
 * A cited edition that differs from the modeled edition is not an import.
 * XML Signature 2.0 stays a Candidate Recommendation of 24 January 2012.
 */
class CitationGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xmldsig#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String CITATION = "https://hiltonroscoe.com/ns/gufo/citation#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void citationsPassTheGate() throws Exception {
        Path citations = ROOT.resolve("ontology/citations.ttl");
        String text = Files.readString(citations, StandardCharsets.UTF_8);
        assertEquals(Set.of(CITATION, MARKUP), importIris(citations));
        assertTrue(text.contains("Candidate Recommendation 24 January 2012"));
        assertTrue(text.contains("XML Signature Syntax and Processing Version 2.0"));
        assertFalse(text.contains("cit:citedEdition a owl:"));
        assertFalse(text.contains("cit:modeledBy a owl:"));
        assertFalse(text.contains("cit:modeledEdition a owl:"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsdstr#>"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsdstr#components>"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsddt#>"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#>"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/c14n#canonicalization>"));

        Path markup = sibling("gufo-markup", "ontology", "foundational.ttl");
        Path citation = sibling("gufo-citation", "ontology", "gufo-citation.ttl");
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);
        assertTrue(Files.isRegularFile(citation), "sibling ontology is required and was not found: " + citation);

        var cqs = CqCatalog.read(ROOT.resolve("cq/citations-cq.ttl"));
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("core2-recorded"), ids.toString());
        assertTrue(ids.contains("xml-editions-match"), ids.toString());
        assertTrue(ids.contains("c14n11-editions-match"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var gate = new Gate(NS, List.of(citations), List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(CITATION, citation)),
                List.of(Bundled.gufoShapes()), cqs, null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static Set<String> importIris(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        int start = text.indexOf("owl:imports");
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
}
