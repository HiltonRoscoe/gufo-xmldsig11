# Clause map

XML Signature Syntax and Processing Version 1.1, W3C Recommendation 11 April 2013.
Namespace `https://hiltonroscoe.com/ns/gufo/xmldsig#`, prefix `xmldsig`.

The document is `xmldsig:XmlSignatureRecommendation`. A signature value is the quality `xmldsig:SignatureValue`. The signing is the event `xmldsig:Signing`. Canonicalization is the imported event `c14n:Canonicalization`, not a document. An element declaration is `xmldsig:signatureElementDeclaration`, a type, not an element. Structures stays pinned at `77beeda9d0cd3df1c685ccb9f5488ac4672c5889` and is not imported: its components module uses ValidationRun without declaring it. Algorithms, and XML Signature 2.0 (Candidate Recommendation 24 January 2012), are citations.

The signature element is a subclass of `xml1:Element`. The cited edition and the modeled edition are both XML 1.0 Fifth Edition, 26 November 2008. A data object aligns with `xml1:Document` and is not a subclass of it.

| Section | Status | Class or record |
| --- | --- | --- |

| `title` | encoded | `xmldsig:XmlSignatureRecommendation` |
| `w3c-recommendation-11-april-2013` | encoded | `xmldsig:XmlSignatureRecommendation` |
| `abstract` | encoded | `xmldsig:XmlSignatureLanguage` |
| `sotd` | recorded | The status section names the Recommendation track and the patent policy. The publication is xmldsig:XmlSignatureRecommendation. The status section adds no signature class. |
| `toc` | recorded | The table of contents is navigation. It states no signature class. |
| `sec-Introduction` | encoded | `xmldsig:XmlSignatureRecommendation` |
| `sec-Editorial` | encoded | `xmldsig:SignatureApplication` |
| `sec-Design` | recorded | The design philosophy explains detached, enveloped, and enveloping signatures. The element is xmldsig:SignatureElement and the octets are xmldsig:DataObject. The philosophy adds no further class. |
| `sec-Versions` | encoded | `xmldsig:SignatureNamespace` |
| `sec-Acknowledgements` | recorded | The acknowledgements name contributors. They state no signature class. |
| `sec-Overview` | recorded | The overview introduces the examples that follow. The element those examples illustrate is xmldsig:SignatureElement. |
| `sec-o-Simple` | recorded | The simple example shows one Signature element and says a set of algorithms must be implemented. The element is xmldsig:SignatureElement. Each algorithm is an xmldsig:AlgorithmIdentifier citing another specification. The example is not a second signature class, and the algorithm is not an OWL implementation of RSA or HMAC. |
| `sec-o-Reference` | recorded | The note on Reference illustrates a reference inside the example. The element is xmldsig:ReferenceElement. The note adds no further class. |
| `sec-o-SignatureProperty` | recorded | The extended example illustrates an Object and a SignatureProperty. The object element is xmldsig:ObjectElement and the properties element is xmldsig:SignaturePropertiesElement. The example adds no further class. |
| `sec-o-Manifest` | recorded | The extended example illustrates an Object and a Manifest. Those elements are xmldsig:ObjectElement and xmldsig:ManifestElement. The example adds no further class. |
| `sec-Processing` | recorded | The processing overview names generation and validation. Generation is the event xmldsig:Signing. Validation is the event xmldsig:CoreValidation. The overview adds no further class. |
| `sec-CoreGeneration` | encoded | `xmldsig:Signing` |
| `sec-ReferenceGeneration` | encoded | `xmldsig:ReferenceGeneration` |
| `sec-SignatureGeneration` | encoded | `xmldsig:Signing` |
| `sec-CoreValidation` | encoded | `xmldsig:CoreValidation` |
| `sec-ReferenceValidation` | encoded | `xmldsig:ReferenceValidation` |
| `sec-SignatureValidation` | encoded | `xmldsig:SignatureValidation` |
| `sec-CoreSyntax` | encoded | `xmldsig:SignatureSyntaxElement` |
| `sec-CryptoBinary` | encoded | `xmldsig:EncodedBinaryValue` |
| `sec-Signature` | encoded | `xmldsig:SignatureElement` |
| `sec-SignatureValue` | encoded | `xmldsig:SignatureValue` |
| `sec-SignedInfo` | encoded | `xmldsig:SignedInfoElement` |
| `sec-CanonicalizationMethod` | encoded | `xmldsig:CanonicalizationMethodElement` |
| `sec-SignatureMethod` | encoded | `xmldsig:SignatureMethodElement` |
| `sec-Reference` | encoded | `xmldsig:ReferenceElement` |
| `sec-URI` | encoded | `xmldsig:ReferenceElement` |
| `sec-ReferenceProcessingModel` | recorded | The reference processing model is a byte and node-set pipeline. The element is xmldsig:ReferenceElement and the generation event is xmldsig:ReferenceGeneration. The pipeline steps are not additional classes, and the digest remains the quality xmldsig:DigestValue. |
| `sec-Same-Document` | recorded | Same-document URI resolution follows RFC 3986 and XPointer and yields a node-set for Canonical XML. The URI is the literal xmldsig:referenceUri on xmldsig:ReferenceElement. The resolution steps are not a second URI class. |
| `sec-Transforms` | encoded | `xmldsig:TransformsElement` |
| `sec-DigestMethod` | encoded | `xmldsig:DigestMethodElement` |
| `sec-DigestValue` | encoded | `xmldsig:DigestValue` |
| `sec-KeyInfo` | encoded | `xmldsig:KeyInfoElement` |
| `sec-KeyName` | recorded | KeyName is a string carried inside xmldsig:KeyInfoElement. The name does not associate a key with a person and is not a second key class. |
| `sec-KeyValue` | encoded | `xmldsig:KeyValueElement` |
| `sec-DSAKeyValue` | recorded | DSAKeyValue spells a DSA public key as defined by FIPS 186-3. The carrying element is xmldsig:KeyValueElement. DSA is cited and is not an OWL implementation. |
| `sec-RSAKeyValue` | recorded | RSAKeyValue spells an RSA public key as defined by RFC 3447. The carrying element is xmldsig:KeyValueElement. RSA is cited and is not an OWL implementation. The signature value remains the quality xmldsig:SignatureValue. |
| `sec-ECKeyValue` | recorded | ECKeyValue requires the named curve identified by OID 1.2.840.10045.3.1.7 and uncompressed point conversion. Those conversions are cited from the elliptic-curve specifications. The carrying element is xmldsig:KeyValueElement. ECDSA is not implemented in OWL. |
| `sec-ECParameters` | recorded | Explicit curve parameters are an optional encoding inside ECKeyValue. The carrying element is xmldsig:KeyValueElement. The parameter arithmetic is not an OWL class. |
| `sec-RFC4050Compat` | recorded | RFC 4050 compatibility is a citation of that key encoding. The carrying element is xmldsig:KeyValueElement. The encoding is not a second key class. |
| `sec-RetrievalMethod` | recorded | RetrievalMethod names a way to fetch key information. The carrying element is xmldsig:KeyInfoElement. The fetch procedure is not a class. |
| `sec-X509Data` | recorded | X509Data groups certificates as profiled by RFC 5280. The carrying element is xmldsig:KeyInfoElement. Certificate path building is not a class in this ontology. |
| `dname-encrules` | recorded | Distinguished-name encoding follows the rules cited for X.509 names. The carrying element is xmldsig:KeyInfoElement. The encoding rules are not a class. |
| `sec-PGPData` | recorded | PGPData carries OpenPGP key material cited from the OpenPGP specification. The carrying element is xmldsig:KeyInfoElement. OpenPGP is not implemented here. |
| `sec-SPKIData` | recorded | SPKIData carries an SPKI key cited from that specification. The carrying element is xmldsig:KeyInfoElement. SPKI is not implemented here. |
| `sec-MgmtData` | recorded | MgmtData is the legacy key-management element. The carrying element is xmldsig:KeyInfoElement. The element adds no cryptographic class. |
| `sec-keyconvenance` | recorded | EncryptedKey and DerivedKey are defined by XML Encryption 1.1 of 11 April 2013. They are citations. The carrying element is xmldsig:KeyInfoElement. Encryption is not implemented here. |
| `sec-DEREncodedKeyValue` | recorded | DEREncodedKeyValue carries a DER-encoded public key. The carrying element is xmldsig:KeyInfoElement. ASN.1 encoding is not an OWL class. |
| `sec-KeyInfoReference` | recorded | KeyInfoReference must dereference to a KeyInfo element. The carrying element is xmldsig:KeyInfoElement. The dereference procedure is not a second key class. |
| `sec-Object` | encoded | `xmldsig:ObjectElement` |
| `sec-AdditionalSyntax` | recorded | The additional-syntax overview introduces manifests, properties, processing instructions, and comments. The elements are xmldsig:ManifestElement and xmldsig:SignaturePropertiesElement. |
| `sec-Manifest` | encoded | `xmldsig:ManifestElement` |
| `sec-SignatureProperties` | encoded | `xmldsig:SignaturePropertiesElement` |
| `sec-PI` | recorded | Processing instructions inside signature elements are character-level syntax. They are not a class beside xmldsig:SignatureSyntaxElement. |
| `sec-comments` | recorded | Comments inside signature elements are character-level syntax. They are not a class beside xmldsig:SignatureSyntaxElement. |
| `sec-Algorithms` | encoded | `xmldsig:AlgorithmIdentifier` |
| `sec-AlgID` | encoded | `xmldsig:AlgorithmIdentifier` |
| `sec-MessageDigests` | recorded | SHA-256 is required and SHA-1 is required only for compatibility, both as specified by FIPS 180-3. The digest octets are the quality xmldsig:DigestValue. This ontology does not implement SHA-256 or SHA-1. |
| `sec-SHA-1` | recorded | SHA-1 is the FIPS 180-3 digest required only for compatibility. The digest is xmldsig:DigestValue. The hash is not implemented in OWL. |
| `sec-SHA-224` | recorded | SHA-224 is the FIPS 180-3 digest named as an identifier. The digest is xmldsig:DigestValue. The hash is not implemented in OWL. |
| `sec-SHA-256` | recorded | SHA-256 is the FIPS 180-3 digest this Recommendation requires. The digest is xmldsig:DigestValue. The hash is not implemented in OWL. |
| `sec-SHA-384` | recorded | SHA-384 is the FIPS 180-3 digest named as an identifier. The digest is xmldsig:DigestValue. The hash is not implemented in OWL. |
| `sec-SHA-512` | recorded | SHA-512 is the FIPS 180-3 digest named as an identifier. The digest is xmldsig:DigestValue. The hash is not implemented in OWL. |
| `sec-MACs` | recorded | Message authentication codes are named by xmldsig:SignatureMethodElement. HMAC, the code this section introduces, is RFC 2104 and is not implemented in OWL. |
| `sec-HMAC` | recorded | HMAC is RFC 2104. A truncation shorter than half the hash output, and shorter than 80 bits, invalidates a signature. That check is not an OWL hash. The signature value is the quality xmldsig:SignatureValue and the signing is the event xmldsig:Signing. |
| `sec-SignatureAlg` | recorded | Signature algorithms are URIs on xmldsig:SignatureMethodElement. DSA, RSA, and ECDSA are citations of FIPS 186-3 and RFC 3447. None is implemented in OWL. |
| `sec-DSA` | recorded | DSA is FIPS 186-3. The identifier sits on xmldsig:SignatureMethodElement. The algorithm is not implemented in OWL. The signature value is the quality xmldsig:SignatureValue. |
| `security-considerations-regarding-dsa-key-sizes` | recorded | The DSA key-size note cites the key-length guidance used with FIPS 186-3. DSA is not implemented in OWL. The signature value is the quality xmldsig:SignatureValue. |
| `sec-PKCS1` | recorded | RSA with PKCS#1 v1.5 is RFC 3447. The identifier sits on xmldsig:SignatureMethodElement. RSA is not implemented in OWL. The signature value is the quality xmldsig:SignatureValue. |
| `security-considerations-regarding-rsa-key-sizes` | recorded | The RSA key-size note cites NIST SP 800-57. RSA is RFC 3447 and is not implemented in OWL. The signature value is the quality xmldsig:SignatureValue. |
| `sec-ECDSA` | recorded | ECDSA is FIPS 186-3. The identifier sits on xmldsig:SignatureMethodElement. ECDSA is not implemented in OWL. The signature value is the quality xmldsig:SignatureValue. |
| `sec-c14nAlg` | recorded | The canonicalization algorithms are the three methods in the following subsections. Canonical XML 1.1 and Exclusive XML Canonicalization are the imported events c14n:InclusiveCanonicalization and c14n:ExclusiveCanonicalization. Canonical XML 1.0 is a citation. None is a subclass of a document. |
| `sec-Canonical` | recorded | Canonical XML 1.0 of 15 March 2001 is required by its identifier. gufo-c14n11-20 models Canonical XML 1.1 of 2 May 2008 as c14n:InclusiveCanonicalization and does not model 15 March 2001. The 1.0 method is an xmldsig:AlgorithmIdentifier. It is not that inclusive event and not a document class. |
| `sec-Canonical11` | recorded | Canonical XML 1.1 of 2 May 2008 is required by its identifier. The event is c14n:InclusiveCanonicalization in the imported module. This ontology does not restate the octet procedure and does not declare a second canonicalization class. Canonicalization is an event, not a subclass of a document. |
| `sec-ExcC14N10` | recorded | Exclusive XML Canonicalization 1.0 of 18 July 2002 is required by its identifier. The event is c14n:ExclusiveCanonicalization in the imported module. This ontology does not restate the octet procedure and does not declare a second canonicalization class. |
| `sec-TransformAlg` | recorded | Transform algorithms are URIs listed by xmldsig:TransformsElement. Each algorithm is a citation. The list element is not the transform computation. |
| `sec-Canonicalization` | recorded | The canonicalization transform applies one of the canonicalization methods to a node-set. The 2 May 2008 method is the event c14n:InclusiveCanonicalization. The transform steps are not restated and the event is not a document. |
| `sec-Base-64` | recorded | The Base64 transform is the encoding named by RFC 2045. The encoded octets are the quality xmldsig:EncodedBinaryValue. The transform steps are not a second encoding class. |
| `sec-XPath` | recorded | XPath filtering cites XPath 1.0 of 16 November 1999 and the XML-Signature XPath Filter 2.0 Recommendation of 8 November 2002. The transform list is xmldsig:TransformsElement. This ontology does not implement an XPath expression evaluator. |
| `sec-EnvelopedSignature` | recorded | The enveloped-signature transform removes the Signature element in the same way as a stated XPath expression. The transform list is xmldsig:TransformsElement and the element removed is xmldsig:SignatureElement. The tree edit is not a class. |
| `sec-XSLT` | recorded | The XSLT transform cites XSLT 1.0 of 16 November 1999. The transform list is xmldsig:TransformsElement. This ontology does not implement a stylesheet. |
| `sec-XML-Canonicalization` | recorded | The canonicalization considerations introduce the syntax constraints that follow. The canonicalization event is the imported c14n:Canonicalization. This section adds no document subclass. |
| `sec-XML-1` | recorded | XML 1.0 syntax constraints on what is signed are character-level constraints of the Fifth Edition. The signature element is already xmldsig:SignatureSyntaxElement, a subclass of xml1:Element. The constraints are not a second element class. |
| `sec-DOM-SAX` | recorded | A DOM or SAX verifier must be given an XML canonicalization so it can re-serialize the signed octets. The 2 May 2008 method is the event c14n:InclusiveCanonicalization. The DOM and SAX steps are not classes. |
| `sec-NamespaceContext` | recorded | Namespace context for a portable signature is a constraint on the signed node-set. The namespace recommendation is cited and not imported, because this ontology declares no expanded-name class. The signature element remains xmldsig:SignatureElement. |
| `sec-Security` | recorded | The security overview introduces the considerations that follow. It does not add a class beside xmldsig:Signing and xmldsig:SignatureValue. |
| `sec-Security-Transforms` | recorded | The transform security overview introduces the three notes that follow. The transform list is xmldsig:TransformsElement. The notes add no cryptographic class. |
| `sec-Secure` | recorded | Only what is signed is secure is guidance about which octets xmldsig:Signing covers. The guidance is not a second signing class. |
| `sec-Seen` | recorded | Only what is seen should be signed is guidance about the octets a signer intends. The signing remains the event xmldsig:Signing. The guidance is not a class. |
| `sec-See` | recorded | Documents that signature applications operate on must be in Unicode NFC, as defined by the normalization cited there. The application is xmldsig:SignatureApplication and the signing is xmldsig:Signing. Normalization is not a class. |
| `sec-Check` | recorded | Checking the security model is guidance for an application that performs xmldsig:Signing. The guidance is not a second application class. |
| `sec-KeyLength` | recorded | Key lengths, algorithms, and certificates are chosen from the cited specifications, including FIPS 186-3 and RFC 5280. They are not implemented in OWL. The signature value is the quality xmldsig:SignatureValue. |
| `sec-Errors` | recorded | Error messages are application behavior of xmldsig:SignatureApplication. A failed check is the situation xmldsig:FailedCoreValidation. The message text is not a class. |
| `sec-Schema` | encoded | `xmldsig:signatureElementDeclaration` |
| `sec-xsdSchema` | encoded | `xmldsig:signatureElementDeclaration` |
| `sec-rngSchema` | recorded | The RELAX NG schema is an alternative spelling of the same signature element. The element declaration this ontology uses is xmldsig:signatureElementDeclaration, the XSD powertype. RELAX NG is not a second declaration class. |
| `sec-Definitions` | encoded | `xmldsig:DataObject` |
| `references` | recorded | The references annex points at the normative and informative lists. Each cited publication is recorded in ontology/citations.ttl. The annex adds no signature class. |
| `normative-references` | recorded | The normative references name the editions recorded in ontology/citations.ttl. XML 1.0 Fifth Edition is imported. Canonical XML 1.1 is the imported event. XSD 1.0 structures is cited against the 5 April 2012 ontology. Algorithms stay citations. |
| `informative-references` | recorded | The informative references include the Second Edition of 10 June 2008. That edition is recorded in ontology/citations.ttl and is not a second signature class. |
