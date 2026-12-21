package com.xxl.mq.admin.business.broker.router.impl;

import com.xxl.mq.admin.business.broker.router.PartitionRouter;
import com.xxl.mq.admin.business.util.PartitionUtil;

import java.util.Map;

import static com.xxl.mq.admin.business.util.PartitionUtil.MAX_PARTITION;

public class HashPartitionRouter implements PartitionRouter {
    @Override
    public int route(String topic, long bizId, Map<String, PartitionUtil.PartitionRange> instancePartitionRange) {
        String hashKey = topic + "_" + bizId;
        int partition = (hashKey.hashCode() & Integer.MAX_VALUE) % MAX_PARTITION;
        // 仅将余数 0 映射到最后一个分区，保持已有合法分区不变。
        return partition == 0 ? MAX_PARTITION : partition;
    }
}
