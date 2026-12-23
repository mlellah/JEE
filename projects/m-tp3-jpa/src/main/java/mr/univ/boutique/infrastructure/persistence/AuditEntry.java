package mr.univ.boutique.infrastructure.persistence;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "audit_entry")
public class AuditEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime date;
    
    @Column(nullable = false, length = 255)
    private String action;

    protected AuditEntry() {
    } // requis par JPA

    public AuditEntry(LocalDateTime date, String action) {
        this.date = date;
        this.action = action;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getAction() {
        return action;
    }
}