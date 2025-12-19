package by.rabenok.web.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class Procedure extends AbstractEntity {
  private final String name;
  private BigDecimal price;
  private List<Rating> ratings;

  public Procedure(int id, String name, BigDecimal price) {
    super(id);
    this.name = name;
    this.price = price;
  }

  public String getName() {
    return name;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public List<Rating> getRatings() {
    return ratings;
  }

  public void setRatings(List<Rating> ratings) {
    this.ratings = ratings;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Procedure procedure = (Procedure) o;
    return Objects.equals(name, procedure.name) && Objects.equals(price, procedure.price) && Objects.equals(ratings, procedure.ratings);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, price, ratings);
  }

  @Override
  public String toString() {
    final StringBuilder sb = new StringBuilder("Procedure{");
    sb.append("name='").append(name).append('\'');
    sb.append(", price=").append(price);
    sb.append(", ratings=").append(ratings);
    sb.append('}');
    return sb.toString();
  }
}
