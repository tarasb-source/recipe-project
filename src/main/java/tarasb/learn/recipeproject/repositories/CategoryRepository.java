package tarasb.learn.recipeproject.repositories;

import org.springframework.data.repository.CrudRepository;
import tarasb.learn.recipeproject.model.Category;

public interface CategoryRepository extends CrudRepository<Category, Long> {}
