package com.projectj.brands.domain.model;

import com.projectj.brands.domain.exception.BrandException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class Brand {
    private Long id;
    private String name;
    private String description;
    private BrandStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;

    public enum BrandStatus {
        ACTIVE(1),
        INACTIVE(0);

        private final int value;

        BrandStatus(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public static BrandStatus fromValue(Integer value) {
            if (value == null) return null;
            for (BrandStatus s : values()) {
                if (s.value == value) return s;
            }
            throw BrandException.invalidData("Invalid status value: " + value);
        }
    }

    public void changeName(String newName) {
        if (newName == null || newName.isBlank()) {
            throw BrandException.invalidData("Brand name cannot be blank");
        }
        this.name = newName;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    public void activate() {
        this.status = BrandStatus.ACTIVE;
    }

    public void deactivate() {
        this.status = BrandStatus.INACTIVE;
    }

    public void changeStatus(BrandStatus newStatus) {
        if (newStatus == null) {
            throw BrandException.invalidData("Status cannot be null");
        }
        this.status = newStatus;
    }

    public static Brand createNew(String name, String description) {
        if (name == null || name.isBlank()) {
            throw BrandException.invalidData("Brand name cannot be blank");
        }
        return Brand.builder()
                .name(name)
                .description(description)
                .status(BrandStatus.ACTIVE)
                .build();
    }
}
