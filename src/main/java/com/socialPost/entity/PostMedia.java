package com.socialPost.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "post_media")
public class PostMedia extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_media_id")
    private Long postMediaId;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Posts post;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "file_size")
    private Integer fileSize;

    @Column(name = "file_type")
    private String fileType;

    @Lob
    @Column(name = "file", columnDefinition = "LONGBLOB")
    private byte[] file;

}
