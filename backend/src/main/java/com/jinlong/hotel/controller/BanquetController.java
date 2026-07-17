package com.jinlong.hotel.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jinlong.hotel.common.Result;
import com.jinlong.hotel.dto.BookingDTO;
import com.jinlong.hotel.entity.BanquetBooking;
import com.jinlong.hotel.service.BanquetService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/banquet")
public class BanquetController {

    @Resource
    private BanquetService banquetService;

    @PostMapping("/book")
    public Result<?> book(@Valid @RequestBody BookingDTO dto) {
        banquetService.submit(dto);
        return Result.ok();
    }

    @GetMapping("/list")
    public Result<Page<BanquetBooking>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String status) {
        Page<BanquetBooking> result = banquetService.list(page, size, status);
        return Result.ok(result);
    }

    @PutMapping("/{id}/status")
    public Result<?> updateStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        banquetService.updateStatus(id, body.get("status"));
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        banquetService.delete(id);
        return Result.ok();
    }
}
