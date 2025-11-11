<script setup>
import { ref, onMounted } from 'vue';
import * as echarts from 'echarts';
import { getClassStudentsApi, getStudentGenderApi } from '@/api/report';

// 初始化图表实例
let classChart = null;
let genderChart = null;

// 获取班级学生人数统计数据
const initClassChart = async () => {
  try {
    const res = await getClassStudentsApi();
    if (res.code === 1) {
      const chartDom = document.getElementById('classChart');
      classChart = echarts.init(chartDom);
      const option = {
        title: {
          text: '班级学生人数分布',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        xAxis: {
          type: 'category',
          data: res.data.map(item => item.name),
          axisLabel: {
            interval: 0,
            rotate: 30
          }
        },
        yAxis: {
          type: 'value',
          name: '人数'
        },
        series: [{
          data: res.data.map(item => item.count),
          type: 'bar',
          showBackground: true,
          backgroundStyle: {
            color: 'rgba(180, 180, 180, 0.2)'
          }
        }]
      };
      classChart.setOption(option);
    }
  } catch (error) {
    console.error('获取班级学生人数统计数据失败:', error);
  }
};

// 获取学生性别统计数据
const initGenderChart = async () => {
  try {
    const res = await getStudentGenderApi();
    if (res.code === 1) {
      const chartDom = document.getElementById('genderChart');
      genderChart = echarts.init(chartDom);
      const option = {
        title: {
          text: '学生性别比例',
          left: 'center'
        },
        tooltip: {
          trigger: 'item'
        },
        series: [{
          type: 'pie',
          radius: ['40%', '70%'],
          itemStyle: {
            borderRadius: 10,
            borderColor: '#fff',
            borderWidth: 2
          },
          label: {
            show: true,
            formatter: '{b}: {c}人 ({d}%)'
          },
          data: res.data.map(item => ({
            value: item.count,
            name: item.gender
          }))
        }]
      };
      genderChart.setOption(option);
    }
  } catch (error) {
    console.error('获取学生性别统计数据失败:', error);
  }
};

// 监听窗口大小变化，调整图表大小
const handleResize = () => {
  classChart?.resize();
  genderChart?.resize();
};

onMounted(() => {
  initClassChart();
  initGenderChart();
  window.addEventListener('resize', handleResize);
});
</script>


<template>
  <div class="report-container">
    <div class="chart-wrapper">
      <div id="classChart" class="chart"></div>
      <div id="genderChart" class="chart"></div>
    </div>
  </div>
</template>


<style scoped>
.report-container {
  padding: 20px;
}

.chart-wrapper {
  display: flex;
  justify-content: space-between;
  gap: 20px;
}

.chart {
  width: 50%;
  height: 400px;
  background: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
</style>