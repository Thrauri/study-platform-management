package com.ynu.service;

import com.ynu.common.utils.Result;
import com.ynu.model.entity.Resource;
import com.ynu.model.entity.Section;
import com.ynu.model.vo.ResourceVO;
import com.ynu.model.vo.SectionVO;

import java.util.List;

public interface SectionService {

    Long saveOrUpdateSection(Section section);

    List<SectionVO> getSectionsByCourseId(Long courseId);
    List<ResourceVO> getResourcesBySectionId(Long sectionId);

    Integer deleteSection(Long sectionId);
    Integer deleteSectionsByCourseId(Long CourseId);

    Object getChapterList(Integer courseId);

    Object getSectionList(Integer chapterId);
}
