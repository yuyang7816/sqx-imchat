package com.sqx.app.notification.utils;

import com.getui.push.v2.sdk.ApiHelper;
import com.getui.push.v2.sdk.GtApiConfiguration;
import com.getui.push.v2.sdk.api.PushApi;
import com.getui.push.v2.sdk.common.ApiResult;
import com.getui.push.v2.sdk.dto.req.Audience;
import com.getui.push.v2.sdk.dto.req.message.PushChannel;
import com.getui.push.v2.sdk.dto.req.message.PushDTO;
import com.getui.push.v2.sdk.dto.req.message.PushMessage;
import com.getui.push.v2.sdk.dto.req.message.android.AndroidDTO;
import com.getui.push.v2.sdk.dto.req.message.android.GTNotification;
import com.getui.push.v2.sdk.dto.req.message.android.ThirdNotification;
import com.getui.push.v2.sdk.dto.req.message.android.Ups;
import com.getui.push.v2.sdk.dto.req.message.harmony.HarmonyDTO;
import com.getui.push.v2.sdk.dto.req.message.harmony.HarmonyNotification;
import com.getui.push.v2.sdk.dto.req.message.ios.Alert;
import com.getui.push.v2.sdk.dto.req.message.ios.Aps;
import com.getui.push.v2.sdk.dto.req.message.ios.IosDTO;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @author chengming
 * @since 2025/6/19
 * <p>
 * 个推 推送工具类
 */
@Slf4j
public class GetuiPushUtil {

    /**
     * 消息推送
     * @param appId appid
     * @param appSecret appSecret
     * @param masterSecret masterSecret
     * @param title 推送标题
     * @param body 推送内容
     * @param clickType
     * 点击通知后续动作，
     * 目前支持以下后续动作，
     * intent：打开应用内特定页面（intent和want字段必须填写一个）
     * url：打开网页地址，
     * payload：自定义消息内容启动应用，
     * payload_custom：自定义消息内容不启动应用，
     * startapp：打开应用首页，
     * none：纯通知，无后续动作
     * @param url
     * 	点击通知栏消息时，唤起系统默认浏览器打开此链接。必须填写可访问的链接，url长度 ≤ 1024字
     * 示例：<a href="https://www.getui.com">...</a>
     * @param cid 用户cid
     */
    public static void push(String appId,
                            String appSecret,
                            String masterSecret,
                            String title,
                            String body,
                            String clickType,
                            String url,
                            String cid
    ) {
        PushApi pushApi = createApi(appId, appSecret, masterSecret);

        //根据cid进行单推
        PushDTO<Audience> pushDTO = new PushDTO<>();
        // 设置推送参数
        pushDTO.setRequestId(System.currentTimeMillis() + "");

        /* 设置个推通道参数 */
        PushMessage pushMessage = new PushMessage();
        pushDTO.setPushMessage(pushMessage);
        GTNotification notification = new GTNotification();
        pushMessage.setNotification(notification);
        notification.setTitle(title);
        notification.setBody(body);
        notification.setClickType(clickType);
        notification.setUrl(url);
        /* 设置个推通道参数，更多参数请查看文档或对象源码 */

        /* 设置厂商相关参数 */
        PushChannel pushChannel = new PushChannel();
        pushDTO.setPushChannel(pushChannel);
        /*配置安卓厂商参数*/
        AndroidDTO androidDTO = new AndroidDTO();
        pushChannel.setAndroid(androidDTO);
        Ups ups = new Ups();
        androidDTO.setUps(ups);
        ThirdNotification thirdNotification = new ThirdNotification();
        ups.setNotification(thirdNotification);
        thirdNotification.setTitle(title);
        thirdNotification.setBody(body);
        thirdNotification.setClickType(clickType);
        thirdNotification.setUrl(url);
        // 两条消息的notify_id相同，新的消息会覆盖老的消息，取值范围：0-2147483647
         thirdNotification.setNotifyId("2147483646");
        /*配置安卓厂商参数结束，更多参数请查看文档或对象源码*/

        /*设置ios厂商参数*/
        IosDTO iosDTO = new IosDTO();
        pushChannel.setIos(iosDTO);
        // 相同的collapseId会覆盖之前的消息
        iosDTO.setApnsCollapseId("2147483646");
        Aps aps = new Aps();
        iosDTO.setAps(aps);
        Alert alert = new Alert();
        aps.setAlert(alert);
        alert.setTitle(title);
        alert.setBody(body);
        /*设置ios厂商参数结束，更多参数请查看文档或对象源码*/

        /*配置鸿蒙厂商参数*/
        HarmonyDTO harmonyDTO = new HarmonyDTO();
        pushChannel.setHarmony(harmonyDTO);
        HarmonyNotification harmonyNotification = new HarmonyNotification();
        harmonyDTO.setNotification(harmonyNotification);
        harmonyNotification.setTitle(title);
        harmonyNotification.setBody(body);

        // 鸿蒙通知类型默认为营销推广
        // 其他值查看文档 https://docs.getui.com/getui/server/rest_v2/common_args/?id=doc-title-6
        harmonyNotification.setCategory("CATEGORY_PROMO");
        harmonyNotification.setClickType(clickType);
        /*配置鸿蒙厂商参数结束，更多参数请查看文档或对象源码*/

        /*设置接收人信息*/
        Audience audience = new Audience();
        pushDTO.setAudience(audience);
        audience.addCid(cid);
        /*设置接收人信息结束*/

        // 进行cid单推
        ApiResult<Map<String, Map<String, String>>> apiResult = pushApi.pushToSingleByCid(pushDTO);
        if (apiResult.isSuccess()) {
            // success
            log.info("弹窗推送成功");
            log.info(apiResult.getData().toString());
        } else {
            // failed
            log.error("弹窗推送失败");
            log.error("code:{}, msg: {}", apiResult.getCode(), apiResult.getMsg());
        }
    }

    /**
     * 创建api
     */
    private static PushApi createApi(String appId, String appSecret, String masterSecret) {
        // 设置httpClient最大连接数，当并发较大时建议调大此参数。或者启动参数加上 -Dhttp.maxConnections=200
        //System.setProperty("http.maxConnections", "200");
        GtApiConfiguration apiConfiguration = new GtApiConfiguration();

        //填写应用配置
        apiConfiguration.setAppId(appId);
        apiConfiguration.setAppKey(appSecret);
        apiConfiguration.setMasterSecret(masterSecret);

        // 接口调用前缀，请查看文档: 接口调用规范 -> 接口前缀
        apiConfiguration.setDomain("https://restapi.getui.com/v2/");
        // 实例化ApiHelper对象，用于创建接口对象
        ApiHelper apiHelper = ApiHelper.build(apiConfiguration);
        // 创建对象，建议复用。目前有PushApi、StatisticApi、UserApi
        PushApi pushApi = apiHelper.creatApi(PushApi.class);

        return pushApi;
    }
}
