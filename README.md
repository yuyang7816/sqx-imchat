<div align="center">

# **省钱兄JAVA IM 聊天三端开源系统（JAVA + Uni-app + Vue3）**

**服务端 · 管理端 · 用户端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-功能说明.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.6.11-6DB33F.svg)](docs/服务端-功能说明.md)
[![Vue](https://img.shields.io/badge/Vue-3.5-42b883.svg)](docs/管理端-功能说明.md)
[![uni-app](https://img.shields.io/badge/uni--app-用户端-2b9939.svg)](user/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄JAVA IM 聊天三端开源系统**是一套即时通讯业务系统，采用前后端分离架构，服务端、管理端、用户端全套代码开源。用户端应用名是「IM聊天」，`manifest.json` 里 H5 标题也是「IM聊天」。管理端登录页左侧标题是「消息运营管理中台」。

服务端基于 **Spring Boot 2.6.11**（**Java 8**）构建，工程名 `sqx-server`，负责接口、数据库、WebSocket 聊天，以及支付、短信、文件上传等外部能力。启动类是 `com.sqx.SqxApplication`。默认 **端口 9192**，上下文路径 **`/sqx_fast`**。接口文档是 `http://127.0.0.1:9192/sqx_fast/doc.html`。
管理端在 `admin/im-admin`，基于 **Vue 3.5**、**Vite 5** 与 **Element Plus** 开发。工作人员在电脑浏览器里管理用户、聊天群、聊天记录、动态、财务和系统配置。
用户端基于 **uni-app**（Vue 3）开发，覆盖 H5 与微信小程序。底部四个栏目是 **首页**、**通讯录**、**发现**、**我的**。首页是会话列表，通讯录按字母列出好友，发现里进入好友圈，我的里查看钱包、动态和设置。

本仓库为服务端、管理端、用户端全套源码。线上 H5 是 [https://im.xianmaxiong.com](https://im.xianmaxiong.com)，打开后标题为「登录」或「消息」。用户端接口写在 [`user/common/config.js`](user/common/config.js)，当前指向 `https://im.xianmaxiong.com/sqx_fast`，聊天 WebSocket 指向 `wss://im.xianmaxiong.com/wss/ws`。管理端开发代理写在 [`admin/im-admin/vite.config.js`](admin/im-admin/vite.config.js)，当前指向 `https://imadmin.xianmaxiong.com/sqx_fast/`。

- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **产品官网**：[https://www.xiansqx.cn](https://www.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-imchat.git](https://gitee.com/maxiaodong1996/sqx-imchat.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-imchat.git](https://github.com/yuyang7816/sqx-imchat.git)

## **2. 移动端界面预览**

截图来自本项目线上 H5（`https://im.xianmaxiong.com`），按 390×844 手机视口截取。底部栏目是 **首页**、**通讯录**、**发现**、**我的**。登录页是当时打开的真实页面，大字是「手机号登录」。首页顶部是「IM聊天」和「搜索聊天记录」，当时没有会话，中间是「暂无联系人」。通讯录有「新朋友」和「群聊」，当时没有好友，中间是「暂无好友」。发现页能看到「好友圈」。我的页当时没有登录资料，显示「IM用户」，下面是「我的钱包」「我的动态」「设置中心」。

<div align="center">

| 首页 | 通讯录 | 发现 | 我的 | 登录 |
| :---: | :---: | :---: | :---: | :---: |
| <img src="https://im.xianmaxiong.com/service/upload/2026/11/19/43997734-2584-4bd7-9b9a-ccddf89bf05f.png" width="160" alt="首页" /> | <img src="https://im.xianmaxiong.com/service/upload/2026/11/19/afee12cc-e920-4520-88de-378cf9adf679.png" width="160" alt="通讯录" /> | <img src="https://im.xianmaxiong.com/service/upload/2026/11/19/ac5de41e-07b4-43b5-827b-4818a3c5f3c8.png" width="160" alt="发现" /> | <img src="https://im.xianmaxiong.com/service/upload/2026/11/19/aceb1375-b945-45df-b3a2-73219c2cd164.png" width="160" alt="我的" /> | <img src="https://im.xianmaxiong.com/service/upload/2026/11/19/aa34f9d6-2e0a-4b11-bfc6-b5cb664a566a.png" width="160" alt="登录" /> |

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端。** 要登录本机数据、管理用户和聊天记录，需要服务端已经启动。只想先看用户端界面时，线上 H5 [https://im.xianmaxiong.com](https://im.xianmaxiong.com) 已经可以直接打开。

**说明：** 仓库里的管理端**不包含**可直接运行的 `node_modules`。克隆或下载后，在 **`admin/im-admin`** 目录下**必须先执行一次** `npm install`，再启动开发命令。用户端用 HBuilderX 打开 `user` 目录运行。`user` 目录没有启动脚本，不要在这里执行 `npm run dev`。更细的点击步骤见 [docs](docs/服务端-运行教程.md)。

### **4.1 服务端**

安装 **JDK 8**、**Maven**、**MySQL**（5.7 或 8.0，字符集 `utf8mb4`）和 **Redis**。新建数据库 `im`，导入 [`server/db/im.sql`](server/db/im.sql)。这一份脚本里已经包含用户、好友、群聊、会话、钱包、菜单等表和初始数据，但不会自动建库。库已经导入后，如需补上后续字段变更，再执行 [`server/db/update.sql`](server/db/update.sql)。

[`server/sqx-application/src/main/resources/application.yml`](server/sqx-application/src/main/resources/application.yml) 里 `spring.profiles.active` 当前是 **`prod`**，实际连库读的是 [`application-prod.yml`](server/sqx-application/src/main/resources/application-prod.yml)。仓库里的这份配置指向远程库，启动前请改成你自己的 MySQL，库名用 `im`，不要沿用文件里的账号。本机练习可以把 `spring.profiles.active` 改成 **`dev`**，[`application-dev.yml`](server/sqx-application/src/main/resources/application-dev.yml) 默认连 `127.0.0.1:3306/im`，用户名 `root`，密码 `123456`。

Redis 要先启动。`application-dev.yml` 和 `application-prod.yml` 里 `redisson.host` 默认是 `127.0.0.1`，端口 `6379`，密码为空。服务端启动时会按这段配置创建 Redisson 客户端。

在 `server` 目录用 Maven 启动，或用 IDEA 运行启动类 `com.sqx.SqxApplication`。默认 **端口 9192**，上下文路径 **`/sqx_fast`**。进程没有报错退出，并且浏览器能打开 `http://127.0.0.1:9192/sqx_fast/doc.html`，即表示起来了。

导入脚本后的管理端账号是 `admin`，密码是 `123456`。这是后台登录账号，不是 MySQL 的 root 密码。

更完整的模块说明见 [服务端功能说明](docs/服务端-功能说明.md)。

### **4.2 管理端**

安装 **Node.js 18** 或更高版本。进入 `admin/im-admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd admin/im-admin
npm install
npm run dev
```

开发服务端口是 **8087**。浏览器打开 `http://127.0.0.1:8087`。登录页左侧标题是「消息运营管理中台」。

本机联调时，把 [`admin/im-admin/vite.config.js`](admin/im-admin/vite.config.js) 里 `server.proxy` 的 `/sqx_fast` `target` 改成 `http://127.0.0.1:9192/sqx_fast/`。仓库里现在写的是线上地址 `https://imadmin.xianmaxiong.com/sqx_fast/`，不改的话，本地页面连的仍是线上接口。`rewrite` 会去掉路径里的 `/sqx_fast`，`target` 末尾要保留 `/sqx_fast/`。只有你把服务端端口改掉，才需要改这个地址。页面技术是 **Vue 3.5.4**、**Element Plus 2.8.2**、**Vite 5.4.1**。

菜单和按钮说明见 [管理端功能说明](docs/管理端-功能说明.md)，安装与登录排查见 [管理端运行教程](docs/管理端-运行教程.md)。

### **4.3 用户端**

安装 **HBuilderX**。用「文件 → 打开目录」选中 **`user`** 这一层（里面能看到 `pages.json`、`manifest.json`），不要选整个三端根目录。然后「运行 → 运行到浏览器」。

`user` 目录不能用 `npm run dev` 启动。

浏览器打开后，未登录会进入「手机号登录」。登录后底部应能看到 **首页、通讯录、发现、我的**。

接口地址在 [`user/common/config.js`](user/common/config.js)。当前指向线上：

- 接口：`https://im.xianmaxiong.com/sqx_fast`
- 聊天：`wss://im.xianmaxiong.com/wss/ws`
- 表情：`https://im.xianmaxiong.com/emoji/`

要连本机服务端时，把接口改成 `http://127.0.0.1:9192/sqx_fast`，聊天改成 `ws://127.0.0.1:9192/sqx_fast/ws`。文件里留有注释掉的局域网地址，改的时候接口和聊天一起改，避免一个走线上、一个走本机。

界面组件是 **uView Plus 3.3.55**。四个底部栏目的用法见 [用户端功能说明](docs/用户端-功能说明.md)，运行步骤见 [用户端运行教程](docs/用户端-运行教程.md)。

微信小程序需安装微信开发者工具，并在 `manifest.json` 的 `mp-weixin.appid` 里填上你自己的小程序 AppId。仓库里这一项目前是空的。

## **5. 文档**

| 文档 | 内容 |
|---|---|
| [服务端运行教程](docs/服务端-运行教程.md) | 安装 JDK、建库、导入脚本、改配置、怎样算启动成功 |
| [管理端运行教程](docs/管理端-运行教程.md) | 安装 Node、把代理改到本机、`npm run dev`、登录后台 |
| [用户端运行教程](docs/用户端-运行教程.md) | 用 HBuilderX 打开 `user`，切换线上或本机接口 |
| [服务端功能说明](docs/服务端-功能说明.md) | 端口、登录方式、好友、群聊、会话、钱包各自做什么 |
| [管理端功能说明](docs/管理端-功能说明.md) | 左侧菜单、用户、聊天群、聊天记录、财务、系统配置 |
| [用户端功能说明](docs/用户端-功能说明.md) | 四个底部栏目、会话、通讯录、好友圈、钱包和我的 |

## **6. 目录结构**

```text
.
├── server/                  服务端。Spring Boot，启动类 com.sqx.SqxApplication
│   ├── db/
│   │   ├── im.sql           全量建表和初始数据，库名 im
│   │   └── update.sql       在 im.sql 导入之后执行的字段变更
│   ├── sqx-application/     启动模块，配置在 src/main/resources
│   ├── sqx-common/          WebSocket、Redis、支付、短信、文件、Shiro
│   ├── sqx-domain/          数据表对应的实体和 Mapper
│   └── sqx-modules/         业务模块（sqx-app、sqx-system、sqx-generator）
├── admin/
│   └── im-admin/            管理端。Vue 3 + Element Plus + Vite，开发端口 8087
├── user/                    用户端。uni-app（Vue 3），应用名「IM聊天」
├── docs/                    三端运行教程和功能说明，移动端预览图在 docs/images
├── LICENSE
└── README.md
```

## **7. 核心特性与技术栈**

### **7.1 产品能力**

**用户端**

- **首页**：会话列表。顶部是「IM聊天」，可以搜索聊天记录。右上角可以发起群聊、添加好友；App 里还可以扫一扫，H5 里这一项不出现。同一处还能打开收款码。没有会话时显示「暂无联系人」。左滑一条会话可以删除。有未读时，首页图标上有数字。
- **聊天**：单聊和群聊可以发文字、表情、图片、语音和视频。表情图片从配置里的表情域名加载。
- **通讯录**：按 A 到 Z 列出好友，顶部有「新朋友」和「群聊」。没有好友时显示「暂无好友」，有好友时底部显示「共 N 位好友」。
- **发现**：进入好友圈，查看、发布好友动态。
- **我的**：显示昵称和 IMID，可以打开个人二维码。下面是我的钱包、我的动态、设置中心。未拿到资料时昵称显示「IM用户」。
- **钱包**：查看余额和明细，充值、提现，以及二维码收款、二维码付款。第一次进钱包需要先设置钱包密码。
- **登录**：页面大字是「手机号登录」。可以用短信验证码登录，也可以切换成账号密码登录。同一页可以去注册、找回密码。

**管理端**

- **用户与内容**：用户中心、认证审核、动态管理、注销信息。这里管理的是用户端注册的 IM 用户。
- **聊天**：聊天群管理、聊天记录、聊天会话、消息中心、投诉中心。
- **交易**：财务中心可以查看支付、处理提现。充值和提现相关配置在系统配置里。
- **运营**：首页装修、帮助中心、会员管理（会员配置、会员特权、优惠券）。
- **系统**：数据中心、系统配置、管理员、角色、菜单。数字来自自己的数据库。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端。按 `pom.xml` 使用 JDK 8 |
| 框架 | **Spring Boot** | **2.6.11** | 提供接口，端口 `9192`，路径 `/sqx_fast` |
| 构建 | **Maven** | 3.6 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 5.7 或 8.0 | 业务数据。库名 `im`，脚本是 `db/im.sql` |
| 数据库访问 | **MyBatis-Plus** | 3.5.3.2 | 读写表 |
| 连接池 | **Druid** | 1.2.19 | 管理数据库连接 |
| 缓存 | **Redis** / **Redisson** | Redisson 3.18.0 | 启动时连接 `redisson` 里配置的地址，默认本机 `6379` |
| 实时消息 | **WebSocket** | Spring WebSocket | 路径 `ws`，挂在 `/sqx_fast` 下面 |
| 管理端登录 | **Apache Shiro** | 1.4.0 | 后台账号、角色、菜单权限，登录页带图片验证码 |
| 用户端登录 | **JWT** | 请求头 `token` | 用户登录后的凭证，配置在 `application.yml` |
| 接口文档 | **Knife4j** / **springdoc** | 4.4.0 / 1.7.0 | 浏览器打开 `doc.html` 查看接口 |
| 对象存储 | **阿里云 OSS** | OSS SDK 3.4.0 | 可选。密钥在系统配置或云存储配置里填写 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 18 及以上 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | 3.5.4 | 后台每一个页面 |
| 构建 | **Vite** | 5.4.1 | 开发时热更新，默认端口 `8087` |
| 界面组件 | **Element Plus** | 2.8.2 | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | 4.4.5 | 登录页和各业务页的地址 |
| 状态 | **Pinia** | 2.2.2 | 记住登录状态 |
| 请求 | **Axios** | 1.7.7 | 把操作发给服务端 |

### **7.4 用户端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app**（Vue 3） | Vue 3 | 同一套页面可运行到浏览器、微信小程序 |
| 开发工具 | **HBuilderX** | 正式版 | 打开 `user` 目录，运行到 Chrome 或微信开发者工具 |
| 界面组件 | **uView Plus** | 3.3.55 | 按钮、输入框、导航栏、弹窗、索引列表 |
| 应用名 | IM聊天 | 见 `manifest.json` | 底部栏目：首页、通讯录、发现、我的 |
| 微信小程序 | 微信开发者工具 | 可选 | 要自己的小程序 AppId 才能真机预览 |

## **8. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **9. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付宝等密钥需要自行申请，并在管理端系统配置中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>
