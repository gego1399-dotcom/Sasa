package com.huawei.hms.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.checkout.components.wallet.BuildConfig;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.init.AutoInitHelper;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.BaseVoidTask;
import com.huawei.hms.push.task.IntentCallable;
import com.huawei.hms.push.task.SendUpStreamTask;
import com.huawei.hms.push.task.SubscribeTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.EnableNotifyReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.api.entity.push.SubscribeReq;
import com.huawei.hms.support.api.entity.push.UpSendMsgReq;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.NetWorkUtil;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class HmsMessaging {
    public static final String DEFAULT_TOKEN_SCOPE = "HCM";

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f34834c = Pattern.compile("[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");

    /* renamed from: a, reason: collision with root package name */
    private Context f34835a;

    /* renamed from: b, reason: collision with root package name */
    private HuaweiApi<Api.ApiOptions.NoOptions> f34836b;

    private HmsMessaging(Context context) {
        Preconditions.checkNotNull(context);
        this.f34835a = context;
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f34836b = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f34836b = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f34836b.setKitSdkVersion(60700300);
    }

    private zf.c a(String str, String str2) {
        String reportEntry = PushBiUtil.reportEntry(this.f34835a, PushNaming.SUBSCRIBE);
        if (str == null || !f34834c.matcher(str).matches()) {
            PushBiUtil.reportExit(this.f34835a, PushNaming.SUBSCRIBE, reportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
            HMSLog.e("HmsMessaging", "Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
            throw new IllegalArgumentException("Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
        }
        if (ProxyCenter.getProxy() != null) {
            HMSLog.i("HmsMessaging", "use proxy subscribe.");
            return TextUtils.equals(str2, "Sub") ? ProxyCenter.getProxy().subscribe(this.f34835a, str, reportEntry) : ProxyCenter.getProxy().unsubscribe(this.f34835a, str, reportEntry);
        }
        try {
            ErrorEnum a2 = t.a(this.f34835a);
            if (a2 != ErrorEnum.SUCCESS) {
                throw a2.toApiException();
            }
            if (NetWorkUtil.getNetworkType(this.f34835a) == 0) {
                HMSLog.e("HmsMessaging", "no network");
                throw ErrorEnum.ERROR_NO_NETWORK.toApiException();
            }
            SubscribeReq subscribeReq = new SubscribeReq(this.f34835a, str2, str);
            subscribeReq.setToken(BaseUtils.getLocalToken(this.f34835a, null));
            return c.b() ? this.f34836b.doWrite(new BaseVoidTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(subscribeReq), reportEntry)) : this.f34836b.doWrite(new SubscribeTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(subscribeReq), reportEntry));
        } catch (ApiException e10) {
            Af.d dVar = new Af.d();
            synchronized (dVar.f818a) {
                try {
                    if (!dVar.f819b) {
                        dVar.f819b = true;
                        dVar.f821d = e10;
                        dVar.f818a.notifyAll();
                        dVar.e();
                    }
                    PushBiUtil.reportExit(this.f34835a, PushNaming.SUBSCRIBE, reportEntry, e10.getStatusCode());
                    return dVar;
                } finally {
                }
            }
        } catch (Exception unused) {
            Af.d dVar2 = new Af.d();
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            ApiException apiException = errorEnum.toApiException();
            synchronized (dVar2.f818a) {
                try {
                    if (!dVar2.f819b) {
                        dVar2.f819b = true;
                        dVar2.f821d = apiException;
                        dVar2.f818a.notifyAll();
                        dVar2.e();
                    }
                    PushBiUtil.reportExit(this.f34835a, PushNaming.SUBSCRIBE, reportEntry, errorEnum);
                    return dVar2;
                } finally {
                }
            }
        }
    }

    public static synchronized HmsMessaging getInstance(Context context) {
        HmsMessaging hmsMessaging;
        synchronized (HmsMessaging.class) {
            hmsMessaging = new HmsMessaging(context);
        }
        return hmsMessaging;
    }

    public boolean isAutoInitEnabled() {
        return AutoInitHelper.isAutoInitEnabled(this.f34835a);
    }

    public void send(RemoteMessage remoteMessage) {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.e("HmsMessaging", "Operation(send) unsupported");
            throw new UnsupportedOperationException("Operation(send) unsupported");
        }
        HMSLog.i("HmsMessaging", "send upstream message");
        a(remoteMessage);
    }

    public void setAutoInitEnabled(boolean z5) {
        AutoInitHelper.setAutoInitEnabled(this.f34835a, z5);
    }

    public zf.c subscribe(String str) {
        HMSLog.i("HmsMessaging", "invoke subscribe");
        return a(str, "Sub");
    }

    public zf.c turnOffPush() {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.i("HmsMessaging", "turn off for proxy");
            return ProxyCenter.getProxy().turnOff(this.f34835a, null);
        }
        HMSLog.i("HmsMessaging", "invoke turnOffPush");
        return a(false);
    }

    public zf.c turnOnPush() {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.i("HmsMessaging", "turn on for proxy");
            return ProxyCenter.getProxy().turnOn(this.f34835a, null);
        }
        HMSLog.i("HmsMessaging", "invoke turnOnPush");
        return a(true);
    }

    public zf.c unsubscribe(String str) {
        HMSLog.i("HmsMessaging", "invoke unsubscribe");
        return a(str, "UnSub");
    }

    private void a(RemoteMessage remoteMessage) {
        String reportEntry = PushBiUtil.reportEntry(this.f34835a, PushNaming.UPSEND_MSG);
        ErrorEnum a2 = t.a(this.f34835a);
        if (a2 == ErrorEnum.SUCCESS) {
            if (!TextUtils.isEmpty(remoteMessage.getTo())) {
                if (!TextUtils.isEmpty(remoteMessage.getMessageId())) {
                    if (!TextUtils.isEmpty(remoteMessage.getData())) {
                        UpSendMsgReq upSendMsgReq = new UpSendMsgReq();
                        upSendMsgReq.setPackageName(this.f34835a.getPackageName());
                        upSendMsgReq.setMessageId(remoteMessage.getMessageId());
                        upSendMsgReq.setTo(remoteMessage.getTo());
                        upSendMsgReq.setData(remoteMessage.getData());
                        upSendMsgReq.setMessageType(remoteMessage.getMessageType());
                        upSendMsgReq.setTtl(remoteMessage.getTtl());
                        upSendMsgReq.setCollapseKey(remoteMessage.getCollapseKey());
                        upSendMsgReq.setSendMode(remoteMessage.getSendMode());
                        upSendMsgReq.setReceiptMode(remoteMessage.getReceiptMode());
                        if (c.b()) {
                            this.f34836b.doWrite(new BaseVoidTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(upSendMsgReq), reportEntry));
                            return;
                        } else {
                            a(upSendMsgReq, reportEntry);
                            return;
                        }
                    }
                    HMSLog.e("HmsMessaging", "Mandatory parameter 'data' missing");
                    PushBiUtil.reportExit(this.f34835a, PushNaming.UPSEND_MSG, reportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
                    throw new IllegalArgumentException("Mandatory parameter 'data' missing");
                }
                HMSLog.e("HmsMessaging", "Mandatory parameter 'message_id' missing");
                PushBiUtil.reportExit(this.f34835a, PushNaming.UPSEND_MSG, reportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
                throw new IllegalArgumentException("Mandatory parameter 'message_id' missing");
            }
            HMSLog.e("HmsMessaging", "Mandatory parameter 'to' missing");
            PushBiUtil.reportExit(this.f34835a, PushNaming.UPSEND_MSG, reportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
            throw new IllegalArgumentException("Mandatory parameter 'to' missing");
        }
        HMSLog.e("HmsMessaging", "Message sent failed:" + a2.getExternalCode() + ':' + a2.getMessage());
        PushBiUtil.reportExit(this.f34835a, PushNaming.UPSEND_MSG, reportEntry, a2);
        throw new UnsupportedOperationException(a2.getMessage());
    }

    private zf.c a(boolean z5) {
        String reportEntry = PushBiUtil.reportEntry(this.f34835a, PushNaming.SET_NOTIFY_FLAG);
        if (c.d(this.f34835a) && !c.b()) {
            if (HwBuildEx.VERSION.EMUI_SDK_INT < 12) {
                HMSLog.e("HmsMessaging", "operation not available on Huawei device with EMUI lower than 5.1");
                Af.d dVar = new Af.d();
                ErrorEnum errorEnum = ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED;
                ApiException apiException = errorEnum.toApiException();
                synchronized (dVar.f818a) {
                    try {
                        if (!dVar.f819b) {
                            dVar.f819b = true;
                            dVar.f821d = apiException;
                            dVar.f818a.notifyAll();
                            dVar.e();
                        }
                    } finally {
                    }
                }
                PushBiUtil.reportExit(this.f34835a, PushNaming.SET_NOTIFY_FLAG, reportEntry, errorEnum);
                return dVar;
            }
            if (c.b(this.f34835a) < 90101310) {
                HMSLog.i("HmsMessaging", "turn on/off with broadcast v1");
                Intent putExtra = new Intent("com.huawei.intent.action.SELF_SHOW_FLAG").putExtra("enalbeFlag", PushEncrypter.encrypterOld(this.f34835a, this.f34835a.getPackageName() + "#" + z5));
                putExtra.setPackage(BuildConfig.PLATFORM_TYPE);
                return zf.f.b(new IntentCallable(this.f34835a, putExtra, reportEntry));
            }
            HMSLog.i("HmsMessaging", "turn on/off with broadcast v2");
            new PushPreferences(this.f34835a, "push_notify_flag").saveBoolean("notify_msg_enable", !z5);
            Uri parse = Uri.parse("content://" + this.f34835a.getPackageName() + ".huawei.push.provider/push_notify_flag.xml");
            Intent intent = new Intent("com.huawei.android.push.intent.SDK_COMMAND");
            intent.putExtra("type", "enalbeFlag");
            intent.putExtra("pkgName", this.f34835a.getPackageName());
            intent.putExtra("url", parse);
            intent.setPackage(BuildConfig.PLATFORM_TYPE);
            return zf.f.b(new IntentCallable(this.f34835a, intent, reportEntry));
        }
        HMSLog.i("HmsMessaging", "turn on/off with AIDL");
        EnableNotifyReq enableNotifyReq = new EnableNotifyReq();
        enableNotifyReq.setPackageName(this.f34835a.getPackageName());
        enableNotifyReq.setEnable(z5);
        return this.f34836b.doWrite(new BaseVoidTask(PushNaming.SET_NOTIFY_FLAG, JsonUtil.createJsonString(enableNotifyReq), reportEntry));
    }

    private void a(UpSendMsgReq upSendMsgReq, String str) {
        String str2;
        upSendMsgReq.setToken(BaseUtils.getLocalToken(this.f34835a, null));
        try {
            str2 = str;
        } catch (Exception e10) {
            e = e10;
            str2 = str;
        }
        try {
            this.f34836b.doWrite(new SendUpStreamTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(upSendMsgReq), str2, upSendMsgReq.getPackageName(), upSendMsgReq.getMessageId()));
        } catch (Exception e11) {
            e = e11;
            Exception exc = e;
            if (exc.getCause() instanceof ApiException) {
                PushBiUtil.reportExit(this.f34835a, PushNaming.UPSEND_MSG, str2, ((ApiException) exc.getCause()).getStatusCode());
            } else {
                PushBiUtil.reportExit(this.f34835a, PushNaming.UPSEND_MSG, str2, ErrorEnum.ERROR_INTERNAL_ERROR);
            }
        }
    }
}
