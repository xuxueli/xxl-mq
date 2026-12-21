package com.xxl.mq.admin.business.broker.router.impl;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static com.xxl.mq.admin.business.util.PartitionUtil.MAX_PARTITION;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HashPartitionRouterTest {
    private final HashPartitionRouter router = new HashPartitionRouter();

    @Test
    void mapsZeroRemainderToLastPartitionForBothHashSigns() {
        assertEquals(MAX_PARTITION, router.route("order", 27039L, Map.of()));
        assertEquals(MAX_PARTITION, router.route("order", 128017L, Map.of()));
    }

    @Test
    void preservesExistingNonZeroPartitions() {
        assertEquals(1, router.route("order", 34663L, Map.of()));
        assertEquals(3888, router.route("order", 1L, Map.of()));
        assertEquals(9999, router.route("order", 6499L, Map.of()));
    }
}
