# gufo-xmldsig11

gUFO specification ontology of [XML Signature Syntax and Processing Version 1.1](https://www.w3.org/TR/2013/REC-xmldsig-core1-20130411/), W3C Recommendation 11 April 2013.

Namespace: `https://hiltonroscoe.com/ns/gufo/xmldsig#`

Prefix: `xmldsig`

The Recommendation is the document (`xmldsig:XmlSignatureRecommendation`). A signature value is a quality (`xmldsig:SignatureValue`). The signing is an event (`xmldsig:Signing`). Algorithms are citations of other specifications. XML Signature 2.0 is recorded as the Candidate Recommendation of 24 January 2012 and is not axiomatized.

The signature element narrows `xml1:Element`. The cited edition and the modeled edition are both XML 1.0 Fifth Edition, 26 November 2008. A data object aligns with `xml1:Document` and is not a subclass of it. Canonicalization is the event imported from `gufo-c14n11-20` (`a61e6816a1be1d7c70494e38227f25559147e000`). It is not a document. The Signature element declaration is a type in this namespace. It is not an element, and the structures classes are not redeclared. `gufo-xsd11-structures` stays pinned at `77beeda9d0cd3df1c685ccb9f5488ac4672c5889`. Its components module uses `ValidationRun` and does not declare that class. Importing the validation module, which does declare it, does not repair that document. This ontology does not use the name, does not declare it, and does not import either module.

The clause map is `docs/clause-map.md`.

## Event-B

A classified sentence takes its closure from `https://hiltonroscoe.com/ns/gufo/xmldsig#signature`. That module imports the spine, and the spine imports gUFO, markup, XML 1.0, and `https://hiltonroscoe.com/ns/gufo/c14n#canonicalization`. It does not import Namespaces, XSD structures, XPath, or XML Encryption. A leaf whose clause number is on no class in that module is the one recorded row `xmldsig:EventB-unaddressed`. The registries import `https://hiltonroscoe.com/ns/gufo/eventb-coverage#` and the reasoned modules do not.

Four transitions fit the fragment. Each is its own development, because the after-states differ.

`eventb/reference-generation/` is clause 3.1.1. One data object moves from pending to digested. The carrier is `xmldsig:DigestValue`. The digest algorithm stays a citation.

`eventb/signature-generation/` is clauses 3.1 and 3.1.2. Signing moves from pending to signed only after reference generation and only once the canonical form is available. The carrier is `xmldsig:SignatureValue`. `xmldsig:hasSignatureValue` stays the functional link.

`eventb/reference-validation/` is the section 10 definition of reference validation and clause 3.2.1. The event is enabled when SignedInfo is in canonical form, the content has been identified and transformed, and the generated digest is the same quality as the stated digest.

`eventb/signature-validation/` is clause 3.2.2 and the section 10 definition of signature validation. The event is enabled when the canonical form is the form in use and the computed signature value is the same quality as the stated value. The signature algorithm stays a citation.

Five formulas are recorded because the checker rejects them, and none is weakened to a flag. Clause 3.2.1 fails validation on a digest mismatch, and `generated≠stated` is not Event-B text. Clause 3.1.1 creates a Reference around its parts, and `children ≔ children ∪ {reference}` is not Event-B text. Clause 3.1.2 creates SignedInfo, and `children ≔ children ∪ {signedInfo}` is not Event-B text. The same clause constructs the Signature element, and `children ≔ children ∪ {signature}` is not Event-B text. Clause 4.4.2 deems a signature invalid when an HMAC truncation length is below the larger of half the hash output and 80 bits, and `length<larger` is not Event-B text. HMAC truncation shorter than half the hash would be `length<half`, which is also rejected; that leaf has no closure document, so it stays on the unaddressed row and is not rewritten as a flag.

Not restated, because those developments are already on main: the XML processor pipeline (`gufo-xml1.0` `7cf79420a84b4269eefcb16cccf55d3fd5778bee`), Canonical XML comment exclusion and relative-namespace failure (`gufo-c14n11-20` `d64026b466566262328db81c8875069ad673936a`), schema assessment (`gufo-xsd11-structures` `726b7d1f2539075b5d550c7cb720a14604a2ea3e`), and markup constraints and requirement levels. Namespaces is not imported. XSD structures validation is not imported.

Left in the ontology: the recommendation, the language, the application, the namespace URIs, the syntax elements and their disjointness, the content-model orders, the qualities and their functional links, the event types, the core-validation outcome, the algorithm identifier, the element declaration, and the data object. At most one reference omits its URI. The three signature arrangements are arrangements of individuals that are present together.

Undetermined: the application chooses the transforms, any technique may compute an RFC 6931 output, a same-document signature might be broken by validation, some valid signatures cannot be validated, numeric and octet comparison are both allowed, the data object may be dereferenced or cached, the key may come from KeyInfo or from outside, some implementations reject every HMAC truncation shorter than the full hash, and signer authentication and trust validation are outside core validation.

Camille text under `eventb/` is the source. The Rodin save is generated by `com.hiltonroscoe.gufo:gufo-harness-eventb` and is not committed. The proof is the `eventb / rodin` job.

```bash
./mvnw test
```

Sibling checkouts named by `ci/upstream.lock` must sit next to this repository, or `GUFO_SIBLINGS` must point at their parent directory.
