<template>
  <div class="detail-page">
    <el-card shadow="never">
      <div slot="header" class="card-header">
        <div>
          <div class="card-title">欠税金额超过100万的纳税人</div>
          <div class="card-subtitle">展示所有欠税金额达到或超过100万元的纳税人明细</div>
        </div>
        <el-button type="text" @click="$router.back()">返回</el-button>
      </div>
      <el-table :data="taxpayers" v-loading="loading" border>
        <el-table-column prop="taxpayerName" label="纳税人名称" min-width="200" />
        <el-table-column prop="taxpayerStatus" label="纳税人状态" min-width="160" />
        <el-table-column prop="taxItem" label="征收项目" min-width="160" />
        <el-table-column label="欠税金额" min-width="160" align="right">
          <template slot-scope="scope">
            ￥{{ scope.row.taxAmount | formatCurrency }}
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'OverMillion',
  data() {
    return {
      loading: false,
      taxpayers: []
    };
  },
  created() {
    this.fetchTaxpayers();
  },
  methods: {
    async fetchTaxpayers() {
      this.loading = true;
      try {
        const { data } = await this.$http.get('/dashboard/over-million');
        this.taxpayers = data || [];
      } catch (error) {
        this.$message.error('获取纳税人欠税数据失败，请稍后重试');
      } finally {
        this.loading = false;
      }
    }
  },
  filters: {
    formatCurrency(value) {
      const number = Number(value || 0);
      return number.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
    }
  }
};
</script>

<style scoped>
.detail-page {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 8px;
}

.card-subtitle {
  color: #909399;
}
</style>
