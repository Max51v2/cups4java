package org.cups4j.ipp.attributes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;


@Root(name = "attribute", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class Attribute {

  /** Constant with NULL semantic. This instance is immutable. */

  public static final Attribute NONE = new Attribute() {

    {
      name = "NONE";
      description = "not a real attribute";
      attributeValue = Collections.emptyList();
    }


    @Override
    public void setName(String value) {
      throw new UnsupportedOperationException("NONE is immutable");
    }
    @Override
    public void setDescription(String value) {
      throw new UnsupportedOperationException("NONE is immutable");
    }
  };


  @ElementList(
          entry = "attribute-value",
          inline = true,
          required = false
  )
  protected List<AttributeValue> attributeValue;
  @org.simpleframework.xml.Attribute(name = "name", required = true)
  protected String name;
  @org.simpleframework.xml.Attribute(name = "description", required = false)
  protected String description;

  /**
   * Gets the value of the attributeValue property.
   * 
   * <p>
   * This accessor method returns a reference to the live list, not a snapshot.
   * Therefore any modification you make to the returned list will be present
   * inside the JAXB object. This is why there is not a <CODE>set</CODE> method
   * for the attributeValue property.
   * 
   * <p>
   * For example, to add a new item, do as follows:
   * 
   * <pre>
   * getAttributeValue().add(newItem);
   * </pre>
   * 
   * 
   * <p>
   * Objects of the following type(s) are allowed in the list
   * {@link AttributeValue }
   * 
   * 
   */
  public List<AttributeValue> getAttributeValue() {
    if (attributeValue == null) {
      attributeValue = new ArrayList<>();
    }
    return this.attributeValue;
  }

  /**
   * Gets the attribute value as CSV string.
   *
   * @return all attribute values as CSV
   */
  public String getValue() {
    StringBuilder buf = new StringBuilder();
    for (AttributeValue av : getAttributeValue()) {
      buf.append(',');
      buf.append(av.getValue());
    }
    buf.append(' ');
    return buf.substring(1).trim();
  }

  /**
   * Gets the value of the name property.
   * 
   * @return possible object is {@link String }
   * 
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the value of the name property.
   * 
   * @param value
   *          allowed object is {@link String }
   * 
   */
  public void setName(String value) {
    this.name = value;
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
    return name + "=" + getValue();
  }

}
