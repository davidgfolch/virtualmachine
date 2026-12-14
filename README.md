# Virtual Machine

A small Java/Maven project that provides a generic virtual-machine configuration model and disk synchronization utility.

This project represents virtual machines and their disks as Java objects. It is not a virtualization platform and does not create or run actual virtual machines.

## Features

- Models a virtual machine with:
  - UUID
  - CPU count
  - RAM capacity and unit
  - A collection of disks
- Models disks with:
  - UUID
  - Sequence position
  - Capacity and unit (`MB`, `GB`, or `TB`)
  - Format (`VMDK_FLAT`, `VMDK_SPARSE`, or `ISO`)
- Synchronizes disk JSON received at runtime:
  - Updates disks that already exist
  - Adds disks that do not exist
  - Removes disks omitted from the incoming list
  - Sorts disks by their sequence

## Example

```java
VirtualMachine vm = new VirtualMachine(
        UUID.randomUUID().toString(),
        2,
        2,
        Measure.GB,
        new LinkedList<>(Arrays.asList(
                new Disk("disk-1", 0, 16, Measure.GB, DiskFormat.VMDK_FLAT),
                new Disk("disk-2", 1, 2, Measure.TB, DiskFormat.VMDK_SPARSE)
        ))
);

controller.syncDisks(vm, "[" +
        "{\"uuid\":\"disk-1\",\"sequence\":1,\"capacity\":4,\"unit\":\"GB\",\"format\":\"VMDK_FLAT\"}," +
        "{\"uuid\":\"disk-2\",\"sequence\":0,\"capacity\":1,\"unit\":\"MB\",\"format\":\"ISO\"}" +
        "]");
```

## Requirements

- Java 9
- Maven

## Build

```bash
mvn test
```

## Main dependencies

- Jackson for JSON deserialization
- Lombok for model boilerplate
- JUnit 4 for tests
