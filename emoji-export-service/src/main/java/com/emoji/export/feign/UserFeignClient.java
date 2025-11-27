package com.emoji.export.feign;

import com.emoji.common.response.Result;
import com.emoji.common.vo.UserVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "user-service", url = "http://localhost:8081")
public interface UserFeignClient {
    
    @GetMapping("/user/list")
    Result<List<UserVO>> getAllUsers();
    
    @GetMapping("/user/list-by-role")  
    Result<List<UserVO>> getUsersByRole(@RequestParam("role") String role);
}
