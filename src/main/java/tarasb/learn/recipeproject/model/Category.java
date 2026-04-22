package tarasb.learn.recipeproject.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Category {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String categoryName;

  @ManyToMany(mappedBy = "categories")
  private Set<Recipe> recipes;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getCategoryName() {
    return categoryName;
  }

  public void setCategoryName(String categoryName) {
    this.categoryName = categoryName;
  }

  public Set<Recipe> getRecipe() {
    return recipes;
  }

  public void setRecipe(Set<Recipe> recipe) {
    this.recipes = recipe;
  }
}
