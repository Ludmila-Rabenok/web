package by.rabenok.web.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Order extends AbstractEntity{
  private List<Procedure> procedures;
  private LocalDateTime leadTime;
  private final User user;
  private boolean confirmed;
  private Check check;

  public Order(int id, List<Procedure> procedures, LocalDateTime leadTime, User user) {
    super(id);
    this.procedures = procedures;
    this.leadTime = leadTime;
    this.user = user;
  }

  public List<Procedure> getProcedures() {
    return procedures;
  }

  public void setProcedures(List<Procedure> procedures) {
    this.procedures = procedures;
  }

  public LocalDateTime getLeadTime() {
    return leadTime;
  }

  public void setLeadTime(LocalDateTime leadTime) {
    this.leadTime = leadTime;
  }

  public User getUser() {
    return user;
  }

  public boolean isConfirmed() {
    return confirmed;
  }

  public void setConfirmed(boolean confirmed) {
    this.confirmed = confirmed;
  }

  public Check getCheck() {
    return check;
  }

  public void setCheck(Check check) {
    this.check = check;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Order order = (Order) o;
    return confirmed == order.confirmed && Objects.equals(procedures, order.procedures) && Objects.equals(leadTime, order.leadTime) && Objects.equals(user, order.user) && Objects.equals(check, order.check);
  }

  @Override
  public int hashCode() {
    return Objects.hash(procedures, leadTime, user, confirmed, check);
  }

  @Override
  public String toString() {
    final StringBuilder sb = new StringBuilder("Order{");
    sb.append("procedures=").append(procedures);
    sb.append(", leadTime=").append(leadTime);
    sb.append(", user=").append(user);
    sb.append(", confirmed=").append(confirmed);
    sb.append(", check=").append(check);
    sb.append('}');
    return sb.toString();
  }
}
