<template>
  <div class="overview-page">
    <el-card class="summary-card" shadow="never">
      <div class="summary-card__header">
        <div>
          <div class="summary-card__title">税收欠款总览</div>
          <div class="summary-card__subtitle">基于税务欠款表 tax_arrearage 的实时统计</div>
        </div>
        <el-button type="primary" icon="el-icon-refresh" @click="fetchOverview" :loading="loading">
          刷新数据
        </el-button>
      </div>
      <el-row :gutter="20" class="summary-card__metrics">
        <el-col :xs="24" :sm="12" :md="8">
          <div class="metric">
            <div class="metric__label">累计欠税金额</div>
            <div class="metric__value">￥{{ overview.totalArrearageAmount | formatCurrency }}</div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="8">
          <div class="metric">
            <div class="metric__label">纳税人数量</div>
            <div class="metric__value">{{ overview.taxpayerCount | formatInteger }}</div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="8">
          <div class="metric">
            <div class="metric__label">欠税超100万的纳税人</div>
            <div class="metric__value metric__value--highlight">{{ overview.overMillionCount | formatInteger }}</div>
          </div>
        </el-col>
      </el-row>
    </el-card>

    <overview-cards
      class="overview-page__cards"
      :overview="overview"
      :status-stats="statusStats"
      :item-stats="itemStats"
      @navigate="handleNavigate"
    />

    <el-row :gutter="20">
      <el-col :xs="24" :md="12">
        <el-card shadow="never">
          <div slot="header" class="card-header">
            <span>按纳税人状态统计</span>
            <el-button type="text" @click="handleNavigate('status')">查看详情</el-button>
          </div>
          <el-table :data="statusStats" size="small" v-loading="loading">
            <el-table-column prop="status" label="纳税人状态" min-width="120" />
            <el-table-column prop="taxpayerCount" label="纳税人数量" min-width="120" />
            <el-table-column label="欠税金额" min-width="140">
              <template slot-scope="scope">
                ￥{{ scope.row.totalAmount | formatCurrency }}
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :xs="24" :md="12">
        <el-card shadow="never">
          <div slot="header" class="card-header">
            <span>按征收项目统计</span>
            <el-button type="text" @click="handleNavigate('items')">查看详情</el-button>
          </div>
          <el-table :data="itemStats" size="small" v-loading="loading">
            <el-table-column prop="item" label="征收项目" min-width="140" />
            <el-table-column prop="taxpayerCount" label="纳税人数量" min-width="120" />
            <el-table-column label="欠税金额" min-width="140">
              <template slot-scope="scope">
                ￥{{ scope.row.totalAmount | formatCurrency }}
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import OverviewCards from '@/components/OverviewCards.vue';

export default {
  name: 'Overview',
  components: { OverviewCards },
  data() {
    return {
      loading: false,
      overview: {
        totalArrearageAmount: 0,
        taxpayerCount: 0,
        overMillionCount: 0
      },
      statusStats: [],
      itemStats: []
    };
  },
  created() {
    this.fetchOverview();
  },
  methods: {
    async fetchOverview() {
      this.loading = true;
      try {
        const { data } = await this.$http.get('/dashboard/overview');
        this.overview = {
          totalArrearageAmount: data.totalArrearageAmount || 0,
          taxpayerCount: data.taxpayerCount || 0,
          overMillionCount: data.overMillionCount || 0
        };
        this.statusStats = data.statusStatistics || [];
        this.itemStats = data.itemStatistics || [];
      } catch (error) {
        this.$message.error('获取总览数据失败，请稍后重试');
      } finally {
        this.loading = false;
      }
    },
    handleNavigate(target) {
      if (target === 'over-million') {
        this.$router.push('/over-million');
      } else if (target === 'status') {
        this.$router.push('/status');
      } else if (target === 'items') {
        this.$router.push('/items');
      }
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
.overview-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.summary-card__header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.summary-card__title {
  font-size: 22px;
  font-weight: 600;
  margin-bottom: 8px;
}

.summary-card__subtitle {
  color: #909399;
}

.summary-card__metrics {
  margin-top: 12px;
}

.metric {
  background-color: #f0f9eb;
  border-radius: 12px;
  padding: 16px;
}

.metric__label {
  color: #606266;
  margin-bottom: 8px;
}

.metric__value {
  font-size: 24px;
  font-weight: 700;
  color: #67C23A;
}

.metric__value--highlight {
  color: #F56C6C;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}
</style>
