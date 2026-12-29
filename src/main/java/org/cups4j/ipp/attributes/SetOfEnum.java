package org.cups4j.ipp.attributes;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;
import java.util.ArrayList;
import java.util.List;


@Root(name = "set-of-enum", strict = false)
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
public class SetOfEnum {

  @ElementList(
          entry = "enum",
          inline = true,
          required = false
  )
  protected List<Enum> _enum;
  @org.simpleframework.xml.Attribute(name = "description", required = false)
  protected String description;

  /**
   * Gets the value of the enum property.
   * 
   * <p>
   * This accessor method returns a reference to the live list, not a snapshot.
   * Therefore any modification you make to the returned list will be present
   * inside the JAXB object. This is why there is not a <CODE>set</CODE> method
   * for the enum property.
   * 
   * <p>
   * For example, to add a new item, do as follows:
   * 
   * <pre>
   * getEnum().add(newItem);
   * </pre>
   * 
   * 
   * <p>
   * Objects of the following type(s) are allowed in the list {@link Enum }
   * 
   * 
   */
  public List<Enum> getEnum() {
    if (_enum == null) {
      _enum = new ArrayList<>();
    }
    return this._enum;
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
