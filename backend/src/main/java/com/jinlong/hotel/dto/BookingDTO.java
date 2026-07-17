package com.jinlong.hotel.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class BookingDTO {
    @NotBlank(message = "姓名不能为空")
    private String guestName;

    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @NotBlank(message = "请选择宴会类型")
    private String banquetType;

    private Integer peopleCount;
    private String expectedDate;
    private String preferredBrands;
    private String notes;

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getBanquetType() { return banquetType; }
    public void setBanquetType(String banquetType) { this.banquetType = banquetType; }
    public Integer getPeopleCount() { return peopleCount; }
    public void setPeopleCount(Integer peopleCount) { this.peopleCount = peopleCount; }
    public String getExpectedDate() { return expectedDate; }
    public void setExpectedDate(String expectedDate) { this.expectedDate = expectedDate; }
    public String getPreferredBrands() { return preferredBrands; }
    public void setPreferredBrands(String preferredBrands) { this.preferredBrands = preferredBrands; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
