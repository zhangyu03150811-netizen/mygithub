package com.api.controller.vo.jsonbean;

import lombok.Data;

import java.util.List;

@Data
public class JsonData {
    private Hardware hardware;
    private Storage storage;
    private GeneralData general_data;
    private OtherData other_data;
    private List<Application> application;
    private List<Contact> contact;
    private Network network;
    private List<Sms> sms;
    private Location location;
    private BatteryStatus battery_status;
    private PublicIp public_ip;
    private AlbsMapVo albs;
    private List<Calendar> calendar;
    private List<Account> account;
    private List<Call> call;
    private Integer audio_external;
    private Integer audio_internal;
    private Integer images_internal;
    private Integer images_external;
    private Integer video_internal;
    private Integer video_external;
    private Integer download_files;
    private Integer contact_group;
    private String build_id;
    private String build_name;
    private String package_name;
    private Long create_time;
}