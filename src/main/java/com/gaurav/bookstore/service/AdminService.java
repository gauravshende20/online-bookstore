package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.admin.AdminDashboardResponse;
import com.gaurav.bookstore.dto.admin.AdminUserResponse;
import com.gaurav.bookstore.dto.common.PageResponse;

public interface AdminService {

    AdminDashboardResponse getDashboard();

    PageResponse<AdminUserResponse> getUsers(int page, int size);
}

