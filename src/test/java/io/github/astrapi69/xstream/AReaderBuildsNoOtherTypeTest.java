/**
 * The MIT License
 * <p>
 * Copyright (C) 2021 Asterios Raptis
 * <p>
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 * <p>
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 * <p>
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.xstream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.security.ForbiddenClassException;
import com.thoughtworks.xstream.security.NoTypePermission;

import io.github.astrapi69.xstream.factory.XStreamFactory;

/**
 * A reader builds the types its caller allowed and XStream's own standard types, and no other type
 */
class AReaderBuildsNoOtherTypeTest
{

	/** A type of this test, whose name starts with the group of this library */
	private static final String A_CLUB = "<io.github.astrapi69.xstream.Club/>";

	/** An alias for a type that is not the one in the xml */
	private static final Map<String, Class<?>> ALIASES = Map.of("person", Person.class);

	@TempDir
	Path directory;

	/** One call into the library with an {@link XStream} of the caller */
	interface CallWithAnXStream
	{
		void with(XStream xstream, File file) throws IOException;
	}

	/** One read of an xml document, given as a text and as a file with that text */
	interface Read
	{
		Object of(String xml, File file) throws IOException;
	}

	static Stream<Arguments> callsWithAnXStream()
	{
		String text = "<string>a text</string>";
		return Stream.of(
			call("initializeXStream",
				(xstream, file) -> XStreamFactory.initializeXStream(xstream, null)),
			call("initializeXStream with aliases",
				(xstream, file) -> XStreamFactory.initializeXStream(xstream, ALIASES)),
			call("newXStream with aliases",
				(xstream, file) -> XStreamFactory.newXStream(xstream, ALIASES)),
			call("newXStream with another wildcard",
				(xstream, file) -> XStreamFactory.newXStream(xstream, ALIASES, "org.example.**")),
			call("write a text", (xstream, file) -> ObjectToXmlExtensions.toXml(xstream, "a text")),
			call("write a text with aliases",
				(xstream, file) -> ObjectToXmlExtensions.toXml(xstream, "a text", ALIASES)),
			call("write a file",
				(xstream, file) -> ObjectToXmlFileExtensions.toXml(xstream, "a text", file)),
			call("write a file with aliases",
				(xstream, file) -> ObjectToXmlFileExtensions.toXml(xstream, "a text", ALIASES,
					file)),
			call("read a text",
				(xstream, file) -> assertEquals("a text",
					XmlToObjectExtensions.<String> toObject(xstream, text))),
			call("read a text with aliases",
				(xstream, file) -> assertEquals("a text",
					XmlToObjectExtensions.<String> toObject(xstream, text, ALIASES))),
			call("read a file",
				(xstream, file) -> assertEquals("a text",
					XmlFileToObjectExtensions.<String> toObject(xstream, written(file, text)))),
			call("read a file with aliases",
				(xstream, file) -> assertEquals("a text",
					XmlFileToObjectExtensions.<String> toObject(xstream, written(file, text),
						ALIASES))),
			call("read a file in a charset",
				(xstream, file) -> assertEquals("a text", XmlFileToObjectExtensions
					.<String> toObject(xstream, written(file, text), "UTF-8", ALIASES))));
	}

	static Stream<Arguments> reads()
	{
		return Stream.of( //
			read("a text", (xml, file) -> XmlToObjectExtensions.toObject(xml)),
			read("a text with aliases",
				(xml, file) -> XmlToObjectExtensions.toObject(xml, ALIASES)),
			read("a text without an XStream",
				(xml, file) -> XmlToObjectExtensions.toObject((XStream)null, xml, ALIASES)),
			read("a text by the converter",
				(xml, file) -> new XmlToObjectConverter().toObject(xml)),
			read("a file", (xml, file) -> XmlFileToObjectExtensions.toObject(file)),
			read("a file with aliases",
				(xml, file) -> XmlFileToObjectExtensions.toObject(file, ALIASES)),
			read("a file without an XStream",
				(xml, file) -> XmlFileToObjectExtensions.toObject((XStream)null, file, ALIASES)),
			read("a file by the converter",
				(xml, file) -> new XmlFileToObjectConverter().toObject(file)),
			read("to json", (xml, file) -> XmlToJsonExtensions.toJson(xml)),
			read("to json with aliases", (xml, file) -> XmlToJsonExtensions.toJson(xml, ALIASES)));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("callsWithAnXStream")
	@DisplayName("an XStream with the standard types refuses what it refused before the call")
	void anXStreamRefusesWhatItRefusedBefore(final String name, final CallWithAnXStream call)
		throws IOException
	{
		// asked on an instance of its own: XStream remembers a refusal, so the same instance would
		// refuse the type again whatever the call has allowed
		assertThrows(ForbiddenClassException.class, () -> new XStream().fromXML(A_CLUB));
		XStream xstream = new XStream();

		call.with(xstream, directory.resolve("a.xml").toFile());

		assertThrows(ForbiddenClassException.class, () -> xstream.fromXML(A_CLUB));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("callsWithAnXStream")
	@DisplayName("an XStream that allows a text only allows a text only after the call")
	void anXStreamWithOneTypeKeepsOneType(final String name, final CallWithAnXStream call)
		throws IOException
	{
		XStream xstream = new XStream();
		xstream.addPermission(NoTypePermission.NONE);
		xstream.allowTypes(new Class[] { String.class });

		call.with(xstream, directory.resolve("a.xml").toFile());

		assertThrows(ForbiddenClassException.class, () -> xstream.fromXML(A_CLUB));
		assertThrows(ForbiddenClassException.class, () -> xstream.fromXML("<uuid>1</uuid>"));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("reads")
	@DisplayName("a reader that is given no type refuses a type that is not one of XStream's own")
	void aReaderWithoutATypeRefusesIt(final String name, final Read read) throws IOException
	{
		File file = written(directory.resolve("a.xml").toFile(), A_CLUB);

		assertThrows(ForbiddenClassException.class, () -> read.of(A_CLUB, file));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("reads")
	@DisplayName("a type inside a list is refused as well")
	void aTypeInsideAListIsRefused(final String name, final Read read) throws IOException
	{
		String xml = "<list><string>a text</string>" + A_CLUB + "</list>";
		File file = written(directory.resolve("a.xml").toFile(), xml);

		assertThrows(ForbiddenClassException.class, () -> read.of(xml, file));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("reads")
	@DisplayName("XStream's own standard types are read as before")
	void theStandardTypesAreRead(final String name, final Read read) throws IOException
	{
		String xml = "<list><string>a text</string></list>";
		File file = written(directory.resolve("a.xml").toFile(), xml);

		Object actual = read.of(xml, file);

		assertEquals(
			name.startsWith("to json") ? "{\"list\":[{\"string\":\"a text\"}]}" : List.of("a text"),
			actual);
	}

	private static Arguments call(final String name, final CallWithAnXStream call)
	{
		return Arguments.of(name, call);
	}

	private static Arguments read(final String name, final Read read)
	{
		return Arguments.of(name, read);
	}

	private static File written(final File file, final String xml) throws IOException
	{
		Files.writeString(file.toPath(), xml, StandardCharsets.UTF_8);
		return file;
	}
}
