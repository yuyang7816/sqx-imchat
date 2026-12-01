<template>
    <DefinScrollbar height="100%" :showUpBt="true">
        <div class="dc-page">
            <!-- 顶区：hero + 筛选白卡 -->
            <div class="dc-top-row">
                <div class="nf-page-hero dc-hero">
                    <span class="hero-badge">数据中心</span>
                    <h2 class="hero-title">运营概览</h2>
                    <p class="hero-desc">实时掌握用户增长与支付数据，支持按天 / 月 / 年筛选分析</p>
                </div>
                <div class="nf-filter-card dc-filter">
                    <div class="filter-head">
                        <el-icon><Filter /></el-icon>
                        筛选条件
                    </div>
                    <div class="dc-filter-form">
                        <el-select
                            v-model="dataContainer.flag"
                            style="width: 140px"
                            @change="orderfenxi()"
                        >
                            <el-option
                                v-for="(item, index) in dataContainer.flags"
                                :key="index"
                                :label="item.label"
                                :value="item.value"
                            />
                        </el-select>
                        <el-date-picker
                            v-model="dataContainer.info"
                            type="date"
                            placeholder="选择时间"
                            format="YYYY-MM-DD"
                            date-format="MMM DD, YYYY"
                            time-format="HH:mm"
                            @change="animeOrder()"
                        />
                    </div>
                </div>
            </div>

            <!-- KPI 四列 -->
            <div class="dc-kpi-row">
                <div class="dc-kpi-card">
                    <div class="dc-kpi-icon">
                        <el-icon><User /></el-icon>
                    </div>
                    <div class="dc-kpi-body">
                        <div class="dc-kpi-label">总用户数</div>
                        <div class="dc-kpi-value">
                            <span>{{ dataContainer.tableData.userCount ? dataContainer.tableData.userCount : 0 }}</span>人
                        </div>
                    </div>
                </div>
                <div class="dc-kpi-card">
                    <div class="dc-kpi-icon dc-kpi-icon--day">
                        <el-icon><Sunrise /></el-icon>
                    </div>
                    <div class="dc-kpi-body">
                        <div class="dc-kpi-label">今日新增</div>
                        <div class="dc-kpi-value">
                            <span>{{ dataContainer.tableData.dayUserCount ? dataContainer.tableData.dayUserCount : 0 }}</span>人
                        </div>
                    </div>
                </div>
                <div class="dc-kpi-card">
                    <div class="dc-kpi-icon dc-kpi-icon--month">
                        <el-icon><Calendar /></el-icon>
                    </div>
                    <div class="dc-kpi-body">
                        <div class="dc-kpi-label">本月新增</div>
                        <div class="dc-kpi-value">
                            <span>{{ dataContainer.tableData.monthUserCount ? dataContainer.tableData.monthUserCount : 0 }}</span>人
                        </div>
                    </div>
                </div>
                <div class="dc-kpi-card">
                    <div class="dc-kpi-icon dc-kpi-icon--year">
                        <el-icon><TrendCharts /></el-icon>
                    </div>
                    <div class="dc-kpi-body">
                        <div class="dc-kpi-label">本年新增</div>
                        <div class="dc-kpi-value">
                            <span>{{ dataContainer.tableData.yearUserCount ? dataContainer.tableData.yearUserCount : 0 }}</span>人
                        </div>
                    </div>
                </div>
            </div>

            <!-- 双列明细：tabs + stat-tile 网格 -->
            <div class="dc-detail-card">
                <el-tabs
                    v-model="dataContainer.activeName"
                    class="dc-tabs"
                    @tab-click="handleClick"
                >
                    <el-tab-pane label="用户分析" name="first">
                        <div class="dc-section-head">用户分析</div>
                        <div class="dc-stat-grid">
                            <div class="dc-stat-tile">
                                <div class="dc-stat-label">总用户统计</div>
                                <div class="dc-stat-value">
                                    <span>{{ dataContainer.userStat.totalNumber ? dataContainer.userStat.totalNumber : 0 }}</span>人
                                </div>
                            </div>
                            <div class="dc-stat-tile">
                                <div class="dc-stat-label">普通用户</div>
                                <div class="dc-stat-value">
                                    <span>{{ dataContainer.userStat.userNumber ? dataContainer.userStat.userNumber : 0 }}</span>人
                                </div>
                            </div>
                            <div class="dc-stat-tile">
                                <div class="dc-stat-label">vip用户</div>
                                <div class="dc-stat-value">
                                    <span>{{ dataContainer.userStat.vipUserNumber ? dataContainer.userStat.vipUserNumber : 0 }}</span>人
                                </div>
                            </div>
                        </div>
                    </el-tab-pane>
                    <el-tab-pane label="支付统计" name="sixth">
                        <div class="dc-section-head">支付统计</div>
                        <div class="dc-stat-grid">
                            <div class="dc-stat-tile">
                                <div class="dc-stat-label">支付总金额</div>
                                <div class="dc-stat-value">
                                    <span>{{ dataContainer.zongMoney ? dataContainer.zongMoney : 0 }}</span>元
                                </div>
                            </div>
                            <div
                                v-for="(item, index) in dataContainer.withdrawDataZf"
                                :key="index"
                                class="dc-stat-tile"
                            >
                                <div class="dc-stat-label">{{ item.name }}</div>
                                <div class="dc-stat-value">
                                    <span>{{ item.amount ? item.amount : '0' }}</span>元
                                </div>
                            </div>
                        </div>
                    </el-tab-pane>
                </el-tabs>
            </div>
        </div>
    </DefinScrollbar>
