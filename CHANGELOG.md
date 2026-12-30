## Change log
----------------------

Version 2.1-SNAPSHOT
-------------

CHANGED:

- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

Version 2.0
-------------

BREAKING CHANGES:

- JDK 25 is the minimum now: the library is compiled, tested and released on it; 1.1 ran on JDK 11 and later. XStream needs
  `java.util` opened for some of the JDK's collections there, see "Running on JDK 25" in the README (#15)
- whoever reads an xml names the types it holds, the types of this library's own group included:
  `XmlToObjectExtensions.toObject(xml, Employee.class)`, and the same for a file, for json, for the two converters and for
  `XStreamFactory.newXStream(Employee.class)`; on an `XStream` of its own a caller allows them with `allowTypes`. A type
  nobody named, other than XStream's own standard types, ends the read with a `ForbiddenClassException`, see "Reading: name
  the types" in the README. A call with a literal `null` for the aliases drops the `null`, since it is ambiguous now:
  `toObject(xml, null)`, `toObject(file, null)` and `toJson(xml, null)`, and so are `newXStream(null)` and
  `newXStream(null, null)` (GHSA-qfmc-f2mw-fppv)

ADDED:

- the build compares the public API with the last release on Maven Central, by japicmp, and refuses a break within the
  same major version
- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the new `publish.yml`. The OSSRH staging endpoint this project published to
  is shut down, and its settings are gone; the build no longer needs OSSRH credentials to
  configure. Signing follows the key: in CI from `GPG_PRIVATE_KEY`, with `GPG_KEY_ID` naming the
  signing subkey, and a release without a key is refused (#2)
- new libs.versions.toml file for new automatic catalog versions update

FIXED:

- writing an object to a file that cannot be written completely, for instance because the disk is full, is an exception
  now; the methods returned as if the file had been written
- reading a file that is not in the given charset, UTF-8 if none is given, is an exception now; the object had the
  replacement character U+FFFD where a character could not be read
- XStream and xml-api, both part of the public API, reach a consumer's compile class path: an application that declares
  only xstream-extensions compiles now, and no longer has to declare them itself (#6)

CHANGED:

- a missing or broken javadoc comment fails the build, and the published javadoc is in English whatever the locale of the
  building machine is
- the jars depend on the commit alone: the manifest names no build time, no operating system and no JDK patch level any
  more, only the JDK release as Build-Jdk-Spec
- the local Maven repository is asked only with -PuseMavenLocal
- an upload to the Central Portal leaves only from GitHub Actions, a release only from its RELEASE-* tag, and a signing key
  without its passphrase, or the reverse, stops it
- update of dependency file-worker to new major version 21.1
- update of dependency throwable to new major version 3
- update gradle to new version 9.9.4
- update of dependency lombok to new patch version 1.18.48
- update of gradle plugin dependency io.freefair.gradle:lombok-plugin to new major version 9.8.3
- update of gradle plugin dependency com.github.ben-manes.versions.gradle.plugin to new minor version 0.67.0, under its
  new id io.github.ben-manes.versions
- update of gradle plugin dependency com.diffplug.spotless:spotless-plugin-gradle to new major version 8.12.0, which
  checks the license header as well
- update of dependency xml-api to new minor version 1.4
- update of dependency xstream to new patch version 1.4.21, which fixes CVE-2024-47072; release 1.1 shipped with 1.4.19 (#4)
- update of test dependency test-object to new major version 9.1
- update of dependency jettison to new patch version 1.5.8; release 1.1 shipped with 1.5.1, which has four advisories
  of high severity, all fixed in 1.5.4 (#15)
- update of test dependency silly-collection to new major version 30.0
- update of test dependency junit-jupiter to new major version 6.1.3
- update of test dependency 'com.github.meanbeanlib:meanbean' to new version 3.0.0-M9

REMOVED:

- the test dependency silly-bean, which no test uses
- the gradle plugins com.github.hierynomus.license, which does not run on Gradle 9, and org.ajoberstar.grgit

Version 1.1
-------------

ADDED:

- all required package-info.java files
- new converter class that transforms a xml file to a java object
- new extension class that transforms a xml file to a java object

CHANGED:

- update gradle to new version 7.6-rc-2
- update of gradle plugin dependency com.github.ben-manes.versions.gradle.plugin to new minor version 0.43.0
- update of gradle plugin dependency com.diffplug.spotless:spotless-plugin-gradle to new minor version 6.11.0
- update of gradle plugin dependency io.freefair.gradle:lombok-plugin to new minor version 6.5.1
- update of dependency xml-api to new minor version 1.4
- update of dependency file-worker to new minor version 11.5.1
- update of dependency jettison to new minor version 1.5.1
- update of dependency throwable to new minor version 2.3
- update of test dependency test-object to new minor version 7.2
- update of test dependency silly-collection to new minor version 20.1
- update of test dependency junit-jupiter-api to new minor version 5.9.1

Version 1
-------------

ADDED:

- new CHANGELOG.md file created
- new converter classes for transform from xml string to object and back

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
