import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userId;
    private String userName;
    private String email;
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    private Belt belt;
    private String photoUrl;
    private String phoneNumber;
    private Integer stripes;
    @Enumerated(EnumType.STRING)
    private Role role;
    private Date birthDate;
    @ManyToMany
    @joinColumn(name = "academy_id")
    private List<Academy> academies;
    @Enumerated(EnumType.STRING)
    private SubscriptionStatus subscriptionStatus;
}