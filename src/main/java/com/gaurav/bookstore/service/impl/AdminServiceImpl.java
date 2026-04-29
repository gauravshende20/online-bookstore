package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.admin.AdminDashboardResponse;
import com.gaurav.bookstore.dto.admin.AdminUserResponse;
import com.gaurav.bookstore.dto.common.PageResponse;
import com.gaurav.bookstore.service.AdminService;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Override
    public AdminDashboardResponse getDashboard() {
        return new AdminDashboardResponse(120, 340, 25, 5, BigDecimal.valueOf(12999.90));
    }

    @Override
    public PageResponse<AdminUserResponse> getUsers(int page, int size) {
        var user = new AdminUserResponse(1L, "Gaurav Sharma", "gaurav@example.com", "ADMIN", true, Instant.now());
        return new PageResponse<>(page, size, 1, 1, List.of(user));
    }
}
