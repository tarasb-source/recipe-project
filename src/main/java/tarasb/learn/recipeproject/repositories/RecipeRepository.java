package tarasb.learn.recipeproject.repositories;

import org.springframework.data.repository.CrudRepository;
import tarasb.learn.recipeproject.model.Recipe;

public interface RecipeRepository extends CrudRepository<Recipe, Long> {

}
