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

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.util.ArrayList;
import java.util.List;


@Root(name = "collection-attribute", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class CollectionAttribute {

    @ElementList(
            entry = "member-attribute",
            inline = true,
            required = false
    )
    protected List<MemberAttribute> memberAttribute;
    @org.simpleframework.xml.Attribute(name = "name", required = true)
    protected String name;
    @org.simpleframework.xml.Attribute(name = "description", required = false)
    protected String description;

    public List<MemberAttribute> getMemberAttribute() {
        if (memberAttribute == null) {
            memberAttribute = new ArrayList<>();
        }
        return this.memberAttribute;
    }

    public String getName() {
        return name;
    }

    public void setName(String value) {
        this.name = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String value) {
        this.description = value;
    }

}
