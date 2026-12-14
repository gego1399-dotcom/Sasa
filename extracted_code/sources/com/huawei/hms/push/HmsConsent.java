package com.huawei.hms.push;

import android.app.Activity;
import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.ConsentTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.EnableConsentReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.utils.JsonUtil;

/* loaded from: classes4.dex */
public class HmsConsent {

    /* renamed from: a, reason: collision with root package name */
    private HuaweiApi<Api.ApiOptions.NoOptions> f34830a;

    /* renamed from: b, reason: collision with root package name */
    private Context f34831b;

    private HmsConsent(Context context) {
        Preconditions.checkNotNull(context);
        this.f34831b = context;
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f34830a = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f34830a = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f34830a.setKitSdkVersion(60700300);
    }

    private zf.c a(boolean z5) {
        zf.d dVar;
        int externalCode;
        String reportEntry = PushBiUtil.reportEntry(this.f34831b, PushNaming.PUSH_CONSENT);
        try {
            if (!c.d(this.f34831b)) {
                throw ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.toApiException();
            }
            EnableConsentReq enableConsentReq = new EnableConsentReq();
            enableConsentReq.setPackageName(this.f34831b.getPackageName());
            enableConsentReq.setEnable(z5);
            return this.f34830a.doWrite(new ConsentTask(PushNaming.PUSH_CONSENT, JsonUtil.createJsonString(enableConsentReq), reportEntry));
        } catch (ApiException e10) {
            zf.d dVar2 = new zf.d();
            dVar2.b(e10);
            externalCode = e10.getStatusCode();
            dVar = dVar2;
            PushBiUtil.reportExit(this.f34831b, PushNaming.PUSH_CONSENT, reportEntry, externalCode);
            return dVar.f59181a;
        } catch (Exception unused) {
            dVar = new zf.d();
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            dVar.b(errorEnum.toApiException());
            externalCode = errorEnum.getExternalCode();
            PushBiUtil.reportExit(this.f34831b, PushNaming.PUSH_CONSENT, reportEntry, externalCode);
            return dVar.f59181a;
        }
    }

    public static HmsConsent getInstance(Context context) {
        return new HmsConsent(context);
    }

    public zf.c consentOff() {
        return a(false);
    }

    public zf.c consentOn() {
        return a(true);
    }
}
