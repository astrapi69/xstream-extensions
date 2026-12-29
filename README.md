# Overview

<div style="text-align: center">

[![Java CI with Gradle](https://github.com/astrapi69/xstream-extensions/actions/workflows/gradle.yml/badge.svg)](https://github.com/astrapi69/xstream-extensions/actions/workflows/gradle.yml)
[![Coverage Status](https://codecov.io/gh/astrapi69/xstream-extensions/branch/develop/graph/badge.svg)](https://codecov.io/gh/astrapi69/xstream-extensions)
[![Open Issues](https://img.shields.io/github/issues/astrapi69/xstream-extensions.svg?style=flat)](https://github.com/astrapi69/xstream-extensions/issues)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/xstream-extensions)](https://central.sonatype.com/artifact/io.github.astrapi69/xstream-extensions)
[![Javadocs](http://www.javadoc.io/badge/io.github.astrapi69/xstream-extensions.svg)](http://www.javadoc.io/doc/io.github.astrapi69/xstream-extensions)
[![MIT License](http://img.shields.io/badge/license-MIT-brightgreen.svg?style=flat)](http://opensource.org/licenses/MIT)
[![Donate](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)
[![Hits Of Code](https://hitsofcode.com/github/astrapi69/xstream-extensions?branch=develop)](https://hitsofcode.com/github/astrapi69/xstream-extensions/view?branch=develop)

</div>

Transform objects with xstream to xml and back.

> Please support this project by simply putting a Github <!-- Place this tag where you want the button to render. -->
<a class="github-button" href="https://github.com/astrapi69/xstream-extensions" data-icon="octicon-star" aria-label="Star astrapi69/xstream-extensions on GitHub">
> Star ⭐</a>
>
> Share this library with friends on Twitter and everywhere else you can
>
> If you love this
>
project [![donation](https://img.shields.io/badge/donate-❤-ff2244.svg)](https://www.paypal.com/cgi-bin/webscr?cmd=_s-xclick&hosted_button_id=GVBTWLRAZ7HB8)

## Note

No animals were harmed in the making of this library.

## License

The source code comes under the liberal MIT License, making xstream-extensions great for all types of applications.

## gradle dependency

Replace the variable ${latestVersion} with the current latest
version: [![Maven Central](https://img.shields.io/maven-central/v/io.github.astrapi69/xstream-extensions)](https://central.sonatype.com/artifact/io.github.astrapi69/xstream-extensions)

You can first define the version in the ext section and add than the following gradle dependency to
your project `build.gradle` if you want to import the core functionality of xstream-extensions:

define version in file gradle.properties

```
xstreamExtensionsVersion=${latestVersion}
```

or in build.gradle ext area

```
    xstreamExtensionsVersion = "${latestVersion}"
```

then add the dependency to the dependencies area

```
    implementation("io.github.astrapi69:xstream-extensions:$xstreamExtensionsVersion")
```

## Maven dependency

The library is on Maven Central. Check out [Maven Central](https://central.sonatype.com/artifact/io.github.astrapi69/xstream-extensions) for the latest release.

Add the following maven dependency to your project `pom.xml` if you want to import the core
functionality of xstream-extensions:

Than you can add the dependency to your dependencies:

    <properties>
            ...
        <!-- xstream-extensions version -->
        <xstream-extensions.version>${latestVersion}</xstream-extensions.version>
            ...
    </properties>
            ...
        <dependencies>
            ...
            <!-- xstream-extensions DEPENDENCY -->
            <dependency>
                <groupId>io.github.astrapi69</groupId>
                <artifactId>xstream-extensions</artifactId>
                <version>${xstream-extensions.version}</version>
            </dependency>
            ...
        </dependencies>

## Reading: name the types

Since 2.0 whoever reads an xml names the types it may hold. The standard types of XStream need no name: texts, numbers,
dates, lists and maps, and whatever is an enum, an array, a collection, a map, a number or a throwable, your own included.

```java
Employee employee = XmlToObjectExtensions.toObject(xml, Employee.class);
Employee fromFile = XmlFileToObjectExtensions.toObject(xmlFile, Employee.class);
Employee withAlias = XmlToObjectExtensions.toObject(xml, Map.of("employee", Employee.class), Employee.class);
String json = XmlToJsonExtensions.toJson(xml, Employee.class);
```

- A type is named when the xml names it: the root, the entries of a list or a map, and a `class` attribute. The type of a
  field that is declared as exactly this type needs no name.
- Any other type that is not named ends the read with a `ForbiddenClassException`, whose message is the name of the type.
- An alias is a name for a type and allows no type.
- On an `XStream` of your own you allow the types yourself, with `allowTypes`. `XStreamFactory.newXStream(Employee.class)`
  makes one that builds the given types besides the standard types; for fewer than the standard types, start from
  `NoTypePermission.NONE`, as XStream's documentation describes.
- Writing needs no list.

## Running on JDK 25

xstream-extensions 2.0 needs JDK 25 or later; 1.1 ran on JDK 11 and later.

XStream reads and writes a type it has no converter for by reflection, and since version 16 the JDK refuses that for
its own classes. Measured with XStream 1.4.21 on JDK 25, without any flag:

| type | write | read |
|---|---|---|
| `ArrayList`, `HashSet`, `LinkedHashMap`, `Collections.singletonList`, `BitSet`, `Optional`, `BigDecimal`, `UUID`, `java.time` | yes | yes |
| `TreeMap`, `TreeSet` | yes | no |
| `Collections.emptyList()`, `emptySet()`, `emptyMap()`, `unmodifiableList(...)`, `List.of(...)`, `Set.of(...)`, `Map.of(...)`, `Arrays.asList(...)`, `EnumMap` | no | no |

Lombok's `@Singular` fills a field nobody set with one of the empty ones. An application whose objects hold such a
value either copies it into an `ArrayList`, a `HashSet` or a `LinkedHashMap` first, or starts with

```
--add-opens java.base/java.util=ALL-UNNAMED
```

With that flag every type of the table is written and read. This library's own tests run with it.

## Support this project

If xstream-extensions is useful to you, a star on [GitHub](https://github.com/astrapi69/xstream-extensions) helps others find it.
Sharing it or reporting a bug helps just as much.

If you would like to contribute financially, the channels are on the repository's Sponsor button, which
reads [.github/FUNDING.yml](.github/FUNDING.yml): GitHub Sponsors, Liberapay, Ko-fi and PayPal.

## Semantic Versioning

The versions of xstream-extensions are maintained with the Semantic Versioning guidelines.

Release version numbers will be incremented in the following format:

`<major>.<minor>.<patch>`

For detailed information on versioning you can visit
the [wiki page](https://github.com/lightblueseas/mvn-parent-projects/wiki/Semantic-Versioning).

## Releasing

What a release consists of, in the order it is run:

1. **One pull request** with the CHANGELOG entry and `projectVersion` without `-SNAPSHOT`
   (`docs: changelog for vX.Y, and the version that carries it`), the build green on it. The build compares
   the public API with the last release, `apiBaselineVersion` in `gradle.properties`.
2. **The release gate** on the head of that pull request: the family's `library-gate.yml` in
   [astrapi69/astrapi69](https://github.com/astrapi69/astrapi69), started by `workflow_dispatch`, with
   mystic-crypt-ui as the consumer (`consumer_version_key=xstream-extensions-version`,
   `consumer_prepare=release-jar`), building and testing against the candidate.
3. **Tag the merge commit** `RELEASE-X.Y` (`git tag -a RELEASE-X.Y`, which is what `./gradlew tagRelease`
   does, with the message `New release in version X.Y`) and push the tag. `publish.yml` uploads to the
   Central Portal, where the maintainer releases the deployment. A pushed tag is never moved or deleted; a
   failed run is fixed on the branch and re-run.
4. **`main` follows the release**: a fast-forward onto the tag where `main` is an ancestor,
   `git push origin "RELEASE-X.Y^{}:main"`, else a merge of the tag; never a force push, and
   `git diff RELEASE-X.Y main` stays empty.
5. **Verify on Central**: the pom, the jar and their `.asc`, and `gpg --verify` reporting the signing
   subkey.
6. **GitHub release** from the CHANGELOG entry, created as a draft with `--verify-tag` and published after
   the verification.
7. **Open the next cycle**: `projectVersion` to the next `-SNAPSHOT`, `apiBaselineVersion` to the release,
   with an empty CHANGELOG heading.
8. **Bump drafts in the consumers**: in every repository of the family that declares xstream-extensions,
   a draft pull request that raises it to the release, so that a break shows the day the release appears.

## Want to Help and improve it? ###

The source code for xstream-extensions are on GitHub. Please feel free to fork and send pull requests!

Create your own fork of [astrapi69/xstream-extensions/fork](https://github.com/astrapi69/xstream-extensions/fork)

To share your changes, [submit a pull request](https://github.com/astrapi69/xstream-extensions/pull/new/develop).

Don't forget to add new units tests on your changes.

## Contacting the Developers

Do not hesitate to contact the xstream-extensions developers with your questions, concerns, comments, bug reports, or
feature requests.

- Feature requests, questions and bug reports can be reported at
  the [issues page](https://github.com/astrapi69/xstream-extensions/issues).

## Similar projects

## Credits
