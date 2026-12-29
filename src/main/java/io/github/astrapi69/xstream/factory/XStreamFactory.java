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
package io.github.astrapi69.xstream.factory;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.HierarchicalStreamDriver;
import com.thoughtworks.xstream.security.WildcardTypePermission;

import java.util.Map;
import java.util.Objects;

/**
 * The factory class {@link XStreamFactory} for creating {@link XStream} objects for serializing
 * java beans to xml string and back
 */
public final class XStreamFactory
{
	private XStreamFactory()
	{
	}

	/**
	 * Adds the given aliases to the given {@link XStream} object, and nothing else: the types it
	 * may build stay the ones its caller allowed. An alias is a name for a type and allows no type
	 *
	 * @param xstream
	 *            the {@link XStream} object, or null for a new one that may build XStream's own
	 *            standard types
	 * @param aliases
	 *            the aliases, or null for none
	 * @return the given {@link XStream} object, or the new one if null was given
	 */
	public static XStream initializeXStream(XStream xstream, Map<String, Class<?>> aliases)
	{
		if (xstream == null)
		{
			xstream = newXStream();
		}
		if (aliases != null)
		{
			for (final Map.Entry<String, Class<?>> alias : aliases.entrySet())
			{
				xstream.alias(alias.getKey(), alias.getValue());
			}
		}
		return xstream;
	}

	/**
	 * Factory method for create a new {@link XStream} object that may build XStream's own standard
	 * types and no other type
	 *
	 * @return the new {@link XStream} object
	 */
	public static XStream newXStream()
	{
		return new XStream();
	}

	/**
	 * Factory method for create a new {@link XStream} object that may build XStream's own standard
	 * types and the given types
	 *
	 * @param allowedTypes
	 *            the types the {@link XStream} object may build besides the standard types. A
	 *            subtype of a given type is a type of its own and is given as well
	 * @return the new {@link XStream} object
	 */
	public static XStream newXStream(final Class<?>... allowedTypes)
	{
		Objects.requireNonNull(allowedTypes, "allowedTypes");
		final XStream xstream = newXStream();
		xstream.allowTypes(allowedTypes);
		return xstream;
	}

	/**
	 * Factory method for create a new {@link XStream} object
	 *
	 * @param hierarchicalStreamDriver
	 *            the {@link HierarchicalStreamDriver} object
	 *
	 * @return the initialized {@link XStream} object
	 */
	public static XStream newXStream(HierarchicalStreamDriver hierarchicalStreamDriver)
	{
		return new XStream(hierarchicalStreamDriver);
	}

	/**
	 * Adds the given aliases and the given wildcards to the given {@link XStream} object
	 *
	 * @param xstream
	 *            the {@link XStream} object
	 * @param aliases
	 *            the aliases, or null for none
	 * @param allowTypesByWildcard
	 *            the names of the types the {@link XStream} object may build besides the ones it
	 *            allows already, with wildcards. Without any, no type is allowed in addition
	 *
	 * @return the given {@link XStream} object
	 */
	public static XStream newXStream(XStream xstream, Map<String, Class<?>> aliases,
		String... allowTypesByWildcard)
	{
		if (0 < allowTypesByWildcard.length)
		{
			xstream.addPermission(new WildcardTypePermission(allowTypesByWildcard));
		}
		initializeXStream(xstream, aliases);
		return xstream;
	}
}
