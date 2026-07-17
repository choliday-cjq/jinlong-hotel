package com.jinlong.hotel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinlong.hotel.dto.BookingDTO;
import com.jinlong.hotel.entity.BanquetBooking;

public interface BanquetService {
    void submit(BookingDTO dto);
    Page<BanquetBooking> list(int page, int size, String status);
    void updateStatus(Integer id, String status);
    void delete(Integer id);
}
