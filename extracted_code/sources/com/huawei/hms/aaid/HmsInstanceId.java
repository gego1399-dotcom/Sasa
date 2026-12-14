package com.huawei.hms.aaid;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.a;
import com.huawei.hms.opendevice.b;
import com.huawei.hms.opendevice.d;
import com.huawei.hms.opendevice.e;
import com.huawei.hms.opendevice.h;
import com.huawei.hms.opendevice.i;
import com.huawei.hms.opendevice.o;
import com.huawei.hms.support.log.HMSLog;
import zf.c;
import zf.f;

/* loaded from: classes4.dex */
public class HmsInstanceId {
    public static final String TAG = "HmsInstanceId";

    /* renamed from: a, reason: collision with root package name */
    private Context f33547a;

    /* renamed from: b, reason: collision with root package name */
    private PushPreferences f33548b;

    /* renamed from: c, reason: collision with root package name */
    private HuaweiApi<Api.ApiOptions.NoOptions> f33549c;

    private HmsInstanceId(Context context) {
        this.f33547a = context.getApplicationContext();
        this.f33548b = new PushPreferences(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f33549c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f33549c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f33549c.setKitSdkVersion(60700300);
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!d.e(this.f33547a)) {
            i.a(this.f33547a).removeKey("subjectId");
            return;
        }
        String string = i.a(this.f33547a).getString("subjectId");
        if (TextUtils.isEmpty(string)) {
            i.a(this.f33547a).saveString("subjectId", str);
            return;
        }
        if (string.contains(str)) {
            return;
        }
        i.a(this.f33547a).saveString("subjectId", string + "," + str);
    }

