package com.dendouser.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderSummaryResponse {

    private Double subtotal;
    private Double deliveryFee;
    private Double platformFee;
    private Double gst;
    private Double discount;
    private Double tip;
    private Double total;
    private String couponCode;
}
