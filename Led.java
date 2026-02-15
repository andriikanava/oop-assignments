public class Led
{
  private int red;
  private int green;
  private int blue;
  private int dimmer;
  private String colorText;

  public Led(int red, int green, int blue, int dimmer)
  {
    this.red = red;
    this.green = green;
    this.blue = blue;
    this.dimmer = dimmer;
  }

  public int getRed() 
  {
    return this.red;
  }

  public void setRed(red) 
  {
    this.red = red;
  }

  public int getGreed()
  {
    return this.green;
  }

  public void setGreen(green)
  {
    this.green = green;
  }

  public int getBlue()
  {
    return this.blue;
  }

  public void setBlue(blue)
  {
    this.blue = blue;
  }

  public int getDimmer()
  {
    return this.dimmer;
  }

  public void setDimmer(int percent) 
  {
    if (percent < 0 || percent > 100) return;
    this.dimmer = (int) Math.round(percent * 255.0 / 100.0); 
  }


  public boolean setColor(String text)
  {
    if (text.equalsIgnoreCase("red")) 
    {
      this.red = 255;
      this.blue = 0;
      this.green = 0;

      this.colorText = "red";
      return true;
    }
    else if (text.equalsIgnoreCase("green"))
    {
      this.red = 0;
      this.blue = 0;
      this.green = 255;

      this.colorText = "green";
      return true;
    }
    else if (text.equalsIgnoreCase("blue"))
    {
      this.red = 0;
      this.blue = 255;
      this.green = 0;

      this.colorText = "blue";
      return true;
    }
    else if (text.equalsIgnoreCase("purple"))
    {
      this.red = 255;
      this.blue = 0;
      this.green = 255;

      this.colorText = "purple";
      return true;
    }
    else if (text.equalsIgnoreCase("orange"))
    {
      this.red = 255;
      this.blue = 165;
      this.green = 0;

      this.colorText = "orange";
      return true;
    }
    else if (text.equalsIgnoreCase("sun"))
    {
      this.red = 201;
      this.blue = 141;
      this.green = 38;

      this.colorText = "sun";
      return true;
    }
    else
    {
      this.colorText = "none";
      return false;
    }
  }

  public String getColorText() 
  {
    return this.colorText;
  }
}

