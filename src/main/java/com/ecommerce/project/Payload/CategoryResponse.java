package com.ecommerce.project.Payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private List<CategotyDTO> content;
    private int pageno;
    private int pagesize;
    private int totalpages;
    private long total;
    private boolean lastpage;
}
