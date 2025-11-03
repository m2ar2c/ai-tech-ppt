<template>
  <div class="detail-page">
    <el-card shadow="never">
      <div slot="header" class="card-header">
        <div>
          <div class="card-title">按纳税人状态统计</div>
          <div class="card-subtitle">点击某一状态查看对应纳税人明细</div>
        </div>
        <el-button type="text" @click="$router.back()">返回</el-button>
      </div>
      <el-table
        :data="statistics"
        border
        v-loading="loading"
        @row-click="handleRowClick"
        highlight-current-row
      >
        <el-table-column prop="status" label="纳税人状态" min-width="180" />
        <el-table-column prop="taxpayerCount" label="纳税人数量" min-width="140" />
        <el-table-column label="欠税金额" min-width="160" align="right">
          <template slot-scope="scope">
            ￥{{ scope.row.totalAmount | formatCurrency }}
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog
      :title="`状态：${selectedStatus || ''}`"
      :visible.sync="detailVisible"
      width="70%"
      @close="clearDetail"
    >
      <el-table :data="taxpayers" v-loading="detailLoading" border>
        <el-table-column prop="taxpayerName" label="纳税人名称" min-width="220" />
        <el-table-column prop="taxItem" label="征收项目" min-width="160" />
        <el-table-column label="欠税金额" min-width="160" align="right">
          <template slot-scope="scope">
            ￥{{ scope.row.taxAmount | formatCurrency }}
          </template>
        </el-table-column>
      </el-table>
      <span slot="footer" class="dialog-footer">
        <el-button @click="detailVisible = false">关闭</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'StatusDetail',
  data() {
    return {
      loading: false,
      statistics: [],
      detailVisible: false,
      detailLoading: false,
      taxpayers: [],
      selectedStatus: ''
    };
  },
  created() {
    this.fetchStatistics();
  },
  methods: {
    async fetchStatistics() {
      this.loading = true;
      try {
        const { data } = await this.$http.get('/dashboard/status');
        this.statistics = data || [];
      } catch (error) {
        this.$message.error('获取状态统计数据失败，请稍后重试');
      } finally {
        this.loading = false;
      }
    },
    async handleRowClick(row) {
      const status = row.status || '';
      this.selectedStatus = status;
      this.detailVisible = true;
      this.detailLoading = true;
      try {
        const { data } = await this.$http.get(`/dashboard/status/${encodeURIComponent(status)}`);
        this.taxpayers = (data && data.taxpayers) || [];
      } catch (error) {
        this.$message.error('获取状态明细失败，请稍后重试');
      } finally {
        this.detailLoading = false;
      }
    },
    clearDetail() {
      this.taxpayers = [];
      this.selectedStatus = '';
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

.dialog-footer {
  text-align: right;
}
</style>
