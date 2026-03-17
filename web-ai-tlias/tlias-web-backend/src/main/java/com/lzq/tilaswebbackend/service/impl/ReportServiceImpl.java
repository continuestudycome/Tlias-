package com.lzq.tilaswebbackend.service.impl;

import com.lzq.tilaswebbackend.mapper.ReportMapper;
import com.lzq.tilaswebbackend.service.ReportService;
import com.lzq.tilaswebbackend.vo.NameValueVo;
import com.lzq.tilaswebbackend.vo.ReportListVo;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReportServiceImpl implements ReportService {

    private final ReportMapper reportMapper;

    public ReportServiceImpl(ReportMapper reportMapper) {
        this.reportMapper = reportMapper;
    }

    @Override
    public List<NameValueVo> empGenderData() {
        return reportMapper.empGenderData();
    }

    @Override
    public ReportListVo empJobData() {
        List<NameValueVo> raw = reportMapper.empJobData();
        Map<Integer, Integer> countMap = new HashMap<>();
        for (NameValueVo nv : raw) {
            try {
                countMap.put(Integer.parseInt(nv.getName()), nv.getValue());
            } catch (Exception ignored) {
            }
        }
        List<String> jobList = List.of("教研主管", "学工主管", "其他", "班主任", "咨询师", "讲师");
        List<Integer> dataList = new ArrayList<>();
        for (int i = 1; i <= jobList.size(); i++) {
            dataList.add(countMap.getOrDefault(i, 0));
        }
        return new ReportListVo(jobList, dataList);
    }

    @Override
    public List<NameValueVo> studentDegreeData() {
        List<NameValueVo> raw = reportMapper.studentDegreeData();
        Map<Integer, Integer> countMap = new HashMap<>();
        for (NameValueVo nv : raw) {
            try {
                countMap.put(Integer.parseInt(nv.getName()), nv.getValue());
            } catch (Exception ignored) {
            }
        }
        Map<Integer, String> degreeName = Map.of(
                1, "初中",
                2, "高中",
                3, "大专",
                4, "本科",
                5, "硕士"
        );
        List<NameValueVo> out = new ArrayList<>();
        for (var e : degreeName.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
            out.add(new NameValueVo(e.getValue(), countMap.getOrDefault(e.getKey(), 0)));
        }
        return out;
    }

    @Override
    public ReportListVo studentCountData() {
        List<NameValueVo> raw = reportMapper.studentCountByClazz();
        List<String> clazzList = raw.stream().map(NameValueVo::getName).toList();
        List<Integer> dataList = raw.stream().map(NameValueVo::getValue).toList();
        return new ReportListVo(clazzList, dataList);
    }
}

