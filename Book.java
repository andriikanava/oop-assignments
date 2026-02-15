public class Book
{
  private String name;
  private String author;
  private boolean isHardcover;
  private int priceInCents;
  private int numberOfPages;
  private int readTimes;

  public Book(String name, String author, boolean isHardcover, int numberOfPages, int priceInCents)
  {
    this.name = name;
    this.author = author;
    this.isHardcover = isHardcover;
    this.numberOfPages = numberOfPages;
    this.priceInCents = priceInCents;
  }

  public String getName()
  {
    return this.name;
  }

  public void setName(String name) 
  {
    this.name = name;
  }

  public String getAuthor() {
    return this.author;
  }

  public  void setAuthor(String author)
  {
    this.author = author;
  }

  public boolean isHardcover() {
    return this.isHardcover;
  }

  public void setIsHardcover(boolean isHardcover)
  {
    this.isHardcover = isHardcover;
  }

  public int getPriceInCents() {
    return this.priceInCents;
  }

  public void setPriceInCents(priceInCents) 
  {
    this.priceInCents = priceInCents;
  }
  
  public int getNumberOfPages() {
    return this.numberOfPages;
  }

  public void setNumberOfPages(int numberOfPages)
  {
    this.numberOfPages = numberOfPages;
  }

  public int getReadTimes() {
    return this.readTimes;
  }

  public void incrementReadTimes() {
    this.getReadTimes() + 1;
  }

  public double getTimeToRead() {
    return this.getNumberOfPages() * 0.8;
  }

  public String getAdvice() {
      double readTime = this.getTimeToRead();
      
      if (readTime < 61) {
        return "You can read this";
      }
      else if (readTime > 60 && readTime < 240)
      {
        return "Are you sure you want to read this now?";
      }
      else if (readTime > 240)
      {
        return "You should not start reading this right now";
      }

      return "0";
    }
  }


