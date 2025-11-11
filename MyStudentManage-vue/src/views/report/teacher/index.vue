<script setup>
import { ref, onMounted } from 'vue';
import * as echarts from 'echarts';
import { getTeacherPositionApi, getTeacherGenderApi } from '@/api/report';

// 初始化图表实例
let positionChart = null;
let genderChart = null;

// 获取教师职位统计数据
const initPositionChart = async () => {
  try {
    const res = await getTeacherPositionApi();
    if (res.code === 1) {
      const chartDom = document.getElementById('positionChart');
      positionChart = echarts.init(chartDom);
      const option = {
        title: {
          text: '教师职位分布',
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
          data: res.data.map(item => item.position),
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
      positionChart.setOption(option);
    }
  } catch (error) {
    console.error('获取教师职位统计数据失败:', error);
  }
};

// 获取教师性别统计数据
const initGenderChart = async () => {
  try {
    const res = await getTeacherGenderApi();
    if (res.code === 1) {
      const chartDom = document.getElementById('genderChart');
      genderChart = echarts.init(chartDom);
      const option = {
        title: {
          text: '教师性别比例',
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
            value: item.value,
            name: item.name
          }))
        }]
      };
      genderChart.setOption(option);
    }
  } catch (error) {
    console.error('获取教师性别统计数据失败:', error);
  }
};

// 监听窗口大小变化，调整图表大小
const handleResize = () => {
  positionChart?.resize();
  genderChart?.resize();
};

onMounted(() => {
  initPositionChart();
  initGenderChart();
  window.addEventListener('resize', handleResize);
});
</script>


<template>
  <div class="report-container">
    <div class="chart-wrapper">
      <div id="positionChart" class="chart"></div>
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