package org.example.watergatedemo.mapper;

import org.example.watergatedemo.entity.WaterGate;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface WaterGateMapper {
    int insert(WaterGate gate);
    int delete(@Param("code") String wagaCode);
    int update(WaterGate gate);
    WaterGate selectOne(@Param("code") String wagaCode);
    List<WaterGate> selectAll();
}