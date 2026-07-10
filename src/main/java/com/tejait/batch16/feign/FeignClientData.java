package com.tejait.batch16.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.tejait.batch16.dto.PostsDto;

@FeignClient(
name="typicode",
url="https://jsonplaceholder.typicode.com"
)
public interface FeignClientData {
	@GetMapping("posts")
	public List<PostsDto>getPosts();

}
