package com.dgf.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Disk {
    private String uuid;
    private int sequence;
    private int capacity;
    private Measure unit;
    private DiskFormat format;
}
