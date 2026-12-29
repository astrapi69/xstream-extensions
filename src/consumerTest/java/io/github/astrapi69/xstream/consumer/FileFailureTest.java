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
package io.github.astrapi69.xstream.consumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.io.TempDir;

import io.github.astrapi69.xstream.ObjectToXmlFileExtensions;
import io.github.astrapi69.xstream.XmlFileToObjectExtensions;

/**
 * What a caller learns about the file: a write or a read that did not work is an exception, never a
 * file or an object that lost something
 */
class FileFailureTest
{

	private static final File FULL_DEVICE = new File("/dev/full");

	@TempDir
	Path directory;

	static boolean hasAFullDevice()
	{
		return FULL_DEVICE.exists();
	}

	@Test
	@DisplayName("an object written to a file is read back from it, umlauts included")
	void aRoundTripKeepsEveryCharacter()
	{
		File xmlFile = directory.resolve("names.xml").toFile();
		List<String> names = new ArrayList<>(
			List.of("J\u00fcrgen", "\u0391\u03c3\u03c4\u03ad\u03c1\u03b9\u03bf\u03c2"));

		ObjectToXmlFileExtensions.toXml(names, xmlFile);

		assertEquals(names, XmlFileToObjectExtensions.<List<String>> toObject(xmlFile));
	}

	@Test
	@EnabledIf("hasAFullDevice")
	@DisplayName("a small object that does not fit on the device is an exception")
	void aFullDeviceIsReportedForASmallObject()
	{
		assertThrows(RuntimeException.class,
			() -> ObjectToXmlFileExtensions.toXml(new ArrayList<>(List.of("Anna")), FULL_DEVICE));
	}

	@Test
	@EnabledIf("hasAFullDevice")
	@DisplayName("a large object that does not fit on the device is an exception")
	void aFullDeviceIsReportedForALargeObject()
	{
		List<String> names = new ArrayList<>(List.of("Anna".repeat(100_000)));

		assertThrows(RuntimeException.class,
			() -> ObjectToXmlFileExtensions.toXml(names, FULL_DEVICE));
	}

	@Test
	@DisplayName("a file that is not UTF-8 is an exception, not an object with a replacement character")
	void aFileInAnotherCharsetIsRefused() throws IOException
	{
		Path xmlFile = directory.resolve("latin1.xml");
		Files.writeString(xmlFile, "<list><string>J\u00fcrgen</string></list>",
			StandardCharsets.ISO_8859_1);

		assertThrows(RuntimeException.class,
			() -> XmlFileToObjectExtensions.<List<String>> toObject(xmlFile.toFile()));
	}
}
