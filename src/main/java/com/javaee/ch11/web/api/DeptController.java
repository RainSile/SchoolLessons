package com.javaee.ch11.web.api;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.javaee.ch11.common.response.ResultVo;
import com.javaee.ch11.entity.Dept;
import com.javaee.ch11.service.DeptService;
import com.javaee.ch11.web.dto.DeptDto;
import com.javaee.ch11.web.dto.queryDto.DeptQueryDto;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dept")
public class DeptController {

    @Autowired
    private DeptService deptService;

    @PostMapping
    public ResultVo<?> add(@RequestBody DeptDto deptDto) {
        Dept dept = new Dept();
        BeanUtils.copyProperties(deptDto, dept);
        deptService.save(dept);
        return ResultVo.ok();
    }

    @PutMapping
    public ResultVo<?> update(@RequestBody DeptDto deptDto) {
        Dept dept = new Dept();
        BeanUtils.copyProperties(deptDto, dept);
        deptService.updateById(dept);
        return ResultVo.ok();
    }

    @DeleteMapping("/{id}")
    public ResultVo<?> delete(@PathVariable Long id) {
        deptService.removeById(id);
        return ResultVo.ok();
    }

    @PostMapping("/search")
    public ResultVo<List<Dept>> search(@RequestBody DeptQueryDto queryDto) {
        LambdaQueryWrapper<Dept> wrapper = new LambdaQueryWrapper<>();
        if (queryDto != null) {
            wrapper.like(StringUtils.isNotBlank(queryDto.getName()), Dept::getName, queryDto.getName())
                    .like(StringUtils.isNotBlank(queryDto.getManager()), Dept::getManager, queryDto.getManager());
        }
        List<Dept> depts = deptService.list(wrapper);
        return ResultVo.ok(depts);
    }

    @GetMapping("/{id}")
    public ResultVo<Dept> getById(@PathVariable Long id) {
        Dept dept = deptService.getById(id);
        return ResultVo.ok(dept);
    }
}
