package springpractic.entitys;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Product {

	@Id
	private int productId;

	@NotBlank(message ="product name can not be blank")
	private String productName;

	@Min(value = 10 , message="product price must be grater than 10")
	private double price;
	

}
