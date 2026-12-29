package org.cups4j.ipp.attributes;

import org.simpleframework.xml.*;

import java.util.ArrayList;
import java.util.List;


@Root(name = "tag-list")
@Namespace(reference = "http://www.vppserver.ethz.ch/schema/ippclient")
@Default(DefaultType.FIELD)
public class TagList {

  @org.simpleframework.xml.Attribute(name = "schemaLocation", required = false)
  protected String schemaLocation;
  @ElementList(
          entry = "tag",
          inline = true,
          required = true
  )
  protected List<Tag> tag;
  
  /**
   * @return list of tags
   */
  public List<Tag> getTag() {
    if (tag == null) {
      tag = new ArrayList<>();
    }
    return tag;
  }
  
  /**
   * @param tag list of tags to set
   */
  public void setTag(List<Tag> tag) {
    this.tag = tag;
  }

  /**
   * @return schema location
   */
  public String getSchemaLocation() {
    return schemaLocation;
  }

  /**
   * @param schemaLocation the schema location to set
   */
  public void setSchemaLocation(String schemaLocation) {
    this.schemaLocation = schemaLocation;
  }
}
