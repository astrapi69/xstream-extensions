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

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.json.JettisonMappedXmlDriver;

import java.util.Map;

/**
 * The class {@link XmlToJsonExtensions} provides methods for convert xml string objects to java
 * objects
 */
public final class XmlToJsonExtensions
{

	private XmlToJsonExtensions()
	{
	}

	/**
	 * Creates from the given xml string a json string. The xml is read into an object first, and
	 * only XStream's own standard types are built; the types of an application are given to
	 * {@link #toJson(String, Class...)}
	 *
	 * @param xmlString
	 *            the xml as string object
	 * @return the json string.
	 */
	public static String toJson(final String xmlString)
	{
		return toJson(xmlString, new Class<?>[0]);
	}

	/**
	 * Creates from the given xml string with objects of the given types a json string.
	 *
	 * @param xmlString
	 *            the xml as string object
	 * @param allowedTypes
	 *            the types that may be built besides XStream's own standard types
	 * @return the json string.
	 */
	public static String toJson(final String xmlString, final Class<?>... allowedTypes)
	{
		return toJson(xmlString, null, allowedTypes);
	}

	/**
	 * Creates from the given xml string a json string. The xml is read into an object first, and
	 * only XStream's own standard types are built; the types of an application are given to
	 * {@link #toJson(String, Map, Class...)}
	 *
	 * @param xmlString
	 *            the xml as string object
	 * @param aliases
	 *            the aliases for the json string, or null for none
	 * @return the json string.
	 */
	public static String toJson(final String xmlString, final Map<String, Class<?>> aliases)
	{
		return toJson(xmlString, aliases, new Class<?>[0]);
	}

	/**
	 * Creates from the given xml string with objects of the given types a json string.
	 *
	 * @param xmlString
	 *            the xml as string object
	 * @param aliases
	 *            the aliases for the json string, or null for none
	 * @param allowedTypes
	 *            the types that may be built besides XStream's own standard types
	 * @return the json string.
	 */
	public static String toJson(final String xmlString, final Map<String, Class<?>> aliases,
		final Class<?>... allowedTypes)
	{
		final Object object = XmlToObjectExtensions.toObject(xmlString, allowedTypes);
		final XStream xstream = new XStream(new JettisonMappedXmlDriver());
		if (aliases != null)
		{
			for (final Map.Entry<String, Class<?>> alias : aliases.entrySet())
			{
				xstream.alias(alias.getKey(), alias.getValue());
			}
		}
		return xstream.toXML(object);
	}

}
