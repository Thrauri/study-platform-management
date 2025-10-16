package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.utils.Result;
import com.ynu.mapper.SectionMapper;
import com.ynu.mapper.converter.SectionConverter;
import com.ynu.model.entity.Resource;
import com.ynu.model.entity.Section;
import com.ynu.model.vo.ResourceVO;
import com.ynu.model.vo.SectionVO;
import com.ynu.service.ResourceService;
import com.ynu.service.SectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SectionServiceImpl extends ServiceImpl<SectionMapper, Section>
		implements SectionService {

	@Autowired
	private SectionMapper sectionMapper;

	@Autowired
	private ResourceService resourceService;

	@Autowired
	private SectionConverter sectionConverter;

	@Override
	public Long saveOrUpdateSection(Section section) {
		if (section.getId() == null) {
			int row = sectionMapper.insert(section);
			if (row < 1) {
				throw new RuntimeException("创建章节失败");
			}
		} else {
			int row = sectionMapper.updateById(section);
			if (row < 1) {
				throw new RuntimeException("更新章节失败");
			}
		}
		return section.getId();
	}

	@Override
	public List<SectionVO> getSectionsByCourseId(Long courseId) {
		LambdaQueryWrapper<Section> lambdaQueryWrapper = Wrappers.lambdaQuery(Section.class);
		lambdaQueryWrapper.eq(Section::getCourseId, courseId);
		return sectionConverter.INSTANCE.toVO(sectionMapper.selectList(lambdaQueryWrapper));
	}

	@Override
	public List<ResourceVO> getResourcesBySectionId(Long sectionId) {
		return resourceService.getResourcesBySectionId(sectionId);
	}

	@Override
	public Integer deleteSection(Long sectionId) {
		LambdaQueryWrapper<Section> lambdaQueryWrapper = Wrappers.lambdaQuery(Section.class);
		lambdaQueryWrapper.eq(Section::getId, sectionId);
		int rows = sectionMapper.delete(lambdaQueryWrapper);
		if (rows < 1){
			throw new CustomBusinessException(1000, "删除章节失败");
		}
		return rows;
	}

	@Override
	public Integer deleteSectionsByCourseId(Long CourseId) {
		LambdaQueryWrapper<Section> lambdaQueryWrapper = Wrappers.lambdaQuery(Section.class);
		lambdaQueryWrapper.eq(Section::getCourseId, CourseId);
		List<Section> sections = sectionMapper.selectList(lambdaQueryWrapper);
		for (Section section : sections){
			resourceService.deleteResourcesBySectionId(section.getId());
		}
		int rows = sectionMapper.delete(lambdaQueryWrapper);
		if (rows < 1) {
			throw new CustomBusinessException(1000, "删除章节失败");
		}
		return rows;
	}
	@Override
	public Object getChapterList(Integer courseId) {
		// 获取所有章节
		return  sectionMapper.getChapterList(courseId);
	}

	@Override
	public Object getSectionList(Integer chapterId) {
		return  sectionMapper.getSectionList(chapterId);

	}
}
