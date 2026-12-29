package org.cups4j.ipp.attributes;

import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;


@Root(name = "keyword", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class Keyword {

  @org.simpleframework.xml.Attribute(name = "value", required = true)
  protected String value;
  @org.simpleframework.xml.Attribute(name = "description", required = false)
  protected String description;

  /**
   * Gets the value of the value property.
   * 
   * @return possible object is {@link String }
   * 
   */
  public String getValue() {
    return value;
  }

  /**
   * Sets the value of the value property.
   * 
   * @param value
   *          allowed object is {@link String }
   * 
   */
  public void setValue(String value) {
    this.value = value;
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

}
