package com.ynu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ynu.common.OSS.service.Impl.FileUploadContext;
import com.ynu.common.exception.CustomBusinessException;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.common.utils.Result;
import com.ynu.mapper.ResourceMapper;
import com.ynu.mapper.UserMapper;
import com.ynu.model.entity.User;
import com.ynu.mapper.converter.ResourceConverter;
import com.ynu.model.vo.ResourceVO;
import com.ynu.service.ResourceService;
import com.ynu.model.entity.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource>
		implements ResourceService {

	@Autowired
	private ResourceMapper resourceMapper;
	@Autowired
	private UserMapper userMapper;
	@Autowired
	private FileUploadContext fileUploadContext;

	@Autowired
	private ResourceConverter resourceConverter;
	@Override
	public Long saveOrUpdateResource(Resource resource) {
		if (resource.getId() == null) {
			int row = resourceMapper.insert(resource);
			if (row < 1) {
				throw new RuntimeException("创建章节失败");
			}
		} else {
			int row = resourceMapper.updateById(resource);
			if (row < 1) {
				throw new RuntimeException("更新章节失败");
			}
		}
		return resource.getId();
	}

	@Override
	public String  upload(MultipartFile file, String type) {
		try {
			String url = fileUploadContext.uploadFile(file, type);
			return url;
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public List<ResourceVO> getResourcesBySectionId(Long sectionId) {
		LambdaQueryWrapper<Resource> lambdaQueryWrapper = Wrappers.lambdaQuery(Resource.class);
		lambdaQueryWrapper.eq(Resource::getSectionId, sectionId);
		return resourceConverter.INSTANCE.toVO(resourceMapper.selectList(lambdaQueryWrapper));
	}

	@Override
	public Integer deleteResource(Long resourceId) {
		LambdaQueryWrapper<Resource> lambdaQueryWrapper = Wrappers.lambdaQuery(Resource.class);
		lambdaQueryWrapper.eq(Resource::getId, resourceId);
		int rows = resourceMapper.delete(lambdaQueryWrapper);
		if (rows < 1){
			throw new CustomBusinessException(1000, "删除资源失败");
		}
		return rows;
	}

	@Override
	public void deleteResourcesBySectionId(Long sectionId) {
		LambdaQueryWrapper<Resource> lambdaQueryWrapper = Wrappers.lambdaQuery(Resource.class);
		lambdaQueryWrapper.eq(Resource::getSectionId, sectionId);
		int rows = resourceMapper.delete(lambdaQueryWrapper);
		if (rows < 1) {
			 throw new CustomBusinessException(1000, "删除资源失败");
		}
	}

	@Override
	public Object getVideoInfo(Integer sectionId) {
		return resourceMapper.getVideoInfo(sectionId);
	}

	@Override
    public Object getCourseResources(Integer sectionId) {
		return resourceMapper.getCourseResources(sectionId);
    }

    @Override
    public Object recordResourcesUsed(Integer resourse_id) {
		SecurityUser securityUser = (SecurityUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = securityUser.getUsername();
		System.out.println(username);

		QueryWrapper<User> queryWrapper = new QueryWrapper<>();
		queryWrapper.eq("username", username); // 根据名字查询
		// 执行查询
		User user = userMapper.selectOne(queryWrapper);
		System.out.println(user.getId());
		resourceMapper.recordResourcesUsed(user.getId(),resourse_id);
        return "记录成功";
    }

	@Override
	public Object getCourseUsedSituation(Integer resourceId) {
		return resourceMapper.getCourseUsedSituation(resourceId);
	}
}
