package com.sky.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageQueryCommonPojo<T> implements Serializable {
    private int startIndex;
    private int endIndex;
    private T pageQueryDTO;
}
