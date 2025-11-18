package com.socialPost.entity;

import com.socialPost.enums.Status;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "post_publishing_details")
public class PostPublicationDetails extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long publicationId;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Posts posts;

    @ManyToOne
    @JoinColumn(name = "social_account_id")
    private SocialAccounts socialAccount;

    @Enumerated(EnumType.STRING)
    @Column(name = "publication_status")
    private Status publicationStatus;

}
