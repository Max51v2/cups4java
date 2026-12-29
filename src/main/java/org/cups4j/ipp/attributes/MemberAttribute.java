/*
 * Copyright (c) 2026 by Oli B.
 *
 * This program is free software; you can redistribute it and/or modify it under the terms of the
 * GNU Lesser General Public License as published by the Free Software Foundation; either version 3
 * of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without
 * even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 *
 * See the GNU Lesser General Public License for more details. You should have received a copy of
 * the GNU Lesser General Public License along with this program; if not, see
 * <http://www.gnu.org/licenses/>.
 */
package org.cups4j.ipp.attributes;

import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;


@Root(name = "member-attribute", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class MemberAttribute {

    @org.simpleframework.xml.Attribute(name = "name", required = true)
    protected String name;
    @org.simpleframework.xml.Attribute(name = "tag", required = true)
    protected String tag;
    @org.simpleframework.xml.Attribute(name = "tag-name", required = true)
    protected String tagName;
    @org.simpleframework.xml.Attribute(name = "value", required = false)
    protected String value;
    @org.simpleframework.xml.Attribute(name = "description", required = false)
    protected String description;

    public String getName() {
        return name;
    }

    public void setName(String value) {
        this.name = value;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String value) {
        this.tag = value;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String value) {
        this.tagName = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String value) {
        this.description = value;
    }
}
