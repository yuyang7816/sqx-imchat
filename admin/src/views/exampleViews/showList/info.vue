<template>
    <div class="user-detail-page">
        <div class="nf-page-hero user-detail-hero">
            <a href="#" class="user-detail-back" @click.prevent="prev">← 返回</a>
            <span class="hero-badge">用户管理</span>
            <h2 class="hero-title">用户详情</h2>
            <p class="hero-desc">查看用户基本信息、钱包明细、提现记录、动态与通讯录等完整档案</p>
        </div>
        <el-tabs v-model="dataContainer.activeName" class="user-detail-tabs" @tab-click="handleClick">
            <el-tab-pane label="用户详情" name="first">
                <div class="nf-table-card user-detail-info-card">
                <div class="detailtabel">
                    <div class="table_main">
                        <table>
                            <tbody>
                                <tr>
                                    <th>邀请人邀请码</th>
                                    <td>
                                        {{ dataContainer.tableData.inviterCode }}
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>当前收益</th>
                                    <td style="color: rgb(245, 108, 108)">
                                        {{ dataContainer.tablemoney.money ? `${dataContainer.tablemoney.money}元` :
                                        '0元'}}
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="rechargenone()">修改金额</el-button>
                                    </td>
                                    <th>总收入</th>
                                    <td class="border-rt">
                                        {{ dataContainer.tableData.balance ? dataContainer.tableData.balance : '0元' }}
                                    </td>
                                </tr>
                                <!-- <tr>
                                    <th>openId</th>
                                    <td>
                                        {{ dataContainer.tableData.openId ? dataContainer.tableData.openId : '未绑定' }}
                                    </td>
                                    <th>直属佣金比例</th>
                                    <td>{{ dataContainer.tableData.zhiRate ? `${dataContainer.tableData.zhiRate}` : '0'
                                        }}
                                        <el-button size="small" style="color: var(--nf-brand);background: #fff;border: none;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>非直属佣金比例</th>
                                    <td class="border-rt"> 
                                        <span v-if="dataContainer.tableData.feiRate">
                                            {{ dataContainer.tableData.feiRate ? dataContainer.tableData.feiRate : '0' }}
                                        </span>
                                        <el-button  size ="small" style="color: var(--nf-brand);background: #fff;border: none;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                </tr> -->
                                <tr>
                                    <th>创建时间</th>
                                    <td> {{ dataContainer.tableData.createTime }}</td>
                                    <th>收款二维码</th>
                                    <td>
                                        <div style="display:flex;flex-wrap: wrap;">
                                            <div style="margin: 2px;" v-if="dataContainer.tableData.wxImg">
                                                <el-popover placement="top-start" title="" trigger="hover">
                                                    <img style="width: 50px; height: 50px"
                                                        :src="dataContainer.tableData.wxImg" slot="reference">
                                                    <img style="width: 300px; height: 300px"
                                                        :src="dataContainer.tableData.wxImg" alt="">
                                                </el-popover>
                                            </div>
                                        </div>
                                    </td>
                                    <th>图像</th>
                                    <td class="border-rt">
                                        <img v-if="dataContainer.tableData.avatar" :src="dataContainer.tableData.avatar"
                                            width="80" height="80" />
                                        <img v-else src="../../../assets/logo.png" alt="" width="80" height="80">

                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                </tr>
                                <tr>
                                    <th>微信名称</th>
                                    <td>
                                        {{ dataContainer.tableData.userName }}
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>手机号</th>
                                    <td>
                                        <span v-if="dataContainer.tableData.phone">
                                            {{ dataContainer.tableData.phone ? dataContainer.tableData.phone : '未绑定' }}
                                        </span>

                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>支付宝姓名</th>
                                    <td class="border-rt">
                                        {{ dataContainer.tableData ? dataContainer.tableData.zhiFuBaoName : '未绑定' }}
                                    </td>
                                </tr>
                                <tr>
                                    <th>邀请码</th>
                                    <td>
                                        {{ dataContainer.tableData.invitationCode }}
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>支付宝账号</th>
                                    <td>
                                        <span v-if="dataContainer.tableData.zhiFuBao">
                                            {{ dataContainer.tableData.zhiFuBao ? dataContainer.tableData.zhiFuBao :
                                            '未绑定' }}
                                        </span>
                                    </td>
                                    <th>用户状态</th>
                                    <td class=" border-rt">
                                        <span v-if="dataContainer.tableData.status == 1">正常</span>
                                        <span v-if="dataContainer.tableData.status == 2"
                                            style="color: #f56c6c;">禁用</span>
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="stateChange(dataContainer.tableData)">更改状态</el-button>
                                    </td>
                                </tr>
                                <tr>
                                    <th>是否实名</th>
                                    <td>
                                        <span v-if="dataContainer.tableData.isAuthentication == 1">待审核</span>
                                        <span v-else-if="dataContainer.tableData.isAuthentication == 2">已实名</span>
                                        <span v-else-if="dataContainer.tableData.isAuthentication == 3">审核未通过</span>
                                        <span v-else>未实名</span>
                                    </td>
                                    <th>性别</th>
                                    <td>
                                        <span v-if="dataContainer.tableData.sex == 0">未设置</span>
                                        <span v-if="dataContainer.tableData.sex == 1">男</span>
                                        <span v-if="dataContainer.tableData.sex == 2">女</span>
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>年龄</th>
                                    <td class="border-rt">
                                        <span v-if="dataContainer.tableData.age">{{ dataContainer.tableData.age
                                            }}</span>
                                        <span v-else>未设置</span>
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                </tr>
                                <tr>
                                    <th>个性签名</th>
                                    <td>
                                        <span>{{ dataContainer.tableData.signature ? dataContainer.tableData.signature :
                                            '暂无' }}</span>
                                        <el-button size="small" style="margin-left: 10px;"
                                            @click="ageChangeU()">修改</el-button>
                                    </td>
                                    <th>是否是会员</th>
                                    <td>
                                        <span v-if="dataContainer.tableData.isVip == 1">是</span>
                                        <span v-else>否</span>
                                    </td>
                                    <th>会员到期时间</th>
                                    <td class="border-rt">
                                        {{ dataContainer.tableData.vipEndTime }}
                                    </td>
                                </tr>
                                <tr>
                                    <th class="border-bt"></th>
                                    <td class="border-bt"></td>
                                    <th class="border-bt"></th>
                                    <td class="border-bt"></td>
                                    <th class="border-bt"></th>
                                    <td class="border-bt border-rt"></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="钱包明细" name="second">
                <div class="nf-table-card user-detail-table-card">
                <el-table :data="dataContainer.walletData.records" v-loading="dataContainer.tableDataLoading"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="title" label="标题"></el-table-column>
                    <el-table-column prop="content" label="内容"></el-table-column>
                    <el-table-column prop="money" label="金额" width="100">
                        <template #default="scope">
                            <span style="color: #f56c6c;" v-if="scope.row.type == 2">- {{ scope.row.money }}</span>
                            <span style="color: #006600;" v-if="scope.row.type == 1">+ {{ scope.row.money }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeQbmx" @current-change="handleCurrentChangeQbmx"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.walletData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="提现记录" name="third">
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.withdrawData.records">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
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

                            <div v-if="scope.row.type == 2 && scope.row.accountNumber"
                                style="display:flex;flex-wrap: wrap;">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:220px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px" :src="scope.row.accountNumber" alt=""
                                            slot="reference">
                                    </template>

                                    <template #default style="width: 220px;">
                                        <img style="width: 200px; height: auto" :src="scope.row.accountNumber" alt="">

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
                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeTx" @current-change="handleCurrentChangeTx"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total,sizes, prev, pager, next,jumper"
                        :total="dataContainer.withdrawData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="支付明细" name="fourth">
                <div class="nf-filter-card user-detail-filter">
                    <div class="filter-head">筛选条件</div>
                    <div class="user-detail-filter-form">
                        <div class="user-detail-filter-item">
                            <span class="user-detail-filter-label">开始时间：</span>
                            <el-date-picker class="user-detail-filter-input" v-model="dataContainer.startTime"
                                align="right" type="date" format="YYYY-MM-DD" date-format="MMM DD, YYYY" placeholder="选择开始时间">
                            </el-date-picker>
                        </div>
                        <div class="user-detail-filter-item">
                            <span class="user-detail-filter-label">截止时间：</span>
                            <el-date-picker class="user-detail-filter-input" v-model="dataContainer.endTime"
                                align="right" type="date" format="YYYY-MM-DD" date-format="MMM DD, YYYY" placeholder="选择截止时间">
                            </el-date-picker>
                        </div>
                        <div class="user-detail-filter-actions">
                            <el-button size="small" type="primary" plain @click="timeDate2">查询</el-button>
                        </div>
                    </div>
                </div>
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.rechargeData.records"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>

                    <!-- <el-table-column prop="orderNo" label="订单编号"></el-table-column> -->
                    <el-table-column prop="amount" label="支付金额"></el-table-column>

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
                    <el-table-column prop="payTime" label="支付时间"></el-table-column>
                    <el-table-column prop="createTime" label="创建时间"></el-table-column>
                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeCzmx" @current-change="handleCurrentChangeCzmx"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total,sizes, prev, pager, next,jumper"
                        :total="dataContainer.rechargeData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="我的动态" name="five">
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.dongtaiData.records"
                    style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>

                    <el-table-column prop="imgUrlList" label="图片">
                        <template #default="scope">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                v-for="(item, index) in scope.row.imgUrlList" :key="index">
                                <template #reference>
                                    <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                                </template>
                                <template #default style="width: 420px;">
                                    <img style="width: 400px; height: auto;" :src="item" alt="">
                                </template>
                            </el-popover>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column prop="videoUrlList" label="视频" width="210">
                        <template #default="scope">
                            <div  v-for="(item, index) in scope.row.videoUrlList" :key="index">
                                <video style="width: 180px;height: 100px;" :src="item" type="audio/wav" controls="controls"></video>
                            </div>
                        </template>
                    </el-table-column> -->
                    <!-- <el-table-column prop="location" label="位置" width="100"></el-table-column> -->
                    <el-table-column prop="content" label="文字描述"></el-table-column>
                    <el-table-column prop="privacy" label="权限设置" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.privacy == 0">仅自己可见</span>
                            <span v-if="scope.row.privacy == 1">仅好友</span>
                            <span v-if="scope.row.privacy == 2">公开</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="dianzanChange(scope.row)"
                                style="margin: 5px;">点赞列表</el-button>
                            <el-button size="small" type="primary" @click="pinglunChange(scope.row)"
                                style="margin: 5px;">评论列表</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt"
                        :page-sizes="[10, 20, 30, 40]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total,sizes, prev, pager, next,jumper"
                        :total="dataContainer.dongtaiData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="我的通讯录" name="six">
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.friendData.records">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="用户昵称">
                        <template #default="scope">
                            <span class="user-detail-link" @click="updates(scope.row.userId)">
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户图头">
                        <template #default="scope">
                            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="手机号"></el-table-column>

                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeHy" @current-change="handleCurrentChangeHy"
                        :page-sizes="[10, 20, 30, 40]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.friendData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="我的群组" name="seven">
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.qunzuData">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <!-- <el-table-column prop="ownerUserInfo" label="群主昵称" fixed="left">
                        <template #default="scope">
                            <span v-if="scope.row.ownerUserInfo" style="color: #13ce66;cursor: pointer;"
                                @click="updates(scope.row.ownerUserId)">
                                {{ scope.row.ownerUserInfo.userName}}
                            </span>
                            <span v-else>-</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="ownerUserInfo" label="群主头像">
                        <template #default="scope">
                            <img v-if="scope.row.ownerUserInfo"
                                :src="scope.row.ownerUserInfo.avatar" style="width: 60px;height: 60px;" />
                            <span v-else> - </span>
                        </template>
                    </el-table-column> -->
                    <el-table-column prop="name" label="群名称" fixed="left"></el-table-column>
                    <el-table-column prop="notice" label="群公告" width="100"></el-table-column>
                    <el-table-column prop="qrCode" label="群二维码">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="erweimaChange(scope.row)"
                                style="margin: 5px;">查看</el-button>
                            <!-- <el-popover placement="top-start" title="" trigger="hover" popper-style="width:220px;">
                                    <template #reference>
                                         <img style="width: 50px; height: 50px" v-if="scope.row.qrCode" :src="scope.row.qrCode" alt=""
                                        slot="reference">
                                    </template>
            <template #default style="width: 220px;">
                                        <img style="width: 200px; height: auto" v-if="scope.row.qrCode" :src="scope.row.qrCode" alt="">
                                    </template>
            </el-popover> -->
                        </template>
                    </el-table-column>
                    <el-table-column prop="noticeImg" label="组公告图片">
                        <template #default="scope">
                            <div v-if="scope.row.noticeImg">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.noticeImg.split(',')" :key="index">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="item" alt="">
                                    </template>
                                </el-popover>
                            </div>

                        </template>
                    </el-table-column>
                    <el-table-column prop="inviteVerify" label="是否开启认证" width="100">
                        <template #default="scope">
                            <span v-if="scope.row.inviteVerify == 1">是</span>
                            <span v-else>否</span>
                            <!-- <el-switch v-model="scope.row.inviteVerify" class="ml-2" :active-value="1" :inactive-value="0"
                                @change="changeBtn(scope.row)" style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" /> -->

                        </template>
                    </el-table-column>
                    <el-table-column prop="status" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 1">正常</span>
                            <span v-else>禁用</span>
                            <!-- <el-switch v-model="scope.row.status" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @change="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" /> -->

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="cyChange(scope.row)"
                                style="margin: 5px;">群组成员</el-button>
                            <!-- <el-button size="small" type="primary" @click="sqChange(scope.row)" style="margin: 5px;">入群申请</el-button> -->
                            <el-button size="small" type="primary" @click="ltChange(scope.row)"
                                style="margin: 5px;">聊天记录</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                </div>
            </el-tab-pane>
            <!-- <el-tab-pane label="我的消息" name="eight">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.tousuData.records">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="auditContent" label="消息标题">
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeWdxx" @current-change="handleCurrentChangeWdxx"
						:page-sizes="[10, 20, 30, 40]" :page-size="dataContainer.limit" :current-page="dataContainer.page"
						layout="total, sizes, prev, pager, next, jumper" :total="dataContainer.tousuData.total">
					</el-pagination>
				</div>
            </el-tab-pane> -->
            <el-tab-pane label="好友请求" name="nine">
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.tousuData.records">
                    <el-table-column prop="requestId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="用户昵称">
                        <template #default="scope">
                            <span v-if="scope.row.userName" class="user-detail-link"
                                @click="updates(scope.row.senderUserId)">
                                {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户图头">
                        <template #default="scope">
                            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="message" label="留言">
                    </el-table-column>
                    <el-table-column prop="createTime" label="申请时间">
                    </el-table-column>
                    <el-table-column prop="status" label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <span v-if="scope.row.status == 0">待审核</span>
                            <span v-if="scope.row.status == 1">通过</span>
                            <span v-if="scope.row.status == 2">拒绝</span>
                        </template>
                    </el-table-column>
                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeWdxx" @current-change="handleCurrentChangeWdxx"
                        :page-sizes="[10, 20, 30, 40]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tousuData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="聊天记录" name="ten">
                <div class="nf-table-card user-detail-table-card">
                <el-table v-loading="dataContainer.tableDataLoading" :data="dataContainer.liaotianData.records">
                    <el-table-column prop="id" label="编号" width="100">
                        <template #default="scope">
                            {{ scope.$index + 1 }}
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderUserName" label="用户昵称">
                        <template #default="scope">
                            <div v-if="scope.row.senderUserName" class="user-detail-link"
                                @click="updates(scope.row.senderUserId)">
                                {{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}
                            </div>
                            <div v-if="scope.row.receiverUserName" class="user-detail-link"
                                @click="updates(scope.row.receiverUserId)">
                                {{ scope.row.receiverUserName ? scope.row.receiverUserName : '未绑定' }}
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderAvatar" label="用户图头">
                        <template #default="scope">
                            <img v-if="scope.row.senderAvatar" :src="scope.row.senderAvatar"
                                style="width: 60px;height: 60px;margin: 3px;" />
                            <img v-if="scope.row.receiverAvatar" :src="scope.row.receiverAvatar"
                                style="width: 60px;height: 60px;margin: 3px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="messageCount" label="信息数量" width="180"></el-table-column>

                    <el-table-column prop="lastMessageTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column fixed='right' label="操作" width="150">
                        <template #default="scope">
                            <el-button type="primary" @click="complainDetails(scope.row)">聊天内容
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <div class="user-detail-pagination">
                    <el-pagination @size-change="handleSizeChangeLtjl" @current-change="handleCurrentChangeLtjl"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total,sizes, prev, pager, next,jumper"
                        :total="dataContainer.liaotianData.total">
                    </el-pagination>
                </div>
                </div>
            </el-tab-pane>
        </el-tabs>
        <!-- 弹框 -->
        <!-- 修改用户信息 弹框 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleU" title="用户信息" width="80%" center>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">微信名称：</span>
                <el-input style="width:50%;" v-model="dataContainer.userNameU" type="text"
                    placeholder="请输入微信名称"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">手机号：</span>
                <el-input style="width:50%;" v-model="dataContainer.phoneU" type="text" placeholder="请输入手机号"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">邀请人邀请码：</span>
                <el-input style="width:50%;" v-model="dataContainer.inviterCodeU" type="text"
                    placeholder="请输入邀请人邀请码"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">邀请码：</span>
                <el-input style="width:50%;" v-model="dataContainer.invitationCodeU" type="text"
                    placeholder="请输入邀请码"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">年龄：</span>
                <el-input style="width:50%;" v-model="dataContainer.ageU" type="number" :min="0" :controls="false"
                    placeholder="请输入年龄"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">性别：</span>
                <el-radio-group v-model="dataContainer.sexU" class="ml-4">
                    <el-radio :label="1" size="large">男</el-radio>
                    <el-radio :label="2" size="large">女</el-radio>
                </el-radio-group>
            </div>
            <!-- <div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">直属佣金比例：</span>
					<el-input style="width:50%;" v-model="dataContainer.zhiRateU" type="number" :min="0" :controls="false"
						placeholder="输入佣金比例"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">非直属佣金比例：</span>
					<el-input style="width:50%;" v-model="dataContainer.feiRateU" type="number" :min="0" :controls="false"
						placeholder="输入佣金比例"></el-input>
				</div> -->
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">个性签名</span>
                <el-input style="width:50%;" v-model="dataContainer.msgU" type="text" placeholder="请输入个性签名"></el-input>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
                <div style="display: inline-block;">
                    <el-upload class="avatar-uploader" v-model="dataContainer.avatarU"
                        action="https://tcxxadmin.xianmaxiong.com/sqx_fast/alioss/upload" :show-file-list="false"
                        :on-success="handleAvatarSuccess1">
                        <img v-if="dataContainer.avatarU" :src="dataContainer.avatarU" class="avatar"
                            style="width: 148px;height: 148px;" />
                        <el-icon v-else style="font-size: 28px;color: #D9D9D9">
                            <Plus />
                        </el-icon>

                        <!-- <i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i> -->
                    </el-upload>
                </div>
            </div>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="dataContainer.dialogFormVisibleU = false" style="margin: 10px;">取消</el-button>
                    <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                </span>
            </template>
        </el-dialog>
        <!-- 动态评论 弹框 -->
        <el-dialog v-model="dataContainer.dialogTableVisible2" title="动态评论" center width="80%">
            <el-table v-loading="dataContainer.tableDataLoading1" :data="dataContainer.pinglunDatas.records">
                <el-table-column prop="commentId" label="编号" width="80">
                </el-table-column>
                <el-table-column prop="nickName" label="用户昵称">
                    <template #default="scope">
                        <div style="color: var(--nf-brand);cursor: pointer;" @click="updates(scope.row.userId)">
                            {{ scope.row.nickName ? scope.row.nickName : '未绑定' }}
                        </div>
                    </template>
                </el-table-column>
                <el-table-column prop="imageUrl" label="用户头像">
                    <template #default="scope">
                        <div v-if="scope.row.imageUrl == null || scope.row.imageUrl == ''">
                            暂无图片
                        </div>
                        <div v-else>
                            <el-popover placement="top-start" title="" trigger="hover">
                                <img style="width: 50px; height: 50px" :src="scope.row.imageUrl" alt=""
                                    slot="reference">
                                <img style="width: 200px; height: 200px" :src="scope.row.imageUrl" alt="">
                            </el-popover>
                        </div>
                    </template>
                </el-table-column>
                <el-table-column prop="content" label="信息内容" width="280">
                    <template #default="scope">
                        <div>{{ scope.row.content }}</div>
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="创建时间" width="150">
                </el-table-column>
            </el-table>
            <div style="text-align: center;margin-top: 10px;">
                <el-pagination @size-change="handleSizeChangeDtpl" @current-change="handleCurrentChangeDtpl"
                    :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                    :current-page="dataContainer.page1" layout="total,sizes, prev, pager, next"
                    :total="dataContainer.pinglunDatas.total">
                </el-pagination>
            </div>
        </el-dialog>
        <!-- 聊天内容 -->
        <el-dialog title="聊天内容" v-model="dataContainer.dialogFormVisible4" center width="70%">
            <el-table v-loading="dataContainer.tableDataLoading1" :data="dataContainer.huihuaData.records">
                <el-table-column prop="id" label="编号" width="100"></el-table-column>
                <el-table-column prop="senderUserName" label="用户昵称">
                    <template #default="scope">
                        <span v-if="scope.row.senderUserName" class="user-detail-link"
                            @click="updates(scope.row.senderUserId)">
                            {{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="senderAvatar" label="用户图头">
                    <template #default="scope">
                        <img v-if="scope.row.senderAvatar" :src="scope.row.senderAvatar"
                            style="width: 60px;height: 60px;" />
                    </template>
                </el-table-column>
                <el-table-column prop="type" label="内容类型">
                    <template #default="scope">
                        <span v-if="scope.row.type == 1">普通消息</span>
                        <span v-if="scope.row.type == 2">表情</span>
                        <span v-if="scope.row.type == 3">图片</span>
                        <span v-if="scope.row.type == 4">视频</span>
                    </template>
                </el-table-column>
                <el-table-column prop="content" label="聊天内容">
                    <template #default="scope">
                        <span v-if="scope.row.type == 1">{{ scope.row.content }}</span>
                        <span v-if="scope.row.type == 2">
                            <img style="width: 20px; height: 20px;margin: 3px;"
                                :src="'https://im.xianmaxiong.com/emoji/' + scope.row.content" alt="">
                            <!-- <el-popover placement="top-start" title="" trigger="hover"  popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                                    </template>
            <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                    </template>
            </el-popover> -->
                        </span>
                        <span v-if="scope.row.type == 3">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <template #reference>
                                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                                </template>
                                <template #default style="width: 420px;">
                                    <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                </template>
                            </el-popover>
                        </span>
                        <span v-if="scope.row.type == 4">
                            <video style="width: 180px;height: 100px;" :src="scope.row.content" type="audio/wav"
                                controls="controls"></video>
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
            </el-table>
            <div style="text-align: center;margin-top: 10px;">
                <el-pagination @size-change="handleSizeChangeLtnr" @current-change="handleCurrentChangeLtnr"
                    :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit1"
                    :current-page="dataContainer.page1" layout="total,sizes, prev, pager, next"
                    :total="dataContainer.huihuaData.total">
                </el-pagination>
            </div>
        </el-dialog>
        <!-- 修改钱包  -->
        <el-dialog title="修改钱包" v-model="dataContainer.dialogFormVisible1" center>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
                <el-radio-group v-model="dataContainer.type">
                    <el-radio label="incr">添加</el-radio>
                    <el-radio label="decr">减少</el-radio>
                </el-radio-group>
            </div>
            <div style="margin-bottom: 10px;">
                <span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
                <el-input style="width:50%;" v-model="dataContainer.money" type="number" :min="0" :max="100"
                    :controls="false" placeholder="请输入金额"></el-input>
            </div>
            <template #footer>
                <el-button @click="dataContainer.dialogFormVisible1 = false">取 消</el-button>
                <el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
            </template>
        </el-dialog>
        <!-- 点赞列表 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleDz" title="点赞列表" width="80%" center>
            <el-table :data="dataContainer.tableDataDz" v-loading="dataContainer.loading" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                <el-table-column prop="userName" label="点赞用户">
                    <template #default="scope">
                        <span v-if="scope.row.userName" class="user-detail-link"
                            @click="updates(scope.row.userId)">
                            {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头">
                    <template #default="scope">
                        <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="点赞时间" width="180"></el-table-column>
            </el-table>
        </el-dialog>
        <!-- 评论列表 -->
        <el-dialog v-model="dataContainer.dialogFormVisiblePl" title="评论列表" width="80%" center>
            <el-table :data="dataContainer.tableDataPl" v-loading="dataContainer.loading" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                <el-table-column prop="userName" label="评论用户" width="160">
                    <template #default="scope">
                        <span v-if="scope.row.userName" class="user-detail-link"
                            @click="updates(scope.row.userId)">
                            {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头" width="100">
                    <template #default="scope">
                        <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                    </template>
                </el-table-column>
                <el-table-column prop="content" label="评论内容"></el-table-column>
                <el-table-column prop="createTime" label="评论时间" width="180"></el-table-column>
            </el-table>
        </el-dialog>
        <!--群成员 弹框 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleCy" title="群成员列表" width="80%" center>
            <div style="margin: 10px;">
                <div style="display: inline-block;margin: 5px;">
                    <span>用户昵称：</span>
                    <el-input v-model="dataContainer.userNameC" placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearchCy" style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>手机号：</span>
                    <el-input v-model="dataContainer.phoneC" placeholder="请输入手机号" @keydown.enter.native="handleSearchCy"
                        style="width: 150px;" />
                </div>
                <el-button size="small" type="primary" plain @click="handleSearchCy()">查询</el-button>
                <el-button size="small" type="primary" plain @click="clearSearchCy()">查询</el-button>
            </div>
            <el-table :data="dataContainer.tableDataCy" v-loading="dataContainer.loadingCy" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                <el-table-column prop="userName" label="用户昵称">
                    <template #default="scope">
                        <span v-if="scope.row.userName" class="user-detail-link"
                            @click="updates(scope.row.userId)">
                            {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头">
                    <template #default="scope">
                        <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                    </template>
                </el-table-column>
                <el-table-column prop="phone" label="手机号"></el-table-column>

                <el-table-column prop="createTime" label="入群时间" width="180"></el-table-column>
            </el-table>
        </el-dialog>
        <!--申请信息 弹框 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleSq" title="申请信息" width="80%" center>
            <div style="margin: 10px;">
                <div style="display: inline-block;margin: 5px;">
                    <span>用户昵称：</span>
                    <el-input v-model="dataContainer.userNameC" placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearchSq" style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>手机号：</span>
                    <el-input v-model="dataContainer.phoneC" placeholder="请输入手机号" @keydown.enter.native="handleSearchSq"
                        style="width: 150px;" />
                </div>
                <el-button size="small" type="primary" plain @click="handleSearchSq()">查询</el-button>
                <el-button size="small" type="primary" plain @click="clearSearchSq()">查询</el-button>
            </div>
            <el-table :data="dataContainer.tableDataSp" v-loading="dataContainer.loadingCy" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                <el-table-column prop="userName" label="用户昵称">
                    <template #default="scope">
                        <span v-if="scope.row.userName" class="user-detail-link"
                            @click="updates(scope.row.userId)">
                            {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头">
                    <template #default="scope">
                        <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="申请时间" width="180"></el-table-column>
            </el-table>
        </el-dialog>
        <!--聊天记录 弹框 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleLt" title="聊天记录" width="80%" center>
            <div style="margin: 10px;">
                <div style="display: inline-block;margin: 5px;">
                    <span>用户昵称：</span>
                    <el-input v-model="dataContainer.userNameC" placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearchLt" style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>手机号：</span>
                    <el-input v-model="dataContainer.phoneC" placeholder="请输入手机号" @keydown.enter.native="handleSearchLt"
                        style="width: 150px;" />
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>内容类型：</span>
                    <el-select v-model="dataContainer.typeC" class="m-2" placeholder="请选择内容类型" style="width: 150px;"
                        @change="handleSearchLt">
                        <el-option v-for="(item, index) in dataContainer.typeData" :key="index" :label="item.label"
                            :value="item.value" />
                    </el-select>
                </div>
                <div style="display: inline-block;margin: 5px;">
                    <span>聊天内容：</span>
                    <el-input v-model="dataContainer.contentC" placeholder="请输入聊天内容"
                        @keydown.enter.native="handleSearchLt" style="width: 150px;" />
                </div>

                <el-button size="small" type="primary" plain @click="handleSearchLt()">查询</el-button>
                <el-button size="small" type="primary" plain @click="clearSearchLt()">查询</el-button>
            </div>
            <el-table :data="dataContainer.tableDataLt" v-loading="dataContainer.loadingCy" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                <el-table-column prop="userName" label="用户昵称">
                    <template #default="scope">
                        <span v-if="scope.row.userName" class="user-detail-link"
                            @click="updates(scope.row.userId)">
                            {{ scope.row.userName ? scope.row.userName : '未绑定' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头">
                    <template #default="scope">
                        <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                    </template>
                </el-table-column>
                <el-table-column prop="type" label="内容类型">
                    <template #default="scope">
                        <span v-if="scope.row.type == 1">普通消息</span>
                        <span v-if="scope.row.type == 2">表情</span>
                        <span v-if="scope.row.type == 3">图片</span>
                        <span v-if="scope.row.type == 4">视频</span>
                    </template>
                </el-table-column>
                <el-table-column prop="content" label="聊天内容">
                    <template #default="scope">
                        <span v-if="scope.row.type == 1">{{ scope.row.content }}</span>
                        <span v-if="scope.row.type == 2">
                            <img style="width: 20px; height: 20px;margin: 3px;"
                                :src="'https://im.xianmaxiong.com/emoji/' + scope.row.content" alt="">
                            <!-- <el-popover placement="top-start" title="" trigger="hover"  popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                                    </template>
            <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                    </template>
            </el-popover> -->
                        </span>
                        <span v-if="scope.row.type == 3">
                            <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                <template #reference>
                                    <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                                </template>
                                <template #default style="width: 420px;">
                                    <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                </template>
                            </el-popover>
                        </span>
                        <span v-if="scope.row.type == 4">
                            <video style="width: 180px;height: 100px;" :src="scope.row.content" type="audio/wav"
                                controls="controls"></video>
                        </span>
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
            </el-table>
        </el-dialog>
        <!-- 审核 弹框 -->
        <el-dialog v-model="dataContainer.loadingerweima" title="群二维码" width="600px" center>
            <div style="text-align: center;">
                <img :src="dataContainer.qrCodeData" alt="QR Code" style="width: 400px;height: auto;">
            </div>

        </el-dialog>
    </div>
</template>

<script>
/**
 * 页面例子
 */
import {
    defineComponent,
    onBeforeUnmount,
    ref,
    reactive,
    getCurrentInstance,
    onActivated,
    onMounted,
} from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { Delete } from '@element-plus/icons-vue';
import http from '@/http/request.js';
import userApi from '@/http/user.js';

export default defineComponent({
    components: {
        SvgIcon,
        Delete,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            page: 1,
            limit: 10,
            page1: 1,
            limit1: 10,
            formLabelWidth: '200px',
            loading: false,
            userNameU: '',
            phoneU: '',
            inviterCodeU: '',
            invitationCodeU: '',
            avatarU: '',
            ageU: '',
            sexU: '',
            zhiRateU: '',
            feiRateU: '',
            msgU: '',

            form: {},
            nowTime: new Date(),
            nowTime_1: new Date().getTime(),
            activeName: 'first',
            tableData: {},
            tablemoney: {},
            dialogFormVisibleU: false,
            tableDataLoading: false,
            withdrawData: {},
            walletData: {},
            rechargeData: {},
            dongtaiData: {},
            pinglunDatas: {},
            tousuData: {},
            liaotianData: {},
            qunzuData: [],
            friendData: {},
            startTime: '',
            endTime: '',
            talkId: '',
            dialogFormVisible4: false,
            tableDataLoading1: false,
            dialogFormVisible1: false,
            dialogTableVisible2: false,
            chatConversationId: '',
            receiverUserId: '',
            senderUserId: '',
            huihuaData: {},
            type: '',
            money: '',
            dialogFormVisibleDz: false,
            dialogFormVisiblePl: false,
            tableDataDz: [],
            tableDataPl: [],
            dialogFormVisibleCy: false,
            dialogFormVisibleSq: false,
            dialogFormVisibleLt: false,
            loadingCy: false,
            pageC: 1,
            limitC: 10,
            userNameC: '',
            phoneC: '',
            typeC: '',
            contentC: '',
            tableDataSq: [],
            tableDataCy: [],
            loadingLt: [],
            typeData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '普通消息',
                    value: 1
                },
                {
                    label: '表情',
                    value: 2
                },
                {
                    label: '图片',
                    value: 3
                },
                {
                    label: '视频',
                    value: 4
                }
            ],
            id: '',
            stas: 1,
            loadingerweima: false,
            qrCodeData: '',



        });
        /**
         * 数据初始化
         */

        function initData() {
            let params = route.params;
            if (!params.sign) return;
            dataContainer.form = {
                id: params.sign,
            };
        }
        initData();

        function prev() {
            router.back()
        }
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '用户详情') {
                dataSelect();
            }
            if (event.srcElement.innerText == '钱包明细') {
                walletSelect();
            }
            if (event.srcElement.innerText == '提现记录') {
                withdrawSelect();
            }
            if (event.srcElement.innerText == '支付明细') {
                rechargeSelect();
            }
            if (event.srcElement.innerText == '我的动态') {
                dongtaiSelect();
            }
            if (event.srcElement.innerText == '我的通讯录') {
                haoyouSelect();
            }
            if (event.srcElement.innerText == '我的群组') {
                qunzuSelect();
            }
            if (event.srcElement.innerText == '我的消息') {
                tousuSelect();
            }
            if (event.srcElement.innerText == '好友请求') {
                qingqiuSelect();
            }
            if (event.srcElement.innerText == '聊天记录') {
                liaotianSelect();
            }

        }

        /** 获取用户详情数据 */
        function dataSelect() {
            let userId = route.query.userId
            http.get('admin/base/user/info', {
                params: {
                    userId: userId
                }
            }, {
            }).then((res) => {
                console.log('============', res)
                dataContainer.loading = false;
                if (res.code == 0) {
                    let returnData = res.data
                    dataContainer.tablemoney = returnData
                    dataContainer.tableData = returnData
                }
            })
        }
        console.log('========1111====', route.query.userId)
        dataSelect();
        /** 修改信息弹框 */
        function ageChangeU() {
            dataContainer.userNameU = dataContainer.tableData.userName
            dataContainer.phoneU = dataContainer.tableData.phone
            dataContainer.inviterCodeU = dataContainer.tableData.inviterCode
            dataContainer.invitationCodeU = dataContainer.tableData.invitationCode
            dataContainer.avatarU = dataContainer.tableData.avatar
            dataContainer.ageU = dataContainer.tableData.age
            dataContainer.sexU = dataContainer.tableData.sex
            dataContainer.zhiRateU = dataContainer.tableData.zhiRate
            dataContainer.feiRateU = dataContainer.tableData.feiRate
            dataContainer.msgU = dataContainer.tableData.signature
            dataContainer.dialogFormVisibleU = true
            console.log(dataContainer.avatarU)
        }
        /** 修改性别 */
        function StairNoticeToU() {
            let userId = route.query.userId
            http.post('admin/base/user/update', {

                userId: userId,
                inviterCode: dataContainer.inviterCodeU,
                avatar: dataContainer.avatarU,
                userName: dataContainer.userNameU,
                phone: dataContainer.phoneU,
                invitationCode: dataContainer.invitationCodeU,
                age: dataContainer.ageU,
                sex: dataContainer.sexU,
                zhiRate: dataContainer.zhiRateU,
                feiRate: dataContainer.feiRateU,
                msg: dataContainer.msgU,
            }, {}).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                if (res.code == 0) {
                    ElMessage({
                        message: '修改成功',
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
        /** 修改年龄 弹框 */
        function ageChange(userId, age) {

        }
        /** 更改状态 */
        function stateChange(val) {

            if (val.status == 1) {
                dataContainer.stas = 2

            } else {
                dataContainer.stas = 1

            }


            ElMessageBox.confirm(`确定要更改用户状态吗?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {

                http.post('admin/base/user/update', {
                    userId: val.userId,
                    status: dataContainer.stas
                }, {}).then((res) => {
                    console.log(res)
                    dataContainer.loading = false;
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
            })
        }
        function ageChangeYj(age, index) {

        }
        /** 修改自动回复 */
        function msgChange(userId, msg) {

        }
        /** 获取用户提现记录 */
        function withdrawSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            var datas = {
                userId: userId,
                page: dataContainer.page,
                limit: dataContainer.limit,
            }
            http.post('admin/withdrawal/page', datas, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.withdrawData = returnData
            })
        }
        /** 获取钱包明细 */
        function walletSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.get('admin/wallet/userMoneyDetails', {
                params: {
                    userId: userId,
                    page: dataContainer.page,
                    limit: dataContainer.limit,

                }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.walletData = returnData
            })
        }
        /** 获取支付明细 */
        function rechargeSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.post('admin/payDetails/page', {
                userId: userId,
                page: dataContainer.page,
                limit: dataContainer.limit,
                startTime: dataContainer.startTime,
                endTime: dataContainer.endTime,

            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                if (res.code == 0) {
                    let returnData = res.data
                    dataContainer.rechargeData = returnData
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
        /**  我的动态*/
        function dongtaiSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            let pages = dataContainer.page - 1
            http.get('admin/posts/page', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    userName: '',
                    location: '',
                    privacy: '',
                    userId: userId,
                }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.dongtaiData = returnData
            })
        }
        /**  谈论列表*/
        function talkAbout(row) {
            dataContainer.page1 = 1
            dataContainer.talkId = row.talkId
            pinglunSelects(row.talkId)
            dataContainer.dialogTableVisible2 = true
        }
        /**  获取动态评论数据*/
        function pinglunSelects(talkId) {
            dataContainer.tableDataLoading1 = true
            http.get('gambit/selectCommentPage', {
                params: {
                    talkId: talkId,
                    page: dataContainer.page1 - 1,
                    size: dataContainer.limit1,
                }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading1 = false;
                let returnData = res.data
                dataContainer.pinglunDatas = returnData
            })
        }
        /**  删除动态*/
        function advertdeletes(row) {
            ElMessageBox.confirm(`确定删除此条信息?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.post('gambit/deleteTalkById', {
                    params: {
                        talkId: row.talkId
                    }
                }, {}).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        ElMessage({
                            message: '操作成功',
                            type: 'success',
                            onClose: () => {
                                dongtaiSelect()
                            }
                        })
                    } else {
                        ElMessage({
                            message: res.msg,
                            type: 'warning',
                            onClose: () => {
                            }
                        })
                    }
                })
            })
        }
        /**  删除评论*/
        function pldeletes(row) {
            ElMessageBox.confirm(`确定删除此条信息?`, '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                http.post('gambit/deleteCommentById', {
                    params: {
                        commentId: row.commentId
                    }
                }, {}).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        ElMessage({
                            message: '操作成功',
                            type: 'success',
                            onClose: () => {
                                pinglunSelects(dataContainer.talkId)
                            }
                        })
                    } else {
                        ElMessage({
                            message: res.msg,
                            type: 'warning',
                            onClose: () => {
                            }
                        })
                    }
                })
            })
        }
        /**  我的通讯录*/

        function haoyouSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.get('admin/friend/page', {
                params: {
                    userId: userId,
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.friendData = returnData
            })
        }

        /**  我的群组*/
        function qunzuSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.get('admin/group/getMyGroupList', {
                params: {
                    userId: userId,
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.qunzuData = returnData
            })
        }
        /** 群成员 弹框 */
        function cyChange(row) {
            dataContainer.id = row.id
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataSelectCy();
            dataContainer.dialogFormVisibleCy = true

        }
        /** 群成员 数据 */
        function dataSelectCy() {
            dataContainer.loadingCy = true
            http.get('admin/group/groupUserList', {
                params: {
                    groupId: dataContainer.id,
                    userName: dataContainer.userNameC,
                    phone: dataContainer.phoneC,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingCy = false;
                dataContainer.tableDataCy = {}
                let returnData = res.data
                dataContainer.tableDataCy = returnData
            })
        }
        function handleSearchCy() {
            dataSelectCy();
        }
        function clearSearchCy() {
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataSelectCy();
        }
        /** 申请信息 弹框 */
        function sqChange(row) {
            dataContainer.id = row.id
            dataSelectSq();
            dataContainer.dialogFormVisibleSq = true

        }
        /** 申请信息 数据 */
        function dataSelectSq() {
            dataContainer.loadingCy = true
            http.get('admin/group/groupUserList', {
                params: {
                    groupId: dataContainer.id,
                    userName: dataContainer.userNameC,
                    phone: dataContainer.phoneC,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingCy = false;
                dataContainer.tableDataSq = {}
                let returnData = res.data
                dataContainer.tableDataSq = returnData
            })
        }
        function handleSearchSq() {
            dataSelectSq();
        }
        function clearSearchSq() {
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''

            dataSelectSq();
        }

        /** 聊天记录 弹框 */
        function ltChange(row) {
            dataContainer.id = row.id
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataContainer.pageC = 1
            dataContainer.dialogFormVisibleLt = true
        }
        /** 聊天记录 数据 */
        function dataSelectLt() {
            dataContainer.loadingCy = true
            http.get('admin/history/page', {
                params: {
                    page: dataContainer.pageC,
                    limit: dataContainer.limitC,
                    groupId: dataContainer.id,
                    userName: dataContainer.userNameC,
                    phone: dataContainer.phoneC,
                    targetType: 2,
                    type: dataContainer.typeC,
                    content: dataContainer.contentC,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingCy = false;
                dataContainer.tableDataLt = {}
                let returnData = res.data
                dataContainer.tableDataLt = returnData
            })
        }
        function handleSearchLt() {
            dataSelectLt();
        }
        function clearSearchLt() {
            dataContainer.pageC = 1
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataSelectLt();
        }

        /**  我的消息*/
        function tousuSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.post('admin/messageInfo/page', {

                userId: userId,
                page: dataContainer.page,
                limit: dataContainer.limit,
                type: 1,
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.tousuData = returnData
            })
        }

        /**  好友请求*/
        function qingqiuSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.get('admin/friendRequest/list', {
                params: {
                    userId: userId,
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.tousuData = returnData
            })
        }


        /**  聊天记录*/
        function liaotianSelect() {
            dataContainer.tableDataLoading = true
            let userId = route.query.userId
            http.post('admin/history/chatHistory', {
                // params: {
                page: dataContainer.page,
                limit: dataContainer.limit,
                userId: userId,
                // }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading = false;
                let returnData = res.data
                dataContainer.liaotianData = returnData
            })
        }
        /**  聊天内容*/
        function complainDetails(row) {
            dataContainer.page1 = 1
            dataContainer.dialogFormVisible4 = true
            dataContainer.receiverUserId = row.receiverUserId
            dataContainer.senderUserId = row.senderUserId
            neirongSelect()
        }
        /**  获取聊天内容列表*/
        function neirongSelect() {
            dataContainer.tableDataLoading1 = true
            http.post('admin/history/userChatHistory', {
                // params: {
                receiverUserId: dataContainer.receiverUserId,
                senderUserId: dataContainer.senderUserId,
                page: dataContainer.page1,
                limit: dataContainer.limit1,
                // }
            }, {}).then((res) => {
                console.log(res)
                dataContainer.tableDataLoading1 = false;
                let returnData = res.data
                dataContainer.huihuaData = returnData
            })
        }
        // 修改钱包
        function rechargenone() {
            dataContainer.type = ''
            dataContainer.money = ''
            dataContainer.dialogFormVisible1 = true
        }
        function StairNoticeTo1() {
            let userId = route.query.userId
            if (dataContainer.type == '') {
                ElMessage({
                    message: '请选择修改类型',
                    type: 'warning',
                    onClose: () => {
                    }
                })

                return
            }
            if (dataContainer.money == '') {
                ElMessage({
                    message: '请输入金额',
                    type: 'warning',
                    onClose: () => {
                    }
                })
                return
            }
            http.get('admin/wallet/updateUserMoney', {
                params: {
                    userId: userId,
                    amount: dataContainer.money,
                    opt: dataContainer.type
                }
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataSelect()
                            dataContainer.dialogFormVisible1 = false
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                        }
                    })
                }
            })

        }
        /** 跳转用户详情 */
        function updates(userId, querys) {
            router.push({
                name: 'userDetail1',
                query: {
                    userId: userId,
                },
                params: {
                    sign: userId || new Date().getTime(),
                    querys,
                },
            });
        }
        /**  -------- */
        function timeDate2() {
            rechargeSelect()
        }
        function handleAvatarSuccess1(file, fileList) {
            ataContainer.avatarU = file.data
        }
        /** 点赞用户 弹框 */
        function dianzanChange(row) {

            dataContainer.tableDataDz = row.imPostsLikeDataList
            dataContainer.dialogFormVisibleDz = true

        }
        /** 评论用户 弹框 */
        function pinglunChange(row) {

            dataContainer.tableDataPl = row.imPostsCommentDataList
            dataContainer.dialogFormVisiblePl = true
        }
        function erweimaChange(row) {
            dataContainer.targetId = row.id
            var qrCodeDatas = dataContainer.targetId + '-getQrCode';
            qrcode.toDataURL(qrCodeDatas, (err, url) => {
                if (err) {
                    console.error(err);
                } else {
                    dataContainer.qrCodeData = url;
                }
            });
            dataContainer.loadingerweima = true;
        }
        /**  分页事件*/
        function handleSizeChangeQbmx(val) {
            dataContainer.limit = val
            walletSelect()
        }
        function handleCurrentChangeQbmx(val) {
            dataContainer.page = val
            walletSelect()
        }
        function handleSizeChangeTx(val) {
            dataContainer.limit = val
            withdrawSelect()
        }
        function handleCurrentChangeTx(val) {
            dataContainer.page = val
            withdrawSelect()
        }
        function handleSizeChangeCzmx(val) {
            dataContainer.limit = val
            rechargeSelect()
        }
        function handleCurrentChangeCzmx(val) {
            dataContainer.page = val
            rechargeSelect()
        }
        function handleSizeChangeDt(val) {
            dataContainer.limit = val
            dongtaiSelect()
        }
        function handleCurrentChangeDt(val) {
            dataContainer.page = val
            dongtaiSelect()
        }
        function handleSizeChangeDtpl(val) {
            dataContainer.limit1 = val
            pinglunSelects(dataContainer.talkId)
        }
        function handleCurrentChangeDtpl(val) {
            dataContainer.page1 = val
            pinglunSelects(dataContainer.talkId)
        }
        function handleSizeChangeWdxx(val) {
            dataContainer.limit = val
            tousuSelect()
        }
        function handleCurrentChangeWdxx(val) {
            dataContainer.page = val
            tousuSelect()
        }
        function handleSizeChangeHy(val) {
            dataContainer.limit = val
            haoyouSelect()
        }
        function handleCurrentChangeHy(val) {
            dataContainer.page = val
            haoyouSelect()
        }

        function handleSizeChangeLtjl(val) {
            dataContainer.limit = val
            liaotianSelect()
        }
        function handleCurrentChangeLtjl(val) {
            dataContainer.page = val
            liaotianSelect()
        }
        function handleSizeChangeLtnr(val) {
            dataContainer.limit1 = val
            neirongSelect(dataContainer.chatConversationId)
        }
        function handleCurrentChangeLtnr(val) {
            dataContainer.page1 = val
            neirongSelect(dataContainer.chatConversationId)
        }

        return {
            dataContainer,
            initData,
            prev,
            handleClick,
            dataSelect,
            ageChangeU,
            StairNoticeToU,
            ageChange,
            stateChange,
            ageChangeYj,
            msgChange,
            withdrawSelect,
            walletSelect,
            rechargeSelect,
            timeDate2,
            dongtaiSelect,
            talkAbout,
            advertdeletes,
            pldeletes,
            pinglunSelects,
            handleAvatarSuccess1,
            tousuSelect,
            liaotianSelect,
            qunzuSelect,
            complainDetails,
            neirongSelect,
            rechargenone,
            StairNoticeTo1,
            qingqiuSelect,
            cyChange,
            sqChange,
            ltChange,
            dataSelectCy,
            handleSearchCy,
            clearSearchCy,
            dataSelectSq,
            handleSearchSq,
            clearSearchSq,
            dataSelectLt,
            handleSearchLt,
            clearSearchLt,
            haoyouSelect,
            erweimaChange,


            handleSizeChangeQbmx,
            handleCurrentChangeQbmx,
            handleSizeChangeTx,
            handleCurrentChangeTx,
            handleSizeChangeCzmx,
            handleCurrentChangeCzmx,
            handleSizeChangeDt,
            handleCurrentChangeDt,
            handleSizeChangeDtpl,
            handleCurrentChangeDtpl,
            handleSizeChangeWdxx,
            handleCurrentChangeWdxx,
            handleSizeChangeLtjl,
            handleCurrentChangeLtjl,
            handleSizeChangeLtnr,
            handleCurrentChangeLtnr,
            dianzanChange,
            pinglunChange,
            updates,
            handleSizeChangeHy,
            handleCurrentChangeHy,


        };
    },
});
</script>

