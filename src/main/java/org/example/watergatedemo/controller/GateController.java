package org.example.watergatedemo.controller;

import org.example.watergatedemo.entity.WaterGate;
import org.example.watergatedemo.mapper.WaterGateMapper;
import org.example.watergatedemo.util.Result;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/gate")
public class GateController {
    @Resource
    private WaterGateMapper mapper;

    @PostMapping("/add")
    public Result<Void> add(@RequestBody WaterGate gate){
        gate.setUpdateDate(LocalDateTime.now());
        mapper.insert(gate);
        return Result.success(null);
    }

    @DeleteMapping("/{code}")
    public Result<Void> delete(@PathVariable String code){
        mapper.delete(code);
        return Result.success(null);
    }

    @PutMapping("/edit")
    public Result<Void> edit(@RequestBody WaterGate gate){
        gate.setUpdateDate(LocalDateTime.now());
        mapper.update(gate);
        return Result.success(null);
    }

    @GetMapping("/{code}")
    public Result<WaterGate> getOne(@PathVariable String code){
        return Result.success(mapper.selectOne(code));
    }

    @GetMapping("/list")
    public Result<List<WaterGate>> list(){
        return Result.success(mapper.selectAll());
    }
}