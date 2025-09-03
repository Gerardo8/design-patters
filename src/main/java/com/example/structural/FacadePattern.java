package com.example.structural;

/*
    Intent: Provide a unified interface to a set of interfaces in a
    subsystem, simplifying the complexities of the subsystem for clients.
 */

public class FacadePattern {
    // Subsystem classes
    static class CPU {
        public void freeze() {
        }

        public void jump(long position) {
        }

        public void execute() {
        }
    }

    static class Memory {
        public void load(long position, byte[] data) {
        }
    }

    static class HardDrive {
        public byte[] read(long lba, int size) {
            return new byte[]{};
        }
    }

    // Facade class
    static class Computer {
        private CPU cpu;
        private Memory memory;
        private HardDrive hardDrive;

        public Computer() {
            this.cpu = new CPU();
            this.memory = new Memory();
            this.hardDrive = new HardDrive();
        }

        public void startComputer() {
            cpu.freeze();
            memory.load(1L, hardDrive.read(1L, 1));
            cpu.jump(1L);
            cpu.execute();
        }
    }

}
