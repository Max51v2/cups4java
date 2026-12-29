package org.cups4j.ipp.attributes;

import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.util.ArrayList;
import java.util.List;
import org.simpleframework.xml.ElementList;

@Root(name = "attribute-group", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class AttributeGroup {

  @ElementList(
          entry = "attribute",
          inline = true,
          required = false
  )
  protected List<Attribute> attribute;
  @org.simpleframework.xml.Attribute(name = "tag", required = true)
  protected String tag;
  @org.simpleframework.xml.Attribute(name = "tag-name", required = true)
  protected String tagName;
  @org.simpleframework.xml.Attribute(name = "description", required = false)
  protected String description;

  /**
   * Gets the value of the attribute property.
   *
   * <p>
   * This accessor method returns a reference to the live list, not a snapshot.
   * Therefore any modification you make to the returned list will be present
   * inside the JAXB object. This is why there is not a <CODE>set</CODE> method
   * for the attribute property.
   *
   * <p>
   * For example, to add a new item, do as follows:
   *
   * <pre>
   * getAttribute().add(newItem);
   * </pre>
   *
   *
   * <p>
   * Objects of the following type(s) are allowed in the list {@link Attribute }
   *
   *
   */
  public List<Attribute> getAttribute() {
    if (attribute == null) {
      attribute = new ArrayList<>();
    }
    return this.attribute;
  }

  /**
   * Gets the attribute with the given name.
   *
   * @param name name of the attribute
   * @return attribute with the given name
   */
  public Attribute getAttribute(String name) {
    for (Attribute attr : getAttribute()) {
      if (name.equals(attr.getName())) {
        return attr;
      }
    }
    return new Attribute();
  }

  /**
   * Gets the value of the tag property.
   *
   * @return possible object is {@link String }
   *
   */
  public String getTag() {
    return tag;
  }

  /**
   * Sets the value of the tag property.
   *
   * @param value
   *          allowed object is {@link String }
   *
   */
  public void setTag(String value) {
    this.tag = value;
  }

  /**
   * Gets the value of the tagName property.
   *
   * @return possible object is {@link String }
   *
   */
  public String getTagName() {
    return tagName;
  }

  /**
   * Sets the value of the tagName property.
   *
   * @param value
   *          allowed object is {@link String }
   *
   */
  public void setTagName(String value) {
    this.tagName = value;
  }

  /**
   * Gets the value of the description property.
   *
   * @return possible object is {@link String }
   *
   */
  public String getDescription() {
    return description;
  }

  /**
   * Sets the value of the description property.
   *
   * @param value
   *          allowed object is {@link String }
   *
   */
  public void setDescription(String value) {
    this.description = value;
  }

  @Override
  public String toString() {
    String s = getClass().getSimpleName() + " '" + tagName + "'";
    if (description != null) {
      s += " (" + description + ")";
    }
    return s;
  }

}
