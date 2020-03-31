package com.dgf;

import static com.dgf.model.Measure.GB;
import static com.dgf.model.Measure.TB;
import static com.dgf.model.DiskFormat.VMDK_FLAT;
import static com.dgf.model.DiskFormat.VMDK_SPARSE;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.dgf.model.Disk;
import com.dgf.model.VirtualMachine;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.UUID;

public class ControllerTest {

    private final Controller controller = new Controller();
    private final VirtualMachine vm = new VirtualMachine(
            UUID.randomUUID().toString(),
            2, 2, GB,
            new LinkedList<>(Arrays.asList(
                    new Disk("69c9c2e2-738d-11e8-a11c-0b81aa072aaa", 0, 16, GB, VMDK_FLAT),
                    new Disk("c89cd82c-738d-11e8-b42a-5334c5e1e4e3", 1, 2, TB, VMDK_SPARSE)
            ))
    );

    @Test
    public void syncDisks() throws IOException {
        controller.syncDisks(vm,"[" +
                "{\"uuid\":\"69c9c2e2-738d-11e8-a11c-0b81aa072aaa\",\"sequence\":1,\"capacity\":4,\"unit\":\"GB\",\"format\":\"VMDK_FLAT\"}," +
                "{\"uuid\":\"c9393a7a-739f-11e8-a0f6-ff62f197f75e\",\"sequence\":0,\"capacity\":1,\"unit\":\"MB\",\"format\":\"ISO\"}]");
        assertEquals(vm.getDisks().size(), 2);
        assertEquals(vm.getDisks().get(0).getUuid(), "c9393a7a-739f-11e8-a0f6-ff62f197f75e");
        assertEquals(vm.getDisks().get(1).getUuid(), "69c9c2e2-738d-11e8-a11c-0b81aa072aaa");
    }
}
