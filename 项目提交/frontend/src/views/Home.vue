<template>
  <div class="page">
    <el-card class="hero">
      <h1>欢迎使用在线挂号系统</h1>
      <p>足不出户，预约心仪的医生。挂号便捷，省时省力。</p>
      <el-button type="primary" size="large" @click="$router.push('/departments')">
        立即挂号
      </el-button>
    </el-card>

    <el-row :gutter="16" style="margin-top: 24px">
      <el-col :span="8">
        <el-card>
          <h3>📋 在线挂号</h3>
          <p>选择科室、医生、日期时段，快速完成预约。</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <h3>👨‍⚕️ 专家团队</h3>
          <p>多个科室的资深医生在线坐诊，便民利民。</p>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <h3>🕒 灵活管理</h3>
          <p>预约 30 分钟内可免费取消，方便快捷。</p>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.hero {
  text-align: center;
  padding: 40px 0;
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
}
.hero :deep(.el-card__body) { text-align: center; }
.hero h1 { color: white; margin: 0 0 12px; }
.hero p { margin: 0 0 24px; }
</style>
