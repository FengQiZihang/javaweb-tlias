-- =============================================
-- 部门管理模块 dept_mapper
-- =============================================

-- [findAll] 查询所有部门，按更新时间降序排列
select id, name, create_time, update_time
from dept
order by update_time desc;

-- [deleteById] 根据id删除部门（示例删除id=1）
delete from dept
where id = 1;

-- [insert] 新增部门（示例插入测试数据）
insert into dept (name, create_time, update_time)
values ('测试部门', now(), now());

-- [getById] 根据id查询部门信息（示例查询id=1）
select id, name, create_time, update_time
from dept
where id = 1;

-- [update] 修改部门信息（示例把id=1的部门名改成‘运营部’）
update dept
set name = '运营部',
    update_time = now()
where id = 1;


-- =============================================
-- 员工管理模块 emp_mapper
-- =============================================

-- [list] 查询所有员工及其部门名称（基础查询）
select e.*, d.name as dept_name
from emp e
         left join dept d on e.dept_id = d.id;

-- [list] 分页查询员工（示例每页5条，第一页）
select e.*, d.name as dept_name
from emp e
         left join dept d on e.dept_id = d.id
order by e.update_time desc
limit 0, 5;

-- [list] 查询员工总记录数（分页时使用）
select count(*)
from emp e
         left join dept d on e.dept_id = d.id;

-- [list] 条件查询员工（示例：名字包含'阮'，性别=1，入职日期在2010-01-01到2015-01-01之间）
select e.*, d.name as dept_name
from emp e
         left join dept d on e.dept_id = d.id
where e.name like concat('%', '阮', '%')
  and e.gender = 1
  and e.entry_date between '2010-01-01' and '2015-01-01'
order by e.update_time desc;

-- [insert] 保存员工基本信息（示例插入一条员工记录）
insert into emp (username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)
values ('lingpingzhi', '凌平之', 1, '13309090031', 2, 6800, 'https://web-framework.oss-cn-hangzhou.aliyuncs.com/2023/1.jpg', '2023-10-19', 2, '2023-10-20 20:44:54', '2023-11-09 09:41:04');

-- [deleteByIds] 根据id列表批量删除员工（示例删除id=1,2,3）
delete from emp
where id in (1, 2, 3);

-- [getById] 根据id查询员工及工作经历（示例查询id=1）
select e.*,
       expr.id         as expr_id,
       expr.emp_id     as expr_emp_id,
       expr.begin      as expr_begin,
       expr.end        as expr_end,
       expr.company    as expr_company,
       expr.job        as expr_job
from emp e
         left join emp_expr expr on e.id = expr.emp_id
where e.id = 1;

-- [updateById] 根据id修改员工基本信息（示例更新id=1为张三）
update emp
set username    = 'zhangsan',
    password    = '654321',
    name        = '张三',
    gender      = 1,
    phone       = '13888888888',
    job         = 2,
    salary      = 8000,
    image       = 'https://web-framework.oss-cn-hangzhou.aliyuncs.com/2023/1.jpg',
    entry_date  = '2023-10-20',
    dept_id     = 2,
    update_time = now()
where id = 1;

-- [findAll] 查询所有员工信息（按 update_time 降序）
select id, username, name, gender, phone, job, salary,
       image, entry_date, dept_id,
       create_time, update_time
from emp
order by update_time desc;

-- [countByDeptId] 根据部门ID统计员工人数
--      示例：统计部门 id = 1 的在职员工数量
select count(*)
from emp
where dept_id = 1;

-- [countEmpJobData] 统计各职位员工人数
select (case
            when job = 1 then '班主任'
            when job = 2 then '讲师'
            when job = 3 then '学工主管'
            when job = 4 then '教研主管'
            when job = 5 then '咨询师'
            else              '其他'
    end)      as job_name,
       count(*)   as emp_count
from emp
group by job
order by emp_count;

-- [countEmpGenderData] 统计性别人数
select if(gender = 1, '男性员工', '女性员工') as name,
       count(*)                             as value
from emp
group by gender;


-- =============================================
-- 员工工作经历模块 emp_expr_mapper
-- =============================================

-- [insertBatch] 批量保存员工工作经历（示例插入两条记录）
insert into emp_expr (emp_id, begin, end, company, job)
values (37, '2015-01-01', '2018-01-01', '腾讯', 'Java 开发工程师'),
       (37, '2018-01-01', '2023-10-19', '阿里巴巴', 'Java 架构师');

-- [deleteByEmpIds] 根据员工id批量删除工作经历（示例删除emp_id=1,2,3）
delete from emp_expr
where emp_id in (1, 2, 3);


