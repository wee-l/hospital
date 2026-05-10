<template>
  <div class="home-page">
    <!-- Hero Section -->
    <section class="hero-section">
      <div class="hero-bg"></div>
      <div class="hero-content">
        <div class="hero-text fade-in">
          <span class="hero-badge">🏥 在线医疗服务平台</span>
          <h1 class="hero-title">足不出户，<br/>预约挂号更轻松</h1>
          <p class="hero-desc">覆盖多科室专家资源，在线选医生、选时段，<br/>让看病不再排队等待。</p>
          <div class="hero-actions">
            <button class="btn-primary hero-btn" @click="$router.push('/departments')">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="16"/><line x1="8" y1="12" x2="16" y2="12"/></svg>
              立即挂号
            </button>
            <button class="btn-secondary" @click="$router.push('/appointments')">
              查看预约
            </button>
          </div>
        </div>
        <div class="hero-visual fade-in fade-in-delay-2">
          <div class="hero-card-decor">
            <div class="decor-card decor-card-1">
              <span class="decor-icon">👨‍⚕️</span>
              <span class="decor-label">专家在线</span>
              <span class="decor-value">50+</span>
            </div>
            <div class="decor-card decor-card-2">
              <span class="decor-icon">🏛️</span>
              <span class="decor-label">覆盖科室</span>
              <span class="decor-value">12+</span>
            </div>
            <div class="decor-card decor-card-3">
              <span class="decor-icon">✅</span>
              <span class="decor-label">服务人次</span>
              <span class="decor-value">5,000+</span>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Features Section -->
    <section class="features-section">
      <div class="section-container">
        <div class="section-label">服务特色</div>
        <h2 class="section-heading">便捷就医，全程在线</h2>
        <div class="features-grid">
          <div class="feature-card fade-in fade-in-delay-1">
            <div class="feature-icon-wrapper" style="background: linear-gradient(135deg, #ecfeff, #cffafe);">
              <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="#0891b2" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>
            </div>
            <h3 class="feature-title">在线预约</h3>
            <p class="feature-desc">选科室 → 选医生 → 选时段 → 提交，三步完成预约，省时省力。</p>
          </div>
          <div class="feature-card fade-in fade-in-delay-2">
            <div class="feature-icon-wrapper" style="background: linear-gradient(135deg, #f0fdf4, #dcfce7);">
              <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="#22c55e" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>
            </div>
            <h3 class="feature-title">就诊人管理</h3>
            <p class="feature-desc">一个账号可为家人挂号，添加多位就诊人信息，方便快捷。</p>
          </div>
          <div class="feature-card fade-in fade-in-delay-3">
            <div class="feature-icon-wrapper" style="background: linear-gradient(135deg, #fefce8, #fef9c3);">
              <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="#eab308" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="10"/><polyline points="12 6 12 12 16 14"/></svg>
            </div>
            <h3 class="feature-title">灵活取消</h3>
            <p class="feature-desc">预约后 30 分钟内可免费取消，临时变动也无后顾之忧。</p>
          </div>
        </div>
      </div>
    </section>

    <!-- Quick Steps -->
    <section class="steps-section">
      <div class="section-container">
        <div class="section-label">挂号流程</div>
        <h2 class="section-heading">四个步骤完成预约</h2>
        <div class="steps-row">
          <div class="step-item fade-in fade-in-delay-1">
            <div class="step-number">1</div>
            <div class="step-content">
              <h4>选择科室</h4>
              <p>浏览全部科室，找到您需要的科室</p>
            </div>
            <div class="step-arrow">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
            </div>
          </div>
          <div class="step-item fade-in fade-in-delay-2">
            <div class="step-number">2</div>
            <div class="step-content">
              <h4>挑选医生</h4>
              <p>查看医生专长和排班，选择适合的医生</p>
            </div>
            <div class="step-arrow">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
            </div>
          </div>
          <div class="step-item fade-in fade-in-delay-3">
            <div class="step-number">3</div>
            <div class="step-content">
              <h4>选择时段</h4>
              <p>在可预约的时段中选择方便的时间</p>
            </div>
            <div class="step-arrow">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#94a3b8" stroke-width="2"><polyline points="9 18 15 12 9 6"/></svg>
            </div>
          </div>
          <div class="step-item fade-in fade-in-delay-4">
            <div class="step-number">4</div>
            <div class="step-content">
              <h4>提交预约</h4>
              <p>选择就诊人，确认信息，完成预约</p>
            </div>
          </div>
        </div>
        <div class="steps-cta">
          <button class="btn-primary hero-btn" @click="$router.push('/departments')">
            开始挂号
          </button>
        </div>
      </div>
    </section>

    <!-- CTA -->
    <section class="cta-section">
      <div class="cta-card">
        <h2>还没有账号？</h2>
        <p>注册后可享受在线挂号、就诊人管理、预约查询等全部服务。</p>
        <div class="cta-actions">
          <button class="btn-primary hero-btn" @click="$router.push('/register')">立即注册</button>
          <button class="btn-secondary" @click="$router.push('/login')">已有账号，登录</button>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
/* === Hero === */
.hero-section {
  position: relative;
  overflow: hidden;
  padding: 80px 24px 60px;
}

