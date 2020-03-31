package com.dgf;

import com.dgf.model.Disk;
import com.dgf.model.VirtualMachine;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Controller {

    private final ObjectMapper mapper = new ObjectMapper();

    public void syncDisks(VirtualMachine vm, String message) throws IOException {
        List<Disk> disks = mapper.readValue(message, new TypeReference<List<Disk>>(){});
        disks.forEach(newDisk ->
                vm.getDisks().stream()
                        .filter(disk->disk.getUuid().equals(newDisk.getUuid()))
                        .findFirst()
                        .ifPresentOrElse(disk -> {
                            disk.setCapacity(newDisk.getCapacity());
                            disk.setFormat(newDisk.getFormat());
                            disk.setUnit(newDisk.getUnit());
                            disk.setSequence(newDisk.getSequence());
                        }, () -> vm.getDisks().add(newDisk))
        );
        List<String> newDisksUuids = disks.stream().map(Disk::getUuid).collect(Collectors.toList());
        vm.getDisks().removeAll(vm.getDisks().stream().filter(disk -> !newDisksUuids.contains(disk.getUuid())).collect(Collectors.toList()));

        vm.getDisks().sort((disk1, disk2) -> disk1.getSequence()>=disk2.getSequence()?0:-1);
    }
}