</template>
<script>
/**
 * 首页
 */
import { defineComponent, reactive } from 'vue';
import { Calendar, Filter, Sunrise, TrendCharts, User } from '@element-plus/icons-vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import DefinScrollbar from '@/components/definScrollbar.vue';
import http from '@/http/request.js';

export default defineComponent({
    components: {
        SvgIcon,
        DefinScrollbar,
        User,
        Filter,
        Sunrise,
        Calendar,
        TrendCharts,
    },
    setup() {
        const dataContainer = reactive({
            name: import.meta.env.VITE_APP_name,
            loading: false,
            activeName: 'first',
            totalUsers: '',
            tableData: {},
            userStat: {},
            chongzhiData: {},
            flag: 'day',
            flags: [
                {
                    value: 'day',
                    label: '按天查询'
                }, {
                    value: 'month',
                    label: '按月查询'
                }, {
                    value: 'year',
                    label: '按年查询'
                }
            ],
            info: getNowTime(),
            withdrawDataZf: [],
            zongMoney: 0,


        });

        // 获取时间
        function getNowTime() {
            const now = new Date();
            const year = now.getFullYear(); //得到年份
            const month = now.getMonth(); //得到月份
            const date = now.getDate(); //得到日期
            const hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
            const mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
            const ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
            console.log(month)
            const month1 = month + 1;
            const month2 = month1.toString().padStart(2, "0");
            const date1 = date.toString().padStart(2, "0");
            var defaultDate = `${year}-${month2}-${date1}`;
            // var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;

            return defaultDate;
        }
        getNowTime();
        // 选择日期类型
        function orderfenxi() {
            userData()
            rechSelect()
        }
        // 选择日期
        function animeOrder() {
            userData()
            rechSelect()
        }
        // 用户统计
        function _getData() {
            http.get('admin/index/homeStatistics', {}).then((res) => {
                console.log(res.data)
                if (res.code == 0) {
                    dataContainer.tableData = res.data;

                }
            })
        };
        // 用户分析
        function userData() {
            const datas = {
                findDate: dataContainer.info,
                findType: dataContainer.flag
            }
            http.get('admin/index/userAnalysis', {
                params: datas
            }, {
                headers: {
                    'Content-Type': 'application/json'
                }
            }).then((res) => {
                console.log(res.data)
                if (res.code == 0) {
                    dataContainer.userStat = res.data;
                    console.log(userStat)
                }
            })
        };
        //支付统计
        function rechSelect() {
            const datas = {
                data: dataContainer.info,
                type: dataContainer.flag
            }
            http.post('admin/payDetails/payStatistics', {

                findDate: dataContainer.info,
                findType: dataContainer.flag,
            }, {
                headers: {
                    'Content-Type': 'application/json'
                }
            }).then((res) => {
                console.log(res.data)
                dataContainer.withdrawDataZf = []
                dataContainer.zongMoney = 0
                for (const i in dataContainer.withdrawDataZf) {
                    if (Number(dataContainer.withdrawDataZf[i].amount) > 0) {
                        dataContainer.zongMoney = dataContainer.zongMoney + Number(dataContainer.withdrawDataZf[i].amount)
                    }
                }
                let returnData = res.data
                dataContainer.withdrawDataZf = returnData
            })
        };

        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            if (event.srcElement.innerText == '用户分析') {
                dataContainer.info = getNowTime()
                userData()
            }
            if (event.srcElement.innerText == '支付统计') {
                dataContainer.info = getNowTime()
                rechSelect()
            }
        };
        _getData();
        userData();
        return {
            dataContainer,
            _getData,
            userData,
            handleClick,
            getNowTime,
            orderfenxi,
            animeOrder,

        };
    },
});


