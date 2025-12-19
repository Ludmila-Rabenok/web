package by.rabenok.web.model;

import java.util.List;
import java.util.Objects;

public class User extends AbstractEntity {
  private String name;
  private Role role;
  private List<Order> orders;

  public User() {
  }

  public User(int id, String name) {
    super(id);
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Role getRole() {
    return role;
  }

  public void setRole(Role role) {
    this.role = role;
  }

  public List<Order> getOrders() {
    return orders;
  }

  public void setOrders(List<Order> orders) {
    this.orders = orders;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    User user = (User) o;
    return Objects.equals(name, user.name) && role == user.role && Objects.equals(orders, user.orders);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, role, orders);
  }

  @Override
  public String toString() {
    final StringBuilder sb = new StringBuilder("User{");
    sb.append("name='").append(name).append('\'');
    sb.append(", role=").append(role);
    sb.append(", orders=").append(orders);
    sb.append('}');
    return sb.toString();
  }
}
