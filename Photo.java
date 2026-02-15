import java.util.List;

public class Photo 
{
  private int length;
  private int width;
  private String description;
  private List<String> people;
  private int dpi;

  public Photo(int length, int width, String description, List<String> people, int dpi) 
  {
    this.length = length;
    this.width = width;
    this.description = description;
    this.people = people;
    this.dpi = dpi;
  }

  public int getLength() 
  {
    return this.length;
  }

  public void setLength(int length)
  {
    this.length = length;
  }

  public int getWidth()
  {
    return this.width;
  }

  public void setWidth(width)
  {
    this.width = width;
  }

  public String getDescription()
  {
    return this.description;
  }

  public void setDescription(description)
  {
    this.description = description;
  }

  public List<String> getPeople()
  {
    return this.people;
  }

  public void setPeople(List<String> people)
  {
    this.people = people;
  }

  public int getDpi()
  {
    return this.dpi;
  }

  public void setDpi(dpi)
  {
    this.dpi = dpi;
  }

  public boolean canBePrinted() 
  {
    if (this.dpi >= 150 && ( (this.width>=585 && this.length>=878) || (this.width>=878 && this.length>=585) )) 
    {
      return true;
    }
    else
    {
      return false;
    }
  }

  public boolean isGroupPhoto()
  {
    if (this.people.size() > 2)
    {
      return true;
    }
    else 
    {
      return false;
    }
  }
}
