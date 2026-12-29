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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.github.astrapi69.xstream.ObjectToXmlConverter;
import io.github.astrapi69.xstream.ObjectToXmlExtensions;
import io.github.astrapi69.xstream.XmlToObjectConverter;
import io.github.astrapi69.xstream.XmlToObjectExtensions;

/**
 * This source set stands for an application that declares xstream-extensions and nothing else: its
 * compile class path is the one the published POM gives a consumer. So it already fails to compile
 * when a type of the public API comes from a dependency the consumer does not get
 */
class DeclaresOnlyThisLibraryTest
{

	private static final Map<String, Class<?>> ALIASES = Map.of("names", ArrayList.class);

	private final List<String> names = new ArrayList<>(List.of("Anna", "Luca"));

	@Test
	@DisplayName("the static methods with overloads that take an XStream can be called without declaring XStream")
	void theStaticMethodsWork()
	{
		String xml = ObjectToXmlExtensions.toXml(names, ALIASES);

		List<String> read = XmlToObjectExtensions.toObject(xml, ALIASES);

		assertEquals(names, read);
	}

	@Test
	@DisplayName("the converters can be used without declaring the interfaces they implement")
	void theConvertersWork()
	{
		String xml = new ObjectToXmlConverter().toXml(names);

		List<String> read = new XmlToObjectConverter().toObject(xml);

		assertEquals(names, read);
	}
}