<style lang="scss" scoped>
.user-detail-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.user-detail-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.user-detail-back {
    display: inline-block;
    font-size: 14px;
    color: var(--nf-brand, #4286fa);
    text-decoration: none;
    margin-bottom: var(--nf-space-xs, 8px);

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.user-detail-tabs {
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

.user-detail-info-card,
.user-detail-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.user-detail-filter {
    margin-bottom: 0;
    border-bottom-left-radius: 0;
    border-bottom-right-radius: 0;
    border-bottom: none;
}

.user-detail-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.user-detail-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.user-detail-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.user-detail-filter-input {
    width: 160px;
}

.user-detail-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.user-detail-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.user-detail-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.detailtabel h2 {
    margin-top: 0;
}

.detailtabel .table_main table {
    width: 100%;
    border-collapse: collapse;
}

.detailtabel .table_main {
    border: 1px solid var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
    overflow: hidden;
}

.detailtabel table tr {
    border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.detailtabel table tr th {
    background-color: var(--nf-sidebar-bg-alt, #f7f8fa);
    padding: 12px 16px;
    border-right: 1px solid var(--nf-border, #e8eaed);
    border-bottom: 1px solid var(--nf-border, #e8eaed);
    color: var(--nf-text-regular, #303133);
    font-weight: 600;
    font-size: 14px;
    line-height: 1.5;
    white-space: nowrap;
}

.detailtabel table tr td {
    padding: 12px 16px;
    border-right: 1px solid var(--nf-border, #e8eaed);
    border-bottom: 1px solid var(--nf-border, #e8eaed);
    color: var(--nf-text-regular, #303133);
    font-size: 14px;
    background: var(--nf-card-bg, #fff);
}

.border-rt {
    border-right: none !important;
}

.border-bt {
    border-bottom: none !important;
}

.user-detail-info-card,
.user-detail-table-card {
    :deep(.el-button--primary) {
        background-color: transparent;
        border-color: var(--nf-brand, #4286fa);
        color: var(--nf-brand, #4286fa);

        &:hover {
            background-color: var(--nf-brand-lite, #e8f0fe);
            border-color: var(--nf-brand, #4286fa);
            color: var(--nf-brand-deep, #1066f9);
        }
    }
}

.el-upload {
    border: 1px dashed var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
    cursor: pointer;
    position: relative;
    overflow: hidden;
}

.avatar-uploader {
    border: 1px dashed var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
    cursor: pointer;
    position: relative;
    overflow: hidden;
    border-color: var(--nf-brand, #4286fa);
    width: 148px;
    height: 148px;
}

.el-upload:hover {
    border-color: var(--nf-brand, #4286fa);
}

.avatar-uploader-icon {
    font-size: 28px;
    color: var(--nf-text-secondary, #909399);
    width: 148px;
    height: 148px;
    line-height: 148px;
    text-align: center;
}

.avatar {
    width: 148px;
    height: 148px;
    display: block;
}
</style>
