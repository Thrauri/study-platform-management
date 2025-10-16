package com.ynu.model.vo;

import lombok.Data;

@Data
public class DictItemVO {
	private Long id;
	private String itemCode;
	private String itemName;
	private Integer sortOrder;
	private Integer parentItemId;
}
