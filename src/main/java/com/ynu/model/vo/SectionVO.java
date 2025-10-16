package com.ynu.model.vo;

import com.ynu.model.entity.Resource;
import com.ynu.model.entity.Section;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;

import java.util.List;

@Data
public class SectionVO {
	private Long id;
	private String sectionTitle;
	private Long parentSectionId;
	private String sectionDescription;
	private List<SectionVO> children;
	private List<ResourceVO> resources;
	private Integer sectionOrder;
}
