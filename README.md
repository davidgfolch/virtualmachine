# Virtualmachine

Design and code a system to implement these requirements:

- A disk consists of a UUID, sequence, capacity, along with the units of measure, and a format type. The latter can be VMDK_FLAT, VMDK_SPARSE or ISO.
- A virtual machine consists of a UUID, a number of CPUs, an amount of RAM, along with the units of measure, and a collection of disks.
- The system periodically receives messages with the deployed configuration of a virtual machine and must update/create/delete the virtual machine model with the new configuration given.

Given the following virtual machine:

    UUID = 199f3b12-738d-11e8-9690-3fb2597ee9a1
    CPU = 2
    RAM = 2 GB
    Disk (‘69c9c2e2-738d-11e8-a11c-0b81aa072aaa’, 0, 16, GB, VMDK_FLAT)
    Disk (‘c89cd82c-738d-11e8-b42a-5334c5e1e4e3’, 1, 2, TB, VMDK_SPARSE)

And the JSON message:

    [
        {"uuid":"69c9c2e2-738d-11e8-a11c-0b81aa072aaa","sequence":1,"capacity":4,"unit":"GB","format":"VMDK_FLAT"},
        {"uuid":"c9393a7a-739f-11e8-a0f6-ff62f197f75e","sequence":0,"capacity":1,"unit":"MB","format":"ISO"}
    ]

The unit test for method:

    public void syncDisks(VirtualMachine vm, String message);
    
Should pass 

    assertEquals(vm.getDisks().size(), 2);
    assertEquals(vm.getDisks().get(0).getUuid(), “c9393a7a-739f-11e8-a0f6-ff62f197f75e”);
    assertEquals(vm.getDisks().get(1).getUuid(), “69c9c2e2-738d-11e8-a11c-0b81aa072aaa”);

**No user interface or database storage is needed**