</script>

<style lang="scss" scoped>
.dc-page {
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    min-height: 100%;
    color: var(--nf-text-primary, #1a2433);
}

/* ── 顶区 hero + 筛选 ── */
.dc-top-row {
    display: flex;
    gap: var(--nf-space-sm, 12px);
    align-items: stretch;
    margin-bottom: var(--nf-space-sm, 12px);
}

.dc-hero {
    flex: 1;
    min-width: 0;
    margin-bottom: 0;
}

.dc-filter {
    width: 320px;
    flex-shrink: 0;
    margin-bottom: 0;
    display: flex;
    flex-direction: column;
    justify-content: center;
}

.dc-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

/* ── KPI 四列 ── */
.dc-kpi-row {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: var(--nf-space-sm, 12px);
    margin-bottom: var(--nf-space-sm, 12px);
}

.dc-kpi-card {
    display: flex;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
    padding: var(--nf-space-md, 16px);
    background: var(--nf-card-bg, #fff);
    border: 1px solid var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-md, 8px);
    box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
}

.dc-kpi-icon {
    width: 44px;
    height: 44px;
    border-radius: var(--nf-radius-md, 8px);
    background: var(--nf-brand-lite, #e8f0fe);
    color: var(--nf-brand, #4286fa);
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
    font-size: 20px;
}

.dc-kpi-icon--day {
    background: #e6f7f0;
    color: #18a058;
}

.dc-kpi-icon--month {
    background: #fff7e6;
    color: #e6a23c;
}

.dc-kpi-icon--year {
    background: #f3eeff;
    color: #7c5cfc;
}

.dc-kpi-body {
    min-width: 0;
    flex: 1;
}

.dc-kpi-label {
    font-size: 13px;
    color: var(--nf-text-secondary, #909399);
    margin-bottom: 4px;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
}

.dc-kpi-value {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);

    span {
        font-size: 24px;
        font-weight: 600;
        color: var(--nf-brand, #4286fa);
        margin-right: 2px;
    }
}

/* ── 双列明细 ── */
.dc-detail-card {
    background: var(--nf-card-bg, #fff);
    border: 1px solid var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-md, 8px);
    box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
    padding: 0 var(--nf-space-md, 16px) var(--nf-space-md, 16px);
}

.dc-tabs {
    :deep(.el-tabs__header) {
        margin-bottom: 0;
    }

    :deep(.el-tabs__item) {
        color: var(--nf-text-regular, #303133);
        font-size: 14px;
        height: 44px;
        line-height: 44px;

        &.is-active {
            color: var(--nf-brand, #4286fa);
            font-weight: 600;
        }
    }

    :deep(.el-tabs__active-bar) {
        background-color: var(--nf-brand, #4286fa);
    }

    :deep(.el-tabs__nav-wrap::after) {
        background-color: var(--nf-border, #e8eaed);
    }
}

.dc-section-head {
    font-size: 14px;
    font-weight: 600;
    color: var(--nf-text-primary, #1a2433);
    padding: var(--nf-space-sm, 12px) 0;
    border-bottom: 1px solid var(--nf-border, #e8eaed);
    margin-bottom: var(--nf-space-sm, 12px);
}

.dc-stat-grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: var(--nf-space-sm, 12px);
}

.dc-stat-tile {
    padding: var(--nf-space-md, 16px);
    background: var(--nf-sidebar-bg-alt, #f7f8fa);
    border: 1px solid var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
}

.dc-stat-label {
    font-size: 13px;
    color: var(--nf-text-secondary, #909399);
    margin-bottom: 8px;
}

.dc-stat-value {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);

    span {
        font-size: 20px;
        font-weight: 600;
        color: var(--nf-brand, #4286fa);
        margin-right: 2px;
    }
}

@media (max-width: 1200px) {
    .dc-kpi-row {
        grid-template-columns: repeat(2, 1fr);
    }

    .dc-top-row {
        flex-direction: column;
    }

    .dc-filter {
        width: 100%;
    }
}

@media (max-width: 768px) {
    .dc-kpi-row,
    .dc-stat-grid {
        grid-template-columns: 1fr;
    }
}
</style>