    private void b() throws ApiException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw ErrorEnum.ERROR_MAIN_THREAD.toApiException();
        }
    }

    public static HmsInstanceId getInstance(Context context) {
        Preconditions.checkNotNull(context);
        o.c(context);
        return new HmsInstanceId(context);
    }

    public void deleteAAID() throws ApiException {
        b();
        try {
            if (this.f33548b.containsKey("aaid")) {
                this.f33548b.removeKey("aaid");
                this.f33548b.removeKey("creationTime");
                if (b.e(this.f33547a)) {
                    if (ProxyCenter.getProxy() != null) {
                        HMSLog.i(TAG, "use proxy delete all token after delete AaId.");
                        ProxyCenter.getProxy().deleteAllToken(this.f33547a);
                        return;
                    }
                    DeleteTokenReq b7 = b.b(this.f33547a);
                    b7.setDeleteType(1);
                    b7.setMultiSender(false);
                    a(b7, 1);
                    BaseUtils.deleteAllTokenCache(this.f33547a);
                }
            }
        } catch (ApiException e10) {
            throw e10;
        } catch (Exception unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public void deleteToken(String str, String str2) throws ApiException {
        b();
        a();
        DeleteTokenReq a2 = b.a(this.f33547a, str, str2);
        a2.setMultiSender(false);
        a(a2, 1);
    }

    public c getAAID() {
        try {
            return f.b(new a(this.f33547a.getApplicationContext()));
        } catch (Exception unused) {
            Af.d dVar = new Af.d();
            ApiException apiException = ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
            synchronized (dVar.f818a) {
                try {
                    if (!dVar.f819b) {
                        dVar.f819b = true;
                        dVar.f821d = apiException;
                        dVar.f818a.notifyAll();
                        dVar.e();
                    }
                    return dVar;
                } finally {
                }
            }
        }
    }

    public long getCreationTime() {
        try {
            if (!this.f33548b.containsKey("creationTime")) {
                getAAID();
            }
            return this.f33548b.getLong("creationTime");
        } catch (Exception unused) {
            return 0L;
        }
    }

    public String getId() {
        return b.c(this.f33547a);
    }

    @Deprecated
    public String getToken() {
        try {
            return getToken(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public String getToken(String str, String str2) throws ApiException {
        b();
        a();
        TokenReq b7 = b.b(this.f33547a, null, str2);
        b7.setAaid(getId());
        b7.setMultiSender(false);
        i.a(this.f33547a).saveString(this.f33547a.getPackageName(), "1");
        return a(b7, 1);
    }

    public void deleteToken(String str) throws ApiException {
        b();
        a();
        if (!TextUtils.isEmpty(str)) {
            String d7 = b.d(this.f33547a);
            if (!TextUtils.isEmpty(d7)) {
                if (str.equals(d7)) {
                    deleteToken(null, null);
                    return;
                }
                DeleteTokenReq a2 = b.a(this.f33547a, str);
                a2.setMultiSender(true);
                a(a2, 2);
                return;
            }
            throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public String getToken(String str) throws ApiException {
        b();
        a();
        if (!TextUtils.isEmpty(str)) {
            String d7 = b.d(this.f33547a);
            if (!TextUtils.isEmpty(d7)) {
                if (str.equals(d7)) {
                    return getToken(null, null);
                }
                TokenReq b7 = b.b(this.f33547a, str);
                b7.setAaid(getId());
                b7.setMultiSender(true);
                return a(b7, 2);
            }
            throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    private String a(TokenReq tokenReq, int i10) throws ApiException {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
            ProxyCenter.getProxy().getToken(this.f33547a, tokenReq.getSubjectId(), null);
            return null;
        }
        a(tokenReq.getSubjectId());
        String a2 = h.a(this.f33547a, "push.gettoken");
        try {
            HMSLog.d(TAG, "getToken req :" + tokenReq.toString());
            com.huawei.hms.opendevice.f fVar = new com.huawei.hms.opendevice.f("push.gettoken", tokenReq, this.f33547a, a2);
            fVar.setApiLevel(i10);
            return ((TokenResult) f.a(this.f33549c.doWrite(fVar))).getToken();
        } catch (Exception e10) {
            if (e10.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e10.getCause();
                h.a(this.f33547a, "push.gettoken", a2, apiException.getStatusCode());
                throw apiException;
            }
            Context context = this.f33547a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            h.a(context, "push.gettoken", a2, errorEnum);
            throw errorEnum.toApiException();
        }
    }

    private void a(DeleteTokenReq deleteTokenReq, int i10) throws ApiException {
        String subjectId = deleteTokenReq.getSubjectId();
        if (ProxyCenter.getProxy() != null) {
            HMSLog.i(TAG, "use proxy delete token");
            ProxyCenter.getProxy().deleteToken(this.f33547a, subjectId, null);
            return;
        }
        String a2 = h.a(this.f33547a, "push.deletetoken");
        try {
            String b7 = i.a(this.f33547a).b(subjectId);
            if (!deleteTokenReq.isMultiSender() || (!TextUtils.isEmpty(b7) && !b7.equals(i.a(this.f33547a).b(null)))) {
                deleteTokenReq.setToken(b7);
                e eVar = new e("push.deletetoken", deleteTokenReq, a2);
                eVar.setApiLevel(i10);
                f.a(this.f33549c.doWrite(eVar));
                i.a(this.f33547a).c(subjectId);
                return;
            }
            i.a(this.f33547a).removeKey(subjectId);
            HMSLog.i(TAG, "The local subject token is null");
        } catch (Exception e10) {
            if (e10.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e10.getCause();
                h.a(this.f33547a, "push.deletetoken", a2, apiException.getStatusCode());
                throw apiException;
            }
            Context context = this.f33547a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            h.a(context, "push.deletetoken", a2, errorEnum);
            throw errorEnum.toApiException();
        }
    }

    private void a() throws ApiException {
        if (BaseUtils.getProxyInit(this.f33547a) && ProxyCenter.getProxy() == null && !BaseUtils.isMainProc(this.f33547a)) {
            HMSLog.e(TAG, "Operations in child processes are not supported.");
            throw ErrorEnum.ERROR_OPER_IN_CHILD_PROCESS.toApiException();
        }
    }
}
