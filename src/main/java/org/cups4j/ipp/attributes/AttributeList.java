package org.cups4j.ipp.attributes;

import java.util.ArrayList;
import java.util.List;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

@Root(name = "attribute-list", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class AttributeList {

  @org.simpleframework.xml.Attribute(name = "schemaLocation", required = false)
  protected String schemaLocation;
  @ElementList(
          entry = "attribute-group",
          inline = true,
          required = false
  )
  protected List<AttributeGroup> attributeGroup;
  @org.simpleframework.xml.Attribute(name = "description", required = false)
  protected String description;


  public String getSchemaLocation() {
    return schemaLocation;
  }

  public void setSchemaLocation(String schemaLocation) {
    this.schemaLocation = schemaLocation;
  }

  /**
   * Gets the value of the attributeGroup property.
   * 
   * <p>
   * This accessor method returns a reference to the live list, not a snapshot.
   * Therefore any modification you make to the returned list will be present
   * inside the JAXB object. This is why there is not a <CODE>set</CODE> method
   * for the attributeGroup property.
   * 
   * <p>
   * For example, to add a new item, do as follows:
   * 
   * <pre>
   * getAttributeGroup().add(newItem);
   * </pre>
   * 
   * 
   * <p>
   * Objects of the following type(s) are allowed in the list
   * {@link AttributeGroup }
   * 
   * 
   */
  public List<AttributeGroup> getAttributeGroup() {
    if (attributeGroup == null) {
      attributeGroup = new ArrayList<>();
    }
    return this.attributeGroup;
  }

  public void setAttributeGroup(List<AttributeGroup> attributeGroup) {
    this.attributeGroup = attributeGroup;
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
