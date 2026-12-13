# sw-markdown
A Smallworld product to read and write markdown files

`md_heading.new()` creates a heading; call `heading.set_level(2)` to set its level using a Magik integer.

`md_document.new()` creates a document. Call `document.append_child(heading)` to append an existing wrapped Markdown node; an appended node is moved from its previous parent.

`md_parser.new().parse(markdown)` parses a Magik string into an `md_document`.
`md_markdown_renderer.new().render(document)` renders an `md_document` as a Magik string.
Rendering produces equivalent Markdown but may normalize its formatting.

Load the `sw_markdown` Magik module to read and write files:

- `md_markdown.read_document_file(filename)` reads a UTF-8 text file and returns an `md_document`.
- `md_markdown.write_document_file(filename, document)` renders an `md_document` and writes UTF-8 text.

The module requires the `com.fvh.sw.markdown.markdown` Java bundle, which provides the parser, document, and renderer exemplars.




# building the Java product
- Run `build.bat` in `sw_markdown_prd\java\markdown` to build the JAR and copy it and the CommonMark JAR into `sw_markdown_prd\libs`.
- Keep the trailing `*` in the bundle plugin's `Import-Package` instruction so required Java package imports are also detected automatically.
- Install the exact java version required for the Smallworld product you are planning to support
    - Update the maven.compiler.source and target accordingly
- Make sure JAVA_HOME is set and java is executable for the prompt
- Make sure Maven is installed. This product is created with maven 3.10.3 but other version should work too
- Make sure mvn is executable from the prompt
- Install the Smallworld interop java file in the local maven repository. As example:
'''mvn install:install-file -Dfile=C:\Applications\Smallworld\5.3.6.1\electric_office\core\libs\com.gesmallworld.magik.interop-5.3.6.1-80.jar -DgroupId=sw.magik.local -DartifactId=interop -Dversion=5.3.6.1-80 -Dpackaging=jar'''
- Install the Smallworld common java file in the local maven repository. As example:
'''mvn install:install-file -Dfile=C:\Applications\Smallworld\5.3.6.1\electric_office\core\libs\com.gesmallworld.magik.commons-5.3.6.1-80.jar -DgroupId=sw.magik.local -DartifactId=commons -Dversion=5.3.6.1-80 -Dpackaging=jar'''