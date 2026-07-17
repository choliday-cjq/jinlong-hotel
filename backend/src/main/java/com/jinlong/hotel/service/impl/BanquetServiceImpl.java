package com.jinlong.hotel.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinlong.hotel.dto.BookingDTO;
import com.jinlong.hotel.entity.BanquetBooking;
import com.jinlong.hotel.mapper.BanquetMapper;
import com.jinlong.hotel.service.BanquetService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDate;

@Service
public class BanquetServiceImpl implements BanquetService {

    @Resource
    private BanquetMapper banquetMapper;

    @Override
    public void submit(BookingDTO dto) {
        BanquetBooking booking = new BanquetBooking();
        BeanUtils.copyProperties(dto, booking);
        if (StringUtils.hasText(dto.getExpectedDate())) {
            booking.setExpectedDate(LocalDate.parse(dto.getExpectedDate()));
        }
        booking.setStatus("待处理");
        banquetMapper.insert(booking);
    }

    @Override
    public Page<BanquetBooking> list(int page, int size, String status) {
        Page<BanquetBooking> p = new Page<>(page, size);
        LambdaQueryWrapper<BanquetBooking> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(status)) {
            wrapper.eq(BanquetBooking::getStatus, status);
        }
        wrapper.orderByDesc(BanquetBooking::getCreatedAt);
        return banquetMapper.selectPage(p, wrapper);
    }

    @Override
    public void updateStatus(Integer id, String status) {
        BanquetBooking booking = banquetMapper.selectById(id);
        if (booking != null) {
            booking.setStatus(status);
            banquetMapper.updateById(booking);
        }
    }

    @Override
    public void delete(Integer id) {
        banquetMapper.deleteById(id);
    }
}