.hero-bg {
  position: absolute;
  inset: 0;
  background: linear-gradient(135deg, #f0f9ff 0%, #ecfeff 50%, #f0fdf4 100%);
  z-index: 0;
}

.hero-bg::after {
  content: '';
  position: absolute;
  top: -50%;
  right: -20%;
  width: 600px;
  height: 600px;
  background: radial-gradient(circle, rgba(8,145,178,0.06) 0%, transparent 70%);
  border-radius: 50%;
}

.hero-content {
  max-width: 960px;
  margin: 0 auto;
  position: relative;
  z-index: 1;
  display: flex;
  align-items: center;
  gap: 60px;
}

.hero-text {
  flex: 1;
}

.hero-badge {
  display: inline-flex;
  padding: 4px 14px;
  background: var(--primary-bg);
  color: var(--primary);
  border-radius: 20px;
  font-size: 13px;
  font-weight: 500;
  margin-bottom: 16px;
}

.hero-title {
  font-size: 40px;
  font-weight: 700;
  line-height: 1.2;
  color: var(--text-primary);
  margin: 0 0 16px;
  letter-spacing: -1px;
}

.hero-desc {
  font-size: 16px;
  line-height: 1.7;
  color: var(--text-secondary);
  margin: 0 0 28px;
}

.hero-actions {
  display: flex;
  gap: 12px;
  align-items: center;
}

.hero-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 12px 28px;
  border-radius: 10px;
  border: none;
  background: var(--primary-gradient);
  color: white;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.25s ease;
  box-shadow: 0 4px 14px rgba(8, 145, 178, 0.3);
}

.hero-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(8, 145, 178, 0.4);
}

.btn-secondary {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 12px 24px;
  border-radius: 10px;
  border: 1px solid var(--border);
  background: white;
  color: var(--text-secondary);
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.25s ease;
}

.btn-secondary:hover {
  border-color: var(--primary);
  color: var(--primary);
  background: var(--primary-bg);
}

/* Hero Visual */
.hero-visual {
  flex: 0 0 320px;
}

.hero-card-decor {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.decor-card {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 16px 20px;
  background: white;
  border-radius: 14px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.06);
  border: 1px solid rgba(226,232,240,0.6);
}

.decor-card-1 { transform: translateX(0); }
.decor-card-2 { transform: translateX(20px); }
.decor-card-3 { transform: translateX(10px); }

.decor-icon { font-size: 24px; }
.decor-label { 
  flex: 1;
  font-size: 14px;
  color: var(--text-secondary);
  font-weight: 500;
}
.decor-value {
  font-size: 20px;
  font-weight: 700;
  color: var(--primary);
}

/* === Sections Common === */
.section-container {
  max-width: 960px;
  margin: 0 auto;
  padding: 60px 24px;
  text-align: center;
}

.section-label {
  display: inline-flex;
  padding: 3px 12px;
  background: var(--primary-bg);
  color: var(--primary);
  border-radius: 20px;
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 1px;
  margin-bottom: 12px;
}

.section-heading {
  font-size: 28px;
  font-weight: 700;
  color: var(--text-primary);
  margin: 0 0 40px;
}

/* === Features === */
.features-section {
  background: white;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.feature-card {
  padding: 32px 24px;
  background: var(--bg-alt);
  border-radius: 14px;
  border: 1px solid var(--border-light);
  text-align: left;
  transition: all 0.25s ease;
}

.feature-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-md);
  border-color: var(--border);
}

.feature-icon-wrapper {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 16px;
}

.feature-title {
  font-size: 17px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0 0 8px;
}

.feature-desc {
  font-size: 14px;
  line-height: 1.6;
  color: var(--text-secondary);
  margin: 0;
}

/* === Steps === */
.steps-section {
  background: var(--bg-page);
}

.steps-row {
  display: flex;
  flex-direction: column;
  gap: 0;
  max-width: 640px;
  margin: 0 auto 32px;
}

.step-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px 0;
  position: relative;
}

.step-item:not(:last-child)::after {
  content: '';
  position: absolute;
  left: 24px;
  top: 68px;
  bottom: -10px;
  width: 2px;
  background: linear-gradient(to bottom, var(--primary), transparent);
}

.step-number {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  background: var(--primary-gradient);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  font-weight: 700;
  flex-shrink: 0;
  box-shadow: 0 2px 8px rgba(8,145,178,0.25);
}

.step-content {
  flex: 1;
  text-align: left;
}

.step-content h4 {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0 0 4px;
}

.step-content p {
  font-size: 14px;
  color: var(--text-secondary);
  margin: 0;
}

.step-arrow {
  flex-shrink: 0;
}

.steps-cta {
  margin-top: 8px;
}

/* === CTA === */
.cta-section {
  padding: 60px 24px;
}

.cta-card {
  max-width: 640px;
  margin: 0 auto;
  padding: 48px 40px;
  background: linear-gradient(135deg, #0f172a 0%, #1e293b 100%);
  border-radius: 20px;
  text-align: center;
  color: white;
}

.cta-card h2 {
  font-size: 28px;
  font-weight: 700;
  margin: 0 0 12px;
  color: white;
}

.cta-card p {
  font-size: 15px;
  color: #94a3b8;
  margin: 0 0 28px;
  line-height: 1.6;
}

.cta-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
}

.cta-actions .btn-secondary {
  background: transparent;
  border-color: rgba(255,255,255,0.2);
  color: rgba(255,255,255,0.8);
}

.cta-actions .btn-secondary:hover {
  border-color: rgba(255,255,255,0.5);
  color: white;
  background: rgba(255,255,255,0.08);
}

/* === Responsive === */
@media (max-width: 768px) {
  .hero-content {
    flex-direction: column;
    gap: 32px;
  }
  .hero-title { font-size: 28px; }
  .hero-visual { flex: none; width: 100%; }
  .decor-card-2 { transform: translateX(0); }
  .features-grid { grid-template-columns: 1fr; }
  .cta-card { padding: 32px 24px; }
  .cta-actions { flex-direction: column; }
}
</style>
