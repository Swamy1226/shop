package com.xerox.shop.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "print_jobs")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class PrintJob {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "token_number")
    private Integer tokenNumber;

    @Column(name = "shop_id")
    private UUID shopId;

    @Column(name = "guest_session_id", length = 100)
    private String guestSessionId;

    @Column(name = "customer_name", length = 100)
    private String customerName;

    @Column(name = "original_filename", length = 255)
    private String originalFilename;

    @Column(name = "local_file_path", columnDefinition = "TEXT")
    private String localFilePath;

    @Column(name = "page_count")
    private Integer pageCount;

    @Column(name = "copies")
    private Integer copies;

    @Column(name = "color_mode", length = 10)
    private String colorMode;

    @Column(name = "print_side", length = 10)
    private String printSide;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "expires_at")
    private Instant expiresAt;
}
