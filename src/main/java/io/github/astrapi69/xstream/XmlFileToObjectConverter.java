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

import io.github.astrapi69.xml.api.XmlFileToGenericObject;
import lombok.NonNull;

import java.io.File;

/**
 * The class {@link XmlFileToObjectConverter} can convert a given xml file to an object
 */
public class XmlFileToObjectConverter implements XmlFileToGenericObject
{

	private final Class<?>[] allowedTypes;

	/**
	 * Instantiates a new {@link XmlFileToObjectConverter} object that builds XStream's own standard
	 * types and no other type
	 */
	public XmlFileToObjectConverter()
	{
		this(new Class<?>[0]);
	}

	/**
	 * Instantiates a new {@link XmlFileToObjectConverter} object that builds the given types
	 *
	 * @param allowedTypes
	 *            the types that may be built besides XStream's own standard types
	 */
	public XmlFileToObjectConverter(final @NonNull Class<?>... allowedTypes)
	{
		this.allowedTypes = allowedTypes.clone();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public <T> T toObject(final @NonNull File xmlFile)
	{
		return XmlFileToObjectExtensions.toObject(xmlFile, allowedTypes);
	}
}
