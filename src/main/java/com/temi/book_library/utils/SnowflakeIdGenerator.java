package com.temi.book_library.utils;

public class SnowflakeIdGenerator {
    // ==============================
    // 1. Configuration Constants
    // ==============================

    // Custom Epoch (January 1, 2024 Midnight UTC = 1704067200000L)
    // Adjust this to your project's start date.
    private static final long EPOCH = 1704067200000L;

    // Bit lengths
    private static final long WORKER_ID_BITS = 5L;
    private static final long DATACENTER_ID_BITS = 5L;
    private static final long SEQUENCE_BITS = 12L;

    // Max Values (Calculated using bitwise shifts)
    private static final long MAX_WORKER_ID = ~(-1L << WORKER_ID_BITS);
    private static final long MAX_DATACENTER_ID = ~(-1L << DATACENTER_ID_BITS);
    private static final long MAX_SEQUENCE = ~(-1L << SEQUENCE_BITS);

    // Bit Shift amounts
    private static final long WORKER_ID_SHIFT = SEQUENCE_BITS;
    private static final long DATACENTER_ID_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS;
    private static final long TIMESTAMP_LEFT_SHIFT = SEQUENCE_BITS + WORKER_ID_BITS + DATACENTER_ID_BITS;

    // ==============================
    // 2. State Variables
    // ==============================

    private final long workerId;
    private final long datacenterId;
    private long sequence = 0L;
    private long lastTimestamp = -1L;

    // ==============================
    // 3. Constructor
    // ==============================

    public SnowflakeIdGenerator(long workerId, long datacenterId) {
        if (workerId > MAX_WORKER_ID || workerId < 0) {
            throw new IllegalArgumentException(String.format("Worker ID can't be greater than %d or less than 0", MAX_WORKER_ID));
        }
        if (datacenterId > MAX_DATACENTER_ID || datacenterId < 0) {
            throw new IllegalArgumentException(String.format("Datacenter ID can't be greater than %d or less than 0", MAX_DATACENTER_ID));
        }
        this.workerId = workerId;
        this.datacenterId = datacenterId;
    }

    // ==============================
    // 4. ID Generation (Thread Safe)
    // ==============================

    public synchronized long nextId() {
        long currentTimestamp = timeGen();

        // Safety Check: Clock moved backwards
        if (currentTimestamp < lastTimestamp) {
            throw new RuntimeException(String.format("Clock moved backwards. Refusing to generate id for %d milliseconds", lastTimestamp - currentTimestamp));
        }

        // Same millisecond: Increment sequence
        if (lastTimestamp == currentTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            // Sequence overflow (4096 per ms reached): Wait for next millisecond
            if (sequence == 0) {
                currentTimestamp = tilNextMillis(lastTimestamp);
            }
        }
        // Different millisecond: Reset sequence
        else {
            sequence = 0L;
        }

        lastTimestamp = currentTimestamp;

        // Construct the 64-bit ID using Bitwise OR
        return ((currentTimestamp - EPOCH) << TIMESTAMP_LEFT_SHIFT)
                | (datacenterId << DATACENTER_ID_SHIFT)
                | (workerId << WORKER_ID_SHIFT)
                | sequence;
    }

    // ==============================
    // 5. Helper Methods
    // ==============================

    // Wait until the next millisecond
    private long tilNextMillis(long lastTimestamp) {
        long timestamp = timeGen();
        while (timestamp <= lastTimestamp) {
            timestamp = timeGen();
        }
        return timestamp;
    }

    // Get current system time in milliseconds
    private long timeGen() {
        return System.currentTimeMillis();
    }
}
