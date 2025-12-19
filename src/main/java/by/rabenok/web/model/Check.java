package by.rabenok.web.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class Check extends AbstractEntity {
  private List<Procedure> procedures;
  private BigDecimal totalPrice;

  public Check(int id, List<Procedure> procedures) {
    super(id);
    this.procedures = procedures;
  }

  public List<Procedure> getProcedures() {
    return procedures;
  }

  public void setProcedures(List<Procedure> procedures) {
    this.procedures = procedures;
  }

  public BigDecimal getTotalPrice() {
    return totalPrice;
  }

  public void setTotalPrice(BigDecimal totalPrice) {
    this.totalPrice = totalPrice;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Check check = (Check) o;
    return Objects.equals(procedures, check.procedures) && Objects.equals(totalPrice, check.totalPrice);
  }

  @Override
  public int hashCode() {
    return Objects.hash(procedures, totalPrice);
  }

  @Override
  public String toString() {
    final StringBuilder sb = new StringBuilder("Check{");
    sb.append("procedures=").append(procedures);
    sb.append(", totalPrice=").append(totalPrice);
    sb.append('}');
    return sb.toString();
  }
}
