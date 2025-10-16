package com.ynu.model.vo;

import lombok.Data;

@Data
public class ResourceVO {
    private Long id;
    private Long sectionId;
    private String resourceTitle;
    private String resourceType;
    private String storagePath;
    private Integer displayOrder;
    private String resourceDescription;
}
