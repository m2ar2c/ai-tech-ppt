<template>
  <div class="overview-cards">
    <el-row :gutter="20">
      <el-col :xs="24" :sm="12" :md="8">
        <el-card shadow="hover" class="overview-card" @click.native="emitNavigate('over-million')">
          <div class="overview-card__title">欠税超100万的纳税人</div>
          <div class="overview-card__value">{{ overview.overMillionCount | formatInteger }}</div>
          <div class="overview-card__footer">点击查看欠税明细列表</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="8">
        <el-card shadow="hover" class="overview-card" @click.native="emitNavigate('status')">
          <div class="overview-card__title">纳税人状态统计</div>
          <div class="overview-card__summary" v-if="statusStats && statusStats.length">
            <div class="overview-card__list-item" v-for="item in topStatus" :key="item.status">
              <span>{{ item.status || '未知' }}</span>
              <span>{{ item.totalAmount | formatCurrency }}</span>
            </div>
          </div>
          <div class="overview-card__footer">点击查看按状态统计详情</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="8">
        <el-card shadow="hover" class="overview-card" @click.native="emitNavigate('items')">
          <div class="overview-card__title">征收项目统计</div>
          <div class="overview-card__summary" v-if="itemStats && itemStats.length">
            <div class="overview-card__list-item" v-for="item in topItems" :key="item.item">
              <span>{{ item.item || '未分类' }}</span>
              <span>{{ item.totalAmount | formatCurrency }}</span>
            </div>
          </div>
          <div class="overview-card__footer">点击查看按征收项目统计详情</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'OverviewCards',
  props: {
    overview: {
      type: Object,
      default: () => ({})
    },
    statusStats: {
      type: Array,
      default: () => []
    },
    itemStats: {
      type: Array,
      default: () => []
    }
  },
  computed: {
    topStatus() {
      return (this.statusStats || []).slice(0, 3);
    },
    topItems() {
      return (this.itemStats || []).slice(0, 3);
    }
  },
  methods: {
    emitNavigate(target) {
      this.$emit('navigate', target);
    }
  },
  filters: {
    formatCurrency(value) {
      const number = Number(value || 0);
      return number.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
    },
    formatInteger(value) {
      const number = Number(value || 0);
      return number.toLocaleString('zh-CN');
    }
  }
};
</script>

<style scoped>
.overview-card {
  border-radius: 12px;
  cursor: pointer;
  transition: transform 0.2s ease;
}

.overview-card:hover {
  transform: translateY(-4px);
}

.overview-card__title {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 12px;
}

.overview-card__value {
  font-size: 32px;
  font-weight: 700;
  color: #F56C6C;
  margin-bottom: 12px;
}

.overview-card__summary {
  min-height: 96px;
}

.overview-card__list-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 4px 0;
  color: #606266;
}

.overview-card__footer {
  margin-top: 16px;
  font-size: 13px;
  color: #909399;
}
</style>
