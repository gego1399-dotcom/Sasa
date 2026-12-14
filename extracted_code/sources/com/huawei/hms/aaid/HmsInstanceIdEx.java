package com.huawei.hms.aaid;

import Af.d;
import Rh.C;
import android.app.Activity;
import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.b;
import com.huawei.hms.opendevice.f;
import com.huawei.hms.opendevice.h;
import com.huawei.hms.support.log.HMSLog;
import java.util.UUID;
import zf.c;

@Deprecated
/* loaded from: classes4.dex */
public class HmsInstanceIdEx {
    public static final String TAG = "HmsInstanceIdEx";

    /* renamed from: a, reason: collision with root package name */
    private Context f33550a;

    /* renamed from: b, reason: collision with root package name */
    private PushPreferences f33551b;

    /* renamed from: c, reason: collision with root package name */
    private HuaweiApi<Api.ApiOptions.NoOptions> f33552c;

    private HmsInstanceIdEx(Context context) {
        this.f33551b = null;
        this.f33550a = context;
        this.f33551b = new PushPreferences(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f33552c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f33552c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f33552c.setKitSdkVersion(60700300);
    }

    private c a(Exception exc) {
        d dVar = new d();
        synchronized (dVar.f818a) {
            try {
                if (!dVar.f819b) {
                    dVar.f819b = true;
                    dVar.f821d = exc;
                    dVar.f818a.notifyAll();
                    dVar.e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    public static HmsInstanceIdEx getInstance(Context context) {
        Preconditions.checkNotNull(context);
        return new HmsInstanceIdEx(context);
    }

    public void deleteAAID(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (this.f33551b.containsKey(str)) {
                this.f33551b.removeKey(str);
                this.f33551b.removeKey(a(str));
            }
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public String getAAId(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (this.f33551b.containsKey(str)) {
                return this.f33551b.getString(str);
            }
            String uuid = UUID.randomUUID().toString();
            this.f33551b.saveString(str, uuid);
            this.f33551b.saveLong(a(str), Long.valueOf(System.currentTimeMillis()));
            return uuid;
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public long getCreationTime(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (!this.f33551b.containsKey(a(str))) {
                getAAId(str);
            }
            return this.f33551b.getLong(a(str));
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public c getToken() {
        if (ProxyCenter.getProxy() == null) {
            String a2 = h.a(this.f33550a, "push.gettoken");
            try {
                TokenReq b7 = b.b(this.f33550a, null, null);
                b7.setAaid(HmsInstanceId.getInstance(this.f33550a).getId());
                return this.f33552c.doWrite(new f("push.gettoken", b7, this.f33550a, a2));
            } catch (RuntimeException unused) {
                Context context = this.f33550a;
                ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
                h.a(context, "push.gettoken", a2, errorEnum);
                return a(errorEnum.toApiException());
            } catch (Exception unused2) {
                Context context2 = this.f33550a;
                ErrorEnum errorEnum2 = ErrorEnum.ERROR_INTERNAL_ERROR;
                h.a(context2, "push.gettoken", a2, errorEnum2);
                return a(errorEnum2.toApiException());
            }
        }
        try {
            HMSLog.i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
            ProxyCenter.getProxy().getToken(this.f33550a, null, null);
            d dVar = new d();
            TokenResult tokenResult = new TokenResult();
            synchronized (dVar.f818a) {
                try {
                    if (!dVar.f819b) {
                        dVar.f819b = true;
                        dVar.f820c = tokenResult;
                        dVar.f818a.notifyAll();
                        dVar.e();
                    }
                } finally {
                }
            }
            return dVar;
        } catch (ApiException e10) {
            return a(e10);
        } catch (Exception unused3) {
            return a(ErrorEnum.ERROR_INTERNAL_ERROR.toApiException());
        }
    }

    private String a(String str) {
        return C.p("creationTime", str);
    }
}
