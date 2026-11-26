# gufo-xmldsig11

gUFO specification ontology of [XML Signature Syntax and Processing Version 1.1](https://www.w3.org/TR/2013/REC-xmldsig-core1-20130411/), W3C Recommendation 11 April 2013.

Namespace: `https://hiltonroscoe.com/ns/gufo/xmldsig#`

Prefix: `xmldsig`

The Recommendation is the document (`xmldsig:XmlSignatureRecommendation`). A signature value is a quality (`xmldsig:SignatureValue`). The signing is an event (`xmldsig:Signing`). Algorithms are citations of other specifications. XML Signature 2.0 is recorded as the Candidate Recommendation of 24 January 2012 and is not axiomatized.

The signature element narrows `xml1:Element`. The cited edition and the modeled edition are both XML 1.0 Fifth Edition, 26 November 2008. A data object aligns with `xml1:Document` and is not a subclass of it. Canonicalization is the event imported from `gufo-c14n11-20` (`a61e6816a1be1d7c70494e38227f25559147e000`). It is not a document. The Signature element declaration is a type in this namespace. It is not an element, and the structures classes are not redeclared. `gufo-xsd11-structures` stays pinned at `77beeda9d0cd3df1c685ccb9f5488ac4672c5889`. Its components module uses `ValidationRun` and does not declare that class. Importing the validation module, which does declare it, does not repair that document. This ontology does not use the name, does not declare it, and does not import either module.

The clause map is `docs/clause-map.md`.

```bash
./mvnw test
```

Sibling checkouts named by `ci/upstream.lock` must sit next to this repository, or `GUFO_SIBLINGS` must point at their parent directory.
