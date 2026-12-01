<template>
    <div class="finance-page">
        <div class="nf-page-hero finance-hero">
            <span class="hero-badge">财务中心</span>
            <h2 class="hero-title">财务管理</h2>
            <p class="hero-desc">管理提现审核、提现与支付统计、支付记录查询，支持多条件筛选与审核操作</p>
        </div>

        <div v-if="dataContainer.activeName === 'first'" class="nf-filter-card finance-filter">
            <div class="filter-head">筛选条件</div>
            <div class="finance-filter-form">
                <div class="finance-filter-item">
                    <span class="finance-filter-label">用户昵称：</span>
                    <el-input
                        v-model="dataContainer.userNameT"
                        placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearch"
                        class="finance-filter-input"
                    />
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">支付宝名称：</span>
                    <el-input
                        v-model="dataContainer.zhifubaoT"
                        placeholder="请输入支付宝名称"
                        @keydown.enter.native="handleSearch"
                        class="finance-filter-input"
                    />
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">状态：</span>
                    <el-select
                        v-model="dataContainer.statusT"
                        class="finance-filter-input"
                        placeholder="请选择状态"
                        @change="handleSearch"
                    >
                        <el-option
                            v-for="(item, index) in dataContainer.statusData"
                            :key="index"
                            :label="item.label"
                            :value="item.value"
                        />
                    </el-select>
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">提现方式：</span>
                    <el-select
                        v-model="dataContainer.inviteVerifyT"
                        class="finance-filter-input"
                        placeholder="请选择提现方式"
                        @change="handleSearch"
                    >
                        <el-option
                            v-for="(item, index) in dataContainer.inviteVerifyData"
                            :key="index"
                            :label="item.label"
                            :value="item.value"
                        />
                    </el-select>
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">开始时间：</span>
                    <el-date-picker
                        v-model="dataContainer.startTime"
                        type="datetime"
                        placeholder="选择时间"
                        format="YYYY-MM-DD HH:mm:ss"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">结束时间：</span>
                    <el-date-picker
                        v-model="dataContainer.endTime"
                        type="datetime"
                        placeholder="选择时间"
                        format="YYYY-MM-DD HH:mm:ss"
                        value-format="YYYY-MM-DD HH:mm:ss"
                    />
                </div>
                <div class="finance-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
            </div>
        </div>

        <div
            v-if="dataContainer.activeName === 'second' || dataContainer.activeName === 'three'"
            class="nf-filter-card finance-filter"
        >
            <div class="filter-head">统计筛选</div>
            <div class="finance-filter-form finance-filter-form--stats">
                <el-select
                    v-model="dataContainer.flag"
                    class="finance-filter-input"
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
                    value-format="YYYY-MM-DD"
                    @change="animeOrder()"
                />
            </div>
        </div>

        <div v-if="dataContainer.activeName === 'four'" class="nf-filter-card finance-filter">
            <div class="filter-head">筛选条件</div>
            <div class="finance-filter-form">
                <div class="finance-filter-item">
                    <span class="finance-filter-label">用户昵称：</span>
                    <el-input
                        v-model="dataContainer.userNameT"
                        placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearchZf"
                        class="finance-filter-input"
                    />
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">订单编号：</span>
                    <el-input
                        v-model="dataContainer.nameT"
                        placeholder="请输入订单编号"
                        @keydown.enter.native="handleSearchZf"
                        class="finance-filter-input"
                    />
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">状态：</span>
                    <el-select
                        v-model="dataContainer.statusT"
                        class="finance-filter-input"
                        placeholder="请选择状态"
                        @change="handleSearchZf"
                    >
                        <el-option
                            v-for="(item, index) in dataContainer.statusDataZ"
                            :key="index"
                            :label="item.label"
                            :value="item.value"
                        />
                    </el-select>
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">支付方式：</span>
                    <el-select
                        v-model="dataContainer.inviteVerifyT"
                        class="finance-filter-input"
                        placeholder="请选择支付方式"
                        @change="handleSearchZf"
                    >
                        <el-option
                            v-for="(item, index) in dataContainer.inviteVerifyDataZ"
                            :key="index"
                            :label="item.label"
                            :value="item.value"
                        />
                    </el-select>
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">开始时间：</span>
                    <el-date-picker
                        v-model="dataContainer.startTime"
                        type="date"
                        placeholder="选择时间"
                        format="YYYY-MM-DD"
                        date-format="MMM DD, YYYY"
                        time-format="HH:mm"
                    />
                </div>
                <div class="finance-filter-item">
                    <span class="finance-filter-label">结束时间：</span>
                    <el-date-picker
                        v-model="dataContainer.endTime"
                        type="date"
                        placeholder="选择时间"
                        format="YYYY-MM-DD"
                        date-format="MMM DD, YYYY"
                        time-format="HH:mm"
                    />
                </div>
                <div class="finance-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearchZf()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearchZf()">重置</el-button>
                </div>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="finance-tabs" @tab-click="handleClick">
            <el-tab-pane label="提现管理" name="first">
                <div class="nf-table-card finance-table-card">
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <el-table-column prop="username" label="用户昵称" fixed="left">
                        <template #default="scope">
                            <span
                                v-if="scope.row.username"
                                class="finance-user-link"
                                @click="updates(scope.row.userId)"
                            >
                                {{ scope.row.username ? scope.row.username : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column prop="orderNo" label="订单编号"></el-table-column> -->
                    <el-table-column prop="accountName" label="支付宝名称" width="150">
                        <template #default="scope">
                            <span>{{ scope.row.accountName ? scope.row.accountName : '暂无' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="accountNumber" label="支付宝账号" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.type == 1">{{ scope.row.accountNumber }}</span>
                            <span v-else> - </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="accountNumber" label="收款二维码" width="150">
                        <template #default="scope">
                            
                            <div v-if="scope.row.type == 2 && scope.row.accountNumber" class="finance-qrcode-wrap">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:220px;">
                                    <template #reference>
                                         <img class="finance-qrcode-thumb" :src="scope.row.accountNumber" alt="">
                                    </template>
                                    <template #default>
                                        <img class="finance-qrcode-preview" :src="scope.row.accountNumber" alt="">
                                    </template>
                                </el-popover>
                            </div>
                            <div v-else>
                                暂无图片
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="amount" label="提现金额" width="100"></el-table-column>
                    <el-table-column prop="outAmount" label="实际到账金额" width="100"></el-table-column>
                    <el-table-column prop="serviceFee" label="平台服务费" width="100"></el-table-column>
                    <el-table-column prop="refund" label="审核说明" width="100"></el-table-column>

                    <el-table-column prop="type" label="提现方式" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.type == 1">支付宝</span>
                            <span v-else>微信</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="state" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.state == 0">待转账</span>
                            <span v-if="scope.row.state == 1">转账成功</span>
                            <span v-if="scope.row.state == -1">拒绝转账</span>
                            <!-- <el-switch v-model="scope.row.status" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @change="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" /> -->

                        </template>
                    </el-table-column>
                    <el-table-column prop="outTime" label="转账时间" width="180"></el-table-column>
                    <el-table-column prop="createTime" label="申请时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button
                                size="small"
                                type="primary"
                                @click="addChangeU(scope.row)"
                                v-if="scope.row.state == 0"
                            >审核</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div class="finance-pagination">
                    <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="提现统计" name="second">
                <div class="nf-table-card finance-stats-card">
                    <div class="finance-kpi-row">
                        <div class="finance-kpi-card">
                            <div class="finance-kpi-body">
                                <div class="finance-kpi-label">累计提现金额</div>
                                <div class="finance-kpi-value">
                                    <span>{{ dataContainer.withdrawData.totalAmount ? dataContainer.withdrawData.totalAmount : '0' }}</span>元
                                </div>
                            </div>
                        </div>
                        <div class="finance-kpi-card">
                            <div class="finance-kpi-body">
                                <div class="finance-kpi-label">提现次数</div>
                                <div class="finance-kpi-value">
                                    <span>{{ dataContainer.withdrawData.total ? dataContainer.withdrawData.total : '0' }}</span>笔
                                </div>
                            </div>
                        </div>
                        <div class="finance-kpi-card">
                            <div class="finance-kpi-body">
                                <div class="finance-kpi-label">待转账次数</div>
                                <div class="finance-kpi-value">
                                    <span>{{ dataContainer.withdrawData.waitTotal ? dataContainer.withdrawData.waitTotal : '0' }}</span>笔
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="支付统计" name="three">
                <div class="nf-table-card finance-stats-card">
                    <div class="finance-stat-grid">
                        <div class="finance-stat-tile">
                            <div class="finance-stat-label">支付总金额</div>
                            <div class="finance-stat-value">
                                <span>{{ dataContainer.zongMoney ? dataContainer.zongMoney : 0 }}</span>元
                            </div>
                        </div>
                        <div
                            v-for="(item, index) in dataContainer.withdrawDataZf"
                            :key="index"
                            class="finance-stat-tile"
                        >
                            <div class="finance-stat-label">{{ item.name }}</div>
                            <div class="finance-stat-value">
                                <span>{{ item.amount ? item.amount : '0' }}</span>元
                            </div>
                        </div>
                    </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="支付记录" name="four">
                <div class="nf-table-card finance-table-card">
                <el-table :data="dataContainer.tableDataZf.records" v-loading="dataContainer.loading"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <el-table-column prop="userName" label="用户昵称" fixed="left">
                        <template #default="scope">
                            <span
                                v-if="scope.row.userName"
                                class="finance-user-link"
                                @click="updates(scope.row.userId)"
                            >
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="orderNo" label="订单编号"></el-table-column>
                    <el-table-column prop="amount" label="支付金额" width="100"></el-table-column>

                    <el-table-column prop="platform" label="支付方式" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.platform == 1">微信</span>
                            <span v-if="scope.row.platform == 2">支付宝</span>
                            <span v-if="scope.row.platform == 3">paypal支付</span>
                            <span v-if="scope.row.platform == 4">stripe支付</span>
                            <span v-if="scope.row.platform == 5">余额</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="state" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.state == 0">待支付</span>
                            <span v-if="scope.row.state == 1">支付成功</span>
                            <span v-if="scope.row.state == 2">支付失败</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="payTime" label="支付时间" width="180"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <!-- <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="addChangeU(scope.row)" style="margin: 5px;">审核</el-button>
                        </template>
                    </el-table-column> -->
                </el-table>
                <div class="finance-pagination">
                    <el-pagination @size-change="handleSizeChangeZf" @current-change="handleCurrentChangeZf"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataZf.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
        </el-tabs>

        <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
            <div class="finance-form-row">
                <span class="finance-form-label">审核结果：</span>
                <el-radio-group v-model="dataContainer.state" class="ml-4">
                    <el-radio :label="1">通过</el-radio>
                    <el-radio :label="-1">拒绝</el-radio>
                </el-radio-group>
            </div>
            <div class="finance-form-row">
                <span class="finance-form-label">审核说明：</span>
                <el-input
                    class="finance-form-textarea"
                    v-model="dataContainer.description"
                    type="textarea"
                    rows="4"
                    placeholder="请输入审核说明"
                />
            </div>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="dataContainer.dialogFormVisibleU = false">取消</el-button>
                    <el-button type="primary" @click="StairNoticeToU">确认</el-button>
                </span>
            </template>
        </el-dialog>
    </div>
</template>
<script>
/**
 * 页面例子
 */
import { defineComponent, reactive, toRef } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import http from '@/http/request.js';
export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        const dataContainer = reactive({
            loading: false,
            activeName: 'first',
            tableData: {},
            tableDataZf: {},
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            id: 0,
            name: "",
            imageUrl: "",
            url: "",
            sort: 0,
            description: "",
            state: 0,
            routeUrl: '',
            active: 1,
            inactive: 2,
            userNameT: '',
            nameT: '',
            statusT: '',
            inviteVerifyT: '',
            zhifubaoT: '',
            startTime: '',
            endTime: '',
            statusData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '待审核',
                    value: 0
                },
                {
                    label: '转账成功',
                    value: 1
                },
                {
                    label: '拒绝转账',
                    value: 2
                }
            ],
            inviteVerifyData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '支付宝',
                    value: 1
                },
                {
                    label: '微信',
                    value: 2
                }
            ],
            inviteVerifyDataZ: [  //1 微信 2 支付宝 3 paypal 4 stripe 5 余额
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '微信',
                    value: 1
                },
                {
                    label: '支付宝',
                    value: 2
                },
                {
                    label: 'paypal支付',
                    value: 3
                },
                {
                    label: 'stripe支付',
                    value: 4
                },
                {
                    label: '余额',
                    value: 5
                }
            ],
            statusDataZ: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '待支付',
                    value: 0
                },
                {
                    label: '支付成功',
                    value: 1
                },
                {
                    label: '支付失败',
                    value: 2
                }
            ],
            chongzhiData: {},
            withdrawData: {},
            withdrawDataZf:[],
            zongMoney:0,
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
            info: getNowTime()



        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            dataContainer.userNameT = ''
            dataContainer.inviteVerifyT = ''
            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.zhifubaoT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            if (event.srcElement.innerText == '提现管理') {

                dataSelect();
            }
            if (event.srcElement.innerText == '提现统计') {
                dataContainer.flag ='day'
                dataContainer.info = getNowTime()
                dataSelectTj();
            }
            if (event.srcElement.innerText == '支付统计') {
                dataContainer.flag ='day'
                dataContainer.info = getNowTime()
                dataSelectZftj();
            }
            if (event.srcElement.innerText == '支付记录') {

                dataSelectZf();
            }

        }
        /**
         * 搜索
         */
        function handleSearch() {
            dataContainer.page = 1
            dataSelect();
        }
        function clearSearch() {
            dataContainer.page = 1
            dataContainer.userNameT = ''
            dataContainer.inviteVerifyT = ''
            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.zhifubaoT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/withdrawal/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                userName: dataContainer.userNameT,
                type: dataContainer.inviteVerifyT,
                state: dataContainer.statusT,
                orderNo: dataContainer.nameT,
                source: 1,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,
                zhifubao: dataContainer.zhifubaoT,
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData = {}
                let returnData = res.data
                dataContainer.tableData = returnData
            })
        }
        dataSelect()
         /** 获取 提现统计 数据 */
        function dataSelectTj() {
            dataContainer.loading = true
            http.post('admin/withdrawal/statistics', {

                findDate: dataContainer.info,
                findType: dataContainer.flag,
               
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.withdrawData = {}
                let returnData = res.data
                dataContainer.withdrawData = returnData
            })
        }
         /** 获取 支付统计 数据 */
        function dataSelectZftj() {
            dataContainer.loading = true
            http.post('admin/payDetails/payStatistics', {

                findDate: dataContainer.info,
                findType: dataContainer.flag,
               
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.withdrawDataZf = []
                dataContainer.zongMoney = 0
                for(const i in dataContainer.withdrawDataZf){
                    if(Number(dataContainer.withdrawDataZf[i].amount)>0){
                        dataContainer.zongMoney = dataContainer.zongMoney+Number(dataContainer.withdrawDataZf[i].amount)
                    }
                }
                let returnData = res.data
                dataContainer.withdrawDataZf = returnData
                
            })
        }
        /** 获取支付列表数据 */
        function dataSelectZf() {
            dataContainer.loading = true
            http.post('admin/payDetails/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                // userName: dataContainer.userNameT,
                state: dataContainer.statusT,
                // orderNo: dataContainer.nameT,
                // startTime: dataContainer.startTime,
                // endTime: dataContainer.endTime,
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableDataZf = {}
                let returnData = res.data
                dataContainer.tableDataZf = returnData
            })
        }
        /**
        * 搜索
        */
        function handleSearchZf() {
            dataContainer.page = 1
            dataSelectZf();
        }
        function clearSearchZf() {
            dataContainer.page = 1
            dataContainer.userNameT = ''
            dataContainer.inviteVerifyT = ''
            dataContainer.statusT = ''
            dataContainer.nameT = ''
            dataContainer.zhifubaoT = ''
            dataContainer.startTime = ''
            dataContainer.endTime = ''
            dataSelectZf();
        }
        /**  分页事件*/
        function handleSizeChange(val) {
            dataContainer.limit = val
            dataSelect()
        }
        function handleCurrentChange(val) {
            dataContainer.page = val
            dataSelect()
        }
        function handleSizeChangeZf(val) {
            dataContainer.limit = val
            dataSelectZf()
        }
        function handleCurrentChangeZf(val) {
            dataContainer.page = val
            dataSelectZf()
        }
        function changeBtn(row) {
            http.post('admin/group/updateStatus', {

                id: row.id,
                status: row.status,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '修改成功',
                        type: 'success',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                }
            })
        }
        /**
         * 添加、修改弹框
         */
        function addChangeU(row) {
            dataContainer.titles = '审核'
            dataContainer.id = row.id
            dataContainer.description = ''
            dataContainer.state = ''

            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data
        }
        function StairNoticeToU() {
            
            if(dataContainer.state==''){
                ElMessage({
                        message: '请选择审核结果',
                        type: 'warning',
                    })
                    return
            }
            if(dataContainer.state==-1){
                if(dataContainer.description==''){
                ElMessage({
                        message: '拒绝原因不能为空',
                        type: 'warning',
                    })
                    return
            }

            }
            
            http.post('admin/withdrawal/confirm', {
                id: dataContainer.id,
                state: dataContainer.state,
                refund: dataContainer.description,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleU = false
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                }
            })
        }
        /** 删除 */
        function handleDelete(data) {
            http.post('admin/base/banner/delete', {
                id: data.id
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('删除成功');
                    dataSelect();
                } else {
                    messageError(res.msg);
                }
            })
        }
        function updates(userId, querys) {
            router.push({
                name: 'userDetail',
                query:{
                    userId:userId,
                },
                params: {
                    sign: userId || new Date().getTime(),
                    querys,
                },
            });
        }
        // 选择日期类型
        function orderfenxi() {
            dataSelectTj()
            dataSelectZftj()
        }
        // 选择日期
        function animeOrder() {
            dataSelectTj()
            dataSelectZftj()
        }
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
        return {
            dataContainer,
            addChangeU,
            handleClick,
            handleSearch,
            clearSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            handleSizeChangeZf,
            handleCurrentChangeZf,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            updates,
            dataSelectZf,
            handleSearchZf,
            clearSearchZf,
            orderfenxi,
            animeOrder,
            getNowTime,
            dataSelectTj,
            dataSelectZftj,

        };
    },
});
</script>



