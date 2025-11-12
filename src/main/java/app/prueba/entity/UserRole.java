package app.prueba.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "USERS_ROLES",
        uniqueConstraints = @UniqueConstraint(
                name = "UQ_USERS_ROLES_USER_ROLE",
                columnNames = {"USER_ID","ROLE_ID"}
        )
)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK simple

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USER_ID", nullable = false)   // <-- quita insertable/updatable
    @JsonIgnoreProperties({"userRoles"})
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ROLE_ID", nullable = false)   // <-- quita insertable/updatable
    @JsonIgnoreProperties({"userRoles"})
    private Role role;
}
