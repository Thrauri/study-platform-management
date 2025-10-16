package com.ynu.service;

import com.ynu.model.entity.Resource;
import com.ynu.model.vo.ResourceVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ResourceService {
    Long saveOrUpdateResource(Resource resource);

	String upload(MultipartFile file, String type);

	List<ResourceVO> getResourcesBySectionId(Long sectionId);

	Integer deleteResource(Long resourceId);

//	Integer deleteResourcesBySectionId(Long sectionId);

	Object getVideoInfo(Integer sectionId);

	Object getCourseResources(Integer sectionId);

	Object recordResourcesUsed(Integer sectionId);

	Object getCourseUsedSituation(Integer resourceId);
	void deleteResourcesBySectionId(Long sectionId);
}
