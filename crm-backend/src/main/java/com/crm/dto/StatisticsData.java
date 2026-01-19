package com.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsData {
    private Overview overview;
    private List<TypeCountData> customerTypeList;
    private List<ChannelCountData> sourceChannelList;
    private List<StatusCountData> followStatusList;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Overview {
        private Integer totalCustomers;
        private Integer totalFollows;
        private Integer formalCustomers;
        private Integer loyalCustomers;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TypeCountData {
        private Integer type;
        private String typeName;
        private Integer count;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChannelCountData {
        private Integer channel;
        private String channelName;
        private Integer count;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StatusCountData {
        private Integer status;
        private String statusName;
        private Integer count;
    }
}
