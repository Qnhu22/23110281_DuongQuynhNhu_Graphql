package graphql.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int quantity;

    @Column(length = 1000)
    private String description;

    private double price;

    // N:1 với User
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