-- =============================================
-- 操作日志模块 emp_log_mapper
-- =============================================

-- [insert] 插入操作日志（示例记录一条日志）
insert into emp_log (operate_time, info)
values (now(), '新增员工：张三');


-- =============================================
-- 班级管理模块 clazz_mapper
-- =============================================

-- [findAll] 查询所有班级，按 update_time 降序
select id, name, room, begin_date, end_date, master_id, subject,
       create_time, update_time
from clazz
order by update_time desc;

-- [deleteById] 根据 id 删除班级（示例删除 id = 3）
delete from clazz
where id = 3;

-- [insert] 新增班级（示例插入 “JavaEE就业180期”）
insert into clazz (name, room, begin_date, end_date, master_id, subject, create_time, update_time)
values ('JavaEE就业180期', '302',
        '2025-03-15', '2025-10-20',
        7, 1,
        now(), now());

-- [getById] 根据 id 查询班级信息（示例查询 id = 2）
select id, name, room, begin_date, end_date, master_id, subject, create_time, update_time
from clazz
where id = 2;

-- [updateById] 根据 id 更新班级信息（演示完整字段写法）
-- 说明：在 MyBatis XML 中使用 <set><if …/></set> 可实现按需动态更新；
-- 这里给出一条“全字段”示例，方便比对调试。
update clazz
set name        = 'JavaEE就业180期',
    room        = '210A',
    begin_date  = '2025-03-15',
    end_date    = '2025-10-20',
    master_id   = 7,
    subject     = 1,
    update_time = now()
where id = 2;

-- [list] 班级条件分页查询（PageHelper 版本，去掉 LIMIT）
--      示例：名称包含 'Java'，结课日期在 2025-01-01 ~ 2025-12-31 之间
select c.*,
       e.name                                                  as masterName,
       (case
            when c.begin_date > now() then '未开班'
            when now() > c.end_date   then '已结课'
            else                           '在读中' end)       as status
from clazz c
         left join emp e on c.master_id = e.id
where c.name like concat('%','Java','%')
  and c.end_date between '2025-01-01' and '2025-12-31'
order by c.update_time desc;


-- =============================================
-- 学员管理模块 student_mapper
-- =============================================

-- [list] 学员条件分页查询
--      示例：姓名含 '张'，学历 = 4（本科），clazzId = 1；pageSize = 10，第 1 页
select s.*, c.name as clazz_name
from student s
         left join clazz c on s.clazz_id = c.id
where s.name   like concat('%','张','%')
  and s.degree = 4
  and s.clazz_id = 1
order by s.update_time desc;

-- [insert] 新增学员（示例插入一名新学员）
insert into student (name, no, gender, phone, id_card, is_college, address,
                     degree, graduation_date, clazz_id,
                     violation_count, violation_score,
                     create_time, update_time)
values ('白展堂', '2025002001', 1, '13900006666', '110101199001019999',
        0, '北京市大兴区黄村镇 99 号',
        4, '2023-07-01', 2,
        0, 0,
        now(), now());

-- [getById] 根据 id 查询学员信息（示例查询 id = 5）
select *
from student
where id = 5;

-- [update] 根据 id 更新学员信息（演示完整字段写法）
update student
set name             = '白展堂',
    no               = '2025002001',
    gender           = 1,
    phone            = '13888888888',
    id_card          = '110101199001019999',
    is_college       = 0,
    address          = '北京市大兴区黄村镇 99 号',
    degree           = 4,
    graduation_date  = '2023-07-01',
    clazz_id         = 2,
    violation_count  = 0,
    violation_score  = 0,
    update_time      = now()
where id = 5;

-- [delete] 批量删除学员（示例删除 id = 12,15,18）
delete from student
where id in (12, 15, 18);

-- [updateViolation] 违纪处理（示例：id = 7，扣 5 分）
update student
set violation_count = violation_count + 1,
    violation_score = violation_score + 5,
    update_time     = now()
where id = 7;

-- [countStudentDegreeData] 学员学历统计
select (case
            when degree = 1 then '初中'
            when degree = 2 then '高中'
            when degree = 3 then '大专'
            when degree = 4 then '本科'
            when degree = 5 then '硕士'
            when degree = 6 then '博士'
            else              '其他' end)  as name,
       count(*)                            as value
from student
group by degree
order by value;

-- [countStudentCountData] 班级人数统计
select c.name                                  as clazz_name,
       count(s.id)                             as student_total
from clazz c
         left join student s on s.clazz_id = c.id
group by c.name
order by student_total;