<style lang="scss" scoped>
.finance-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.finance-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.finance-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.finance-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);

    &--stats {
        gap: var(--nf-space-md, 16px);
    }
}

.finance-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.finance-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.finance-filter-input {
    width: 150px;
}

.finance-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.finance-tabs {
    :deep(.el-tabs__header) {
        margin-bottom: 0;
        background: var(--nf-card-bg, #fff);
        border: 1px solid var(--nf-border, #e8eaed);
        border-bottom: none;
        border-radius: var(--nf-radius-md, 8px) var(--nf-radius-md, 8px) 0 0;
        padding: 0 var(--nf-space-md, 16px);
        box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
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

.finance-table-card,
.finance-stats-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.finance-user-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.finance-qrcode-wrap {
    display: flex;
    flex-wrap: wrap;
}

.finance-qrcode-thumb {
    width: 50px;
    height: 50px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.finance-qrcode-preview {
    width: 200px;
    height: auto;
    display: block;
}

.finance-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.finance-kpi-row {
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: var(--nf-space-sm, 12px);
}

.finance-kpi-card {
    padding: var(--nf-space-md, 16px);
    background: var(--nf-sidebar-bg-alt, #f7f8fa);
    border: 1px solid var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
}

.finance-kpi-label {
    font-size: 13px;
    color: var(--nf-text-secondary, #909399);
    margin-bottom: 8px;
}

.finance-kpi-value {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);

    span {
        font-size: 24px;
        font-weight: 600;
        color: var(--nf-brand, #4286fa);
        margin-right: 2px;
    }
}

.finance-stat-grid {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: var(--nf-space-sm, 12px);
}

.finance-stat-tile {
    padding: var(--nf-space-md, 16px);
    background: var(--nf-sidebar-bg-alt, #f7f8fa);
    border: 1px solid var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
}

.finance-stat-label {
    font-size: 13px;
    color: var(--nf-text-secondary, #909399);
    margin-bottom: 8px;
}

.finance-stat-value {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);

    span {
        font-size: 20px;
        font-weight: 600;
        color: var(--nf-brand, #4286fa);
        margin-right: 2px;
    }
}

.finance-form-row {
    display: flex;
    align-items: flex-start;
    margin-bottom: var(--nf-space-sm, 12px);
}

.finance-form-label {
    width: 200px;
    flex-shrink: 0;
    text-align: right;
    padding-right: var(--nf-space-sm, 12px);
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    line-height: 32px;
}

.finance-form-textarea {
    width: 50%;
}

.dialog-footer {
    display: flex;
    justify-content: center;
    gap: var(--nf-space-sm, 12px);
}

@media (max-width: 992px) {
    .finance-kpi-row {
        grid-template-columns: 1fr;
    }

    .finance-stat-grid {
        grid-template-columns: 1fr;
    }
}
</style>
