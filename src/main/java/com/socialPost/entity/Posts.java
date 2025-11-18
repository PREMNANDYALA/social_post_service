package com.socialPost.entity;

import com.socialPost.enums.Status;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "posts")
public class Posts extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;

    @Column(name = "post_subject")
    private String postSubject;

    @Column(name = "post_description")
    private String postDescription;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "post_content")
    private String postContent;

    @Column(name = "schedule_date_time")
    private LocalDateTime scheduledDateTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "post_status")
    private Status postStatus;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
    private List<PostMedia> postMediaList;

}
