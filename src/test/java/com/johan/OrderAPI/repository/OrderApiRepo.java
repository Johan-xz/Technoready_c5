package com.johan.OrderAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.johan.OrderAPI.model.OrderApiModel;

/**
 * Repository interface for performing CRUD operations on {@link OrderApiModel} entities.
 * <p>
 * This interface extends {@link JpaRepository}, which provides built-in methods for
 * common database operations such as saving, updating, deleting, and finding entities.
 * </p>
 * 
 * <p>
 * By extending {@code JpaRepository<OrderApiModel, Long>}, this repository inherits all
 * standard JPA operations — including pagination and sorting capabilities — without
 * requiring any boilerplate code.
 * </p>
 * 
 * <p>
 * You can also define custom query methods here following Spring Data JPA’s naming
 * conventions or by using the {@code @Query} annotation.
 * </p>
 * 
 * <pre>
 * Example:
 * 
 *     Optional&lt;OrderApiModel&gt; findByCustomerName(String customerName);
 * </pre>
 * 
 * @author Johan
 * @version 1.0
 * @see com.johan.orderapi.model.OrderApiModel
 * @see org.springframework.data.jpa.repository.JpaRepository
 */

@Repository
public interface OrderApiRepo extends JpaRepository<OrderApiModel, Long>{

    
}
