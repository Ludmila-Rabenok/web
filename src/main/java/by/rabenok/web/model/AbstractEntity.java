package by.rabenok.web.model;

public abstract class AbstractEntity {
  private int id;

  public AbstractEntity() {
  }

  public AbstractEntity(int id) {
    this.id = id;
  }

  public int getId() {
    return id;
  }
}
