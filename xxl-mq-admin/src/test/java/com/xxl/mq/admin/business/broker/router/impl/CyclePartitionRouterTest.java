package com.xxl.mq.admin.business.broker.router.impl;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static com.xxl.mq.admin.business.util.PartitionUtil.MAX_PARTITION;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CyclePartitionRouterTest {
    @Test
    void fallbackWithoutInstancesStaysWithinAssignableRange() {
        CyclePartitionRouter router = new CyclePartitionRouter();
        for (int i = 0; i < 100_000; i++) {
            int partition = router.route("order", i, Map.of());
            assertTrue(partition >= 1 && partition <= MAX_PARTITION);
        }
    }
}
