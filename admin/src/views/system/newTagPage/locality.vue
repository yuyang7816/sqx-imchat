<template>
    <div class="locality-page">
        <div class="nf-page-hero locality-hero">
            <span class="hero-badge">聊天群管理</span>
            <h2 class="hero-title">群组列表</h2>
            <p class="hero-desc">管理聊天群组，支持按群主、群名称、状态与认证筛选，可查看成员、聊天记录与群二维码</p>
        </div>

        <div class="nf-filter-card locality-filter">
            <div class="filter-head">筛选条件</div>
            <div class="locality-filter-form">
                <div class="locality-filter-item">
                    <span class="locality-filter-label">群主昵称：</span>
                    <el-input
                        v-model="dataContainer.userNameT"
                        placeholder="请输入群主昵称"
                        @keydown.enter.native="handleSearch"
                        class="locality-filter-input"
                    />
                </div>
                <div class="locality-filter-item">
                    <span class="locality-filter-label">群名称：</span>
                    <el-input
                        v-model="dataContainer.nameT"
                        placeholder="请输入群名称"
                        @keydown.enter.native="handleSearch"
                        class="locality-filter-input"
                    />
                </div>
                <div class="locality-filter-item">
                    <span class="locality-filter-label">状态：</span>
                    <el-select
                        v-model="dataContainer.statusT"
                        class="locality-filter-input"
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
                <div class="locality-filter-item">
                    <span class="locality-filter-label">是否开启认证：</span>
                    <el-select
                        v-model="dataContainer.inviteVerifyT"
                        class="locality-filter-input"
                        placeholder="请选择是否开启认证"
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
                <div class="locality-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="locality-tabs" @tab-click="handleClick">
            <el-tab-pane label="群列表" name="first">
                <div class="nf-table-card locality-table-card">
                <el-table :data="dataContainer.tableData.records" v-loading="dataContainer.loading" style="width: 100%">
                    <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                    <el-table-column prop="ownerUserInfo" label="群主昵称" fixed="left">
                        <template #default="scope">
                            <span
                                v-if="scope.row.ownerUserInfo"
                                class="locality-user-link"
                                @click="updates(scope.row.ownerUserId)"
                            >{{ scope.row.ownerUserInfo.userName ? scope.row.ownerUserInfo.userName : '未绑定' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="ownerUserInfo" label="群主头像">
                        <template #default="scope">
                            <img v-if="scope.row.ownerUserInfo && scope.row.ownerUserInfo.avatar"
                                :src="scope.row.ownerUserInfo.avatar" style="width: 60px;height: 60px;" />
                            <span v-else> - </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="name" label="群名称" fixed="left"></el-table-column>
                    <el-table-column prop="notice" label="群公告" width="100"></el-table-column>
                    <el-table-column prop="qrCode" label="群二维码" width="120">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="erweimaChange(scope.row)" style="margin: 5px;">查看</el-button>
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
                    <el-table-column prop="noticeImg" label="组公告图片" width="200">
                        <template #default="scope">
                            <div v-if="scope.row.noticeImg">
                                <el-popover placement="top-start" title="" trigger="hover"  popper-style="width:420px;"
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
                            <el-switch v-model="scope.row.status" class="ml-2" :active-value="dataContainer.active"
                                :inactive-value="dataContainer.inactive" @change="changeBtn(scope.row)"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />

                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="primary" @click="cyChange(scope.row)" style="margin: 5px;">群组成员</el-button>
                            <!-- <el-button size="small" type="primary" @click="sqChange(scope.row)" style="margin: 5px;">入群申请</el-button> -->
                            <el-button size="small" type="primary" @click="ltChange(scope.row)" style="margin: 5px;">聊天记录</el-button>
                            <!-- <el-button size="small" type="danger" @click="handleDelete(scope.row)" style="margin: 5px;">删除</el-button> -->
                        </template>
                    </el-table-column>
                </el-table>
                <div class="locality-pagination">
                    <el-pagination
                        @size-change="handleSizeChange"
                        @current-change="handleCurrentChange"
                        :page-sizes="[10, 20, 30, 50, 100]"
                        :page-size="dataContainer.limit"
                        :current-page="dataContainer.page"
                        layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableData.total"
                    />
                </div>
                </div>
            </el-tab-pane>
        </el-tabs>

            <!-- 添加/修改弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
                    <el-input style="width:50%;" v-model="dataContainer.name" type="text"
                        placeholder="请输入名称"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">链接：</span>
                    <el-input style="width:50%;" v-model="dataContainer.url" type="text" placeholder="请输入链接"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">描述：</span>
                    <el-input style="width:50%;" v-model="dataContainer.description" type="text"
                        placeholder="请输入描述"></el-input>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
                    <el-input style="width:50%;" v-model="dataContainer.sort" type="text"
                        placeholder="请输入排序"></el-input>
                </div>

                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
                    <div style="display: inline-block;">
                        <el-upload class="avatar-uploader" v-model="dataContainer.imageUrl"
                            style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"
                            action="https://tcxxadmin.xianmaxiong.com/sqx_fast/alioss/upload" :show-file-list="false"
                            :on-success="handleAvatarSuccess1">
                            <img v-if="dataContainer.imageUrl" :src="dataContainer.imageUrl" class="avatar"
                                style="width: 148px;height: 148px;" />
                            <SvgIcon v-else style="width:23px;height:23px;color: #efefef;" name="svg:plus.svg">
                            </SvgIcon>
                            <!-- <Plus v-else style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;color: #efefef;"/> -->
                            <!-- <Edit style="width: 1em; height: 1em; margin-right: 8px" /> -->

                        </el-upload>
                    </div>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleU = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToU" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
                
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
                        <el-input v-model="dataContainer.phoneC" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearchCy" style="width: 150px;" />
                    </div>
                    <el-button size="small" type="primary" @click="handleSearchCy()">查询</el-button>
                    <el-button size="small" type="primary" @click="clearSearchCy()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableDataCy" v-loading="dataContainer.loadingCy" style="width: 100%">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="用户昵称">
                        <template #default="scope">
                            <span
                                v-if="scope.row.userName"
                                class="locality-user-link"
                                @click="updates(scope.row.userId)"
                            >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="avatar" label="用户图头">
                        <template #default="scope">
                            <img :src="scope.row.avatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="手机号"></el-table-column>
                    <el-table-column prop="joinTime" label="入群时间" width="180"></el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" @click="tqDelete(scope.row)" style="margin: 5px;">踢出群聊</el-button>
                        </template>
                    </el-table-column>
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
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>手机号：</span>
                        <el-input v-model="dataContainer.phoneC" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearchSq" style="width: 150px;" />
                    </div> -->
                    <el-button size="small" type="primary" plain @click="handleSearchSq()">查询</el-button>
                    <el-button size="small" type="primary" plain @click="clearSearchSq()">查询</el-button>
                </div>
                <el-table :data="dataContainer.tableDataSq" v-loading="dataContainer.loadingCy" style="width: 100%">
                    <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                    <el-table-column prop="userName" label="用户昵称">
                        <template #default="scope">
                            <span
                                v-if="scope.row.userName"
                                class="locality-user-link"
                                @click="updates(scope.row.userId)"
                            >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="userAvatar" label="用户图头">
                        <template #default="scope">
                            <img :src="scope.row.userAvatar" style="width: 60px;height: 60px;" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="申请时间" width="180"></el-table-column>
                    <el-table-column prop="description" label="审核说明" width="280"></el-table-column>
                    <el-table-column label="状态" width="100" fixed="right">
                        <template #default="scope">
                            <div v-if="scope.row.status==1">待验证</div>
                            <div v-if="scope.row.status==2">同意</div>
                            <div v-if="scope.row.status==3">拒绝</div>
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="100" fixed="right">
                        <template #default="scope">
                            <el-button size="small" type="danger" v-if="scope.row.status==1" @click="shenqingBtn(scope.row)" style="margin: 5px;">审核</el-button>
                        </template>
                    </el-table-column>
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
                    <!-- <div style="display: inline-block;margin: 5px;">
                        <span>手机号：</span>
                        <el-input v-model="dataContainer.phoneC" placeholder="请输入手机号"
                            @keydown.enter.native="handleSearchLt" style="width: 150px;" />
                    </div>
                    <div style="display: inline-block;margin: 5px;">
                        <span>内容类型：</span>
                        <el-select v-model="dataContainer.typeC" class="m-2" placeholder="请选择内容类型" style="width: 150px;"
                            @change="handleSearchLt">
                            <el-option v-for="(item, index) in dataContainer.typeData" :key="index" :label="item.label"
                                :value="item.value" />
                        </el-select>
                    </div> -->
                    <div style="display: inline-block;margin: 5px;">
                        <span>聊天内容：</span>
                        <el-input v-model="dataContainer.contentC" placeholder="请输入聊天内容"
                            @keydown.enter.native="handleSearchLt" style="width: 150px;" />
                    </div>
                    
                    <el-button size="small" type="primary" plain @click="handleSearchLt()">查询</el-button>
                    <el-button size="small" type="primary" plain @click="clearSearchLt()">重置</el-button>
                </div>
                <el-table :data="dataContainer.tableDataLt.records" v-loading="dataContainer.loadingCy">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="senderUserName" label="用户昵称">
                        <template #default="scope">
                            <span
                                v-if="scope.row.senderUserName"
                                class="locality-user-link"
                                @click="updates(scope.row.senderUserId)"
                            >{{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderAvatar" label="用户图头">
                        <template #default="scope">
                            <img :src="scope.row.senderAvatar" style="width: 60px;height: 60px;" />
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
                            <span v-if="scope.row.type == 1">{{scope.row.content}}</span>
                            <span v-if="scope.row.type == 2">
                                <el-popover placement="top-start" title="" trigger="hover"  popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                    </template>
                                </el-popover>
                            </span>
                            <span v-if="scope.row.type == 3">
                                <el-popover placement="top-start" title="" trigger="hover"  popper-style="width:420px;">
                                    <template #reference>
                                        <img style="width: 50px; height: 50px;margin: 3px;" :src="scope.row.content" alt="">
                                    </template>
                                    <template #default style="width: 420px;">
                                        <img style="width: 400px; height: auto;" :src="scope.row.content" alt="">
                                    </template>
                                </el-popover>
                            </span>
                            <span v-if="scope.row.type == 4">
                                <video style="width: 180px;height: 100px;" :src="scope.row.content" type="audio/wav" controls="controls"></video>
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                </el-table>
                <div style="text-align: center;margin-top: 10px;">
                    <el-pagination @size-change="handleSizeChangeLt" @current-change="handleCurrentChangeLt"
                        :page-sizes="[10, 20, 30, 50, 100]" :page-size="dataContainer.limit"
                        :current-page="dataContainer.page" layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataLt.total">
                    </el-pagination>
                </div>
            </el-dialog>
            <!-- 审核 弹框 -->
            <el-dialog v-model="dataContainer.dialogFormVisibleSh" title="审核" width="80%" center>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
                    <el-radio-group v-model="dataContainer.status" class="ml-4"> 
                        
                        <el-radio :label="2">同意</el-radio>
                        <el-radio :label="3">拒绝</el-radio>
                    </el-radio-group>
                </div>
                <div style="margin-bottom: 10px;">
                    <span style="width: 200px;display: inline-block;text-align: right;">审核说明：</span>
                    <el-input style="width:50%;" v-model="dataContainer.description" type="textarea" rows="4"
                        placeholder="请输入审核说明"></el-input>
                </div>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button @click="dataContainer.dialogFormVisibleSh = false"
                            style="margin: 10px;">取消</el-button>
                        <el-button type="primary" @click="StairNoticeToSh" style="margin: 10px;">确认</el-button>
                    </span>
                </template>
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
import { defineComponent, reactive, toRef, ref } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import http from '@/http/request.js';
// import QrcodeVue from 'qrcode.vue';
import qrcode from 'qrcode';
export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        const qrValue = ref('https://www.example.com'); // 二维码内容
        const qrSize = ref(200); // 二维码大小

        const dataContainer = reactive({
            loading: false,
            activeName: 'first',
            tableData: {},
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
            statusData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '正常',
                    value: 1
                },
                {
                    label: '禁用',
                    value: 2
                }
            ],
            inviteVerifyData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '开启',
                    value: 1
                },
                {
                    label: '关闭',
                    value: 0
                }
            ],
            dialogFormVisibleCy:false,
            dialogFormVisibleSq:false,
            dialogFormVisibleLt:false,
            loadingCy:false,
            pageC:1,
            limitC:10,
            userNameC:'',
            phoneC:'',
            typeC:'',
            contentC:'',
            tableDataSq:[],
            tableDataCy:[],
            loadingLt:[],
            typeData:[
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
            status:1,
            description:'',
            dialogFormVisibleSh:false,
            userId:'',
            groupRequestsId:'',
            tableDataLt:{},
            loadingerweima:false,
            qrCodeData:'',




        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '群列表') {

                dataSelect();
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
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/group/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                ownerUserName: dataContainer.userNameT,
                inviteVerify: dataContainer.inviteVerifyT,
                status: dataContainer.statusT,
                name: dataContainer.nameT,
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
        /**  分页事件*/
        function handleSizeChange(val) {
            dataContainer.limit = val
            dataSelect()
        }
        function handleCurrentChange(val) {
            dataContainer.page = val
            dataSelect()
        }
         function handleSizeChangeLt(val) {
            dataContainer.limit = val
            dataSelectLt()
        }
        function handleCurrentChangeLt(val) {
            dataContainer.page = val
            dataSelectLt()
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
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.name = row.name
                dataContainer.imageUrl = row.imageUrl
                dataContainer.url = row.url
                dataContainer.sort = row.sort
                dataContainer.description = row.description
                dataContainer.state = row.state
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
                dataContainer.sort = ''
                dataContainer.description = ''
                dataContainer.state = ''
            }
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data
        }
        function StairNoticeToU() {

            if (dataContainer.titles == '添加') {
                dataContainer.routeUrl = 'admin/base/banner/save'
            } else {
                dataContainer.routeUrl = 'admin/base/banner/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                name: dataContainer.name,
                imageUrl: dataContainer.imageUrl,
                classify: dataContainer.classify,
                url: dataContainer.url,
                sort: dataContainer.sort,
                description: dataContainer.description,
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
         /** 跳转用户 */
        function updates(userId,querys) {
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
        function clearSearchCy(){
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataSelectCy();
        }
         /** 踢出群聊 */
        function tqDelete(data) {
            http.post('admin/group/kickOutGroup', {
                groupId:dataContainer.id,
                targetUserId:data.userId
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('操作成功');
                    dataSelectCy();
                } else {
                    messageError(res.msg);
                }
            })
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
            http.get('admin/group/groupRequestsList', {
                params: {
                    groupId: dataContainer.id,
                    userName: dataContainer.userNameC,
                    phone: dataContainer.phoneC,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingCy = false;
                dataContainer.tableDataSq = []
                let returnData = res.data
                dataContainer.tableDataSq = returnData
            })
        }
        function handleSearchSq() {
            dataSelectSq();
        }
        function clearSearchSq(){
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
           
            dataSelectSq();
        }
        function shenqingBtn(row){
            dataContainer.groupRequestsId = row.id
            dataContainer.userId = row.userId
            dataContainer.status = ''
            dataContainer.description = ''
            dataContainer.dialogFormVisibleSh = true
        }
        function StairNoticeToSh() {

            http.post('admin/group/updateGroupRequests', {
                groupRequestsId: dataContainer.groupRequestsId,
                userId: dataContainer.userId,
                status: dataContainer.status,
                description: dataContainer.description,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleSh = false
                            dataSelectSq()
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


        /** 聊天记录 弹框 */
        function ltChange(row) {
            dataContainer.id = row.id
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataContainer.pageC = 1
            dataContainer.dialogFormVisibleLt = true
            dataSelectLt();
        }
        /** 聊天记录 数据 */
        function dataSelectLt() {
            dataContainer.loadingCy = true
            http.get('admin/history/groupHistory', {
                params: {
                    page: dataContainer.pageC,
                    limit: dataContainer.limitC,
                    // groupId: dataContainer.id,
                    userName: dataContainer.userNameC,
                    // phone: dataContainer.phoneC,
                    // targetType:2,
                    // type:dataContainer.typeC,
                    content:dataContainer.contentC,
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
        function clearSearchLt(){
            dataContainer.pageC = 1
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataSelectLt();
        }
        function erweimaChange(row){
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



        return {
            dataContainer,
            addChangeU,
            handleClick,
            handleSearch,
            clearSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            updates,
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
            tqDelete,
            shenqingBtn,
            StairNoticeToSh,
            handleSizeChangeLt,
            handleCurrentChangeLt,
            erweimaChange,

        };
    },
});
</script>



<style lang="scss" scoped>
.locality-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.locality-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.locality-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.locality-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.locality-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.locality-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.locality-filter-input {
    width: 150px;
}

.locality-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.locality-tabs {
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

.locality-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.locality-user-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.locality-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}
</style>
