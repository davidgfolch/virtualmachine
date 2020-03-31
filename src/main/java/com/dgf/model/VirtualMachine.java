package com.dgf.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.LinkedList;

@Data
@AllArgsConstructor
public class VirtualMachine {
    private final String uuid;
    private final int cpus;
    private final int ram;
    private final Measure ramMeasure;
    private LinkedList<Disk> disks;
}
