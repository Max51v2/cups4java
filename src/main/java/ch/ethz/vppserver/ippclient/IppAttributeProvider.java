package ch.ethz.vppserver.ippclient;

import org.cups4j.ipp.attributes.AttributeGroup;
import org.cups4j.ipp.attributes.AttributeList;
import org.cups4j.ipp.attributes.Tag;
import org.cups4j.ipp.attributes.TagList;
import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.core.Persister;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class IppAttributeProvider implements IIppAttributeProvider {

  private static final IppAttributeProvider INSTANCE = new IppAttributeProvider();

  private final List<Tag> tagList = new ArrayList<>();
  private final List<AttributeGroup> attributeGroupList = new ArrayList<>();

  public static IppAttributeProvider getInstance() {
    return INSTANCE;
  }

  private IppAttributeProvider() {
    ClassLoader classLoader = IppAttributeProvider.class.getClassLoader();
    Serializer serializer = new Persister();

    try (InputStream tagListStream =
                 classLoader.getResourceAsStream(TAG_LIST_FILENAME)) {

      if (tagListStream == null) {
        throw new IllegalStateException("Tag list XML not found: " + TAG_LIST_FILENAME);
      }

      TagList tList = serializer.read(TagList.class, tagListStream);
      this.tagList.addAll(tList.getTag());

    } catch (Exception e) {
      throw new RuntimeException("Error reading tag list", e);
    }

    try (InputStream attListStream =
                 classLoader.getResourceAsStream(ATTRIBUTE_LIST_FILENAME)) {

      if (attListStream == null) {
        throw new IllegalStateException("Attribute list XML not found: " + ATTRIBUTE_LIST_FILENAME);
      }

      AttributeList aList = serializer.read(AttributeList.class, attListStream);
      List<AttributeGroup> attributeGroups = aList.getAttributeGroup();
      this.attributeGroupList.addAll(attributeGroups);

    } catch (Exception e) {
      throw new RuntimeException("Error reading attribute groups", e);
    }
  }

  /**
   * @return tag list
   */
  public List<Tag> getTagList() {
    return tagList;
  }

  /**
   * @return attribute groups
   */
  public List<AttributeGroup> getAttributeGroupList() {
    return attributeGroupList;
  }
}