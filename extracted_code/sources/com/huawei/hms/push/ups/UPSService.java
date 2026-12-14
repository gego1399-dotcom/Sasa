package com.huawei.hms.push.ups;

import Af.d;
import android.content.Context;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.HmsMessaging;
import com.huawei.hms.push.c;
import com.huawei.hms.push.ups.entity.CodeResult;
import com.huawei.hms.push.ups.entity.TokenResult;
import com.huawei.hms.push.ups.entity.UPSRegisterCallBack;
import com.huawei.hms.push.ups.entity.UPSTurnCallBack;
import com.huawei.hms.push.ups.entity.UPSUnRegisterCallBack;
import com.huawei.hms.support.log.HMSLog;
import zf.b;
import zf.e;

/* loaded from: classes4.dex */
public final class UPSService {
    private UPSService() {
    }

    public static void registerToken(Context context, String str, String str2, String str3, UPSRegisterCallBack uPSRegisterCallBack) {
        HMSLog.i("UPSService", "invoke registerToken");
        Preconditions.checkNotNull(uPSRegisterCallBack);
        if (!c.b()) {
            uPSRegisterCallBack.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
            return;
        }
        try {
            uPSRegisterCallBack.onResult(new TokenResult(HmsInstanceId.getInstance(context).getToken(str, null)));
        } catch (ApiException e10) {
            uPSRegisterCallBack.onResult(new TokenResult(e10.getStatusCode(), e10.getMessage()));
        }
    }

    public static void turnOffPush(Context context, final UPSTurnCallBack uPSTurnCallBack) {
        HMSLog.i("UPSService", "invoke turnOffPush");
        Preconditions.checkNotNull(uPSTurnCallBack);
        if (!c.b()) {
            uPSTurnCallBack.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
            return;
        }
        zf.c turnOffPush = HmsMessaging.getInstance(context).turnOffPush();
        b bVar = new b() { // from class: com.huawei.hms.push.ups.UPSService.2
            @Override // zf.b
            public void onComplete(zf.c cVar) {
                if (cVar.c()) {
                    UPSTurnCallBack.this.onResult(new CodeResult());
                } else {
                    ApiException apiException = (ApiException) cVar.a();
                    UPSTurnCallBack.this.onResult(new CodeResult(apiException.getStatusCode(), apiException.getMessage()));
                }
            }
        };
        d dVar = (d) turnOffPush;
        dVar.getClass();
        dVar.d(new Af.c(e.f59182c.f59184b, bVar));
    }

    public static void turnOnPush(Context context, final UPSTurnCallBack uPSTurnCallBack) {
        HMSLog.i("UPSService", "invoke turnOnPush");
        Preconditions.checkNotNull(uPSTurnCallBack);
        if (!c.b()) {
            uPSTurnCallBack.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
            return;
        }
        zf.c turnOnPush = HmsMessaging.getInstance(context).turnOnPush();
        b bVar = new b() { // from class: com.huawei.hms.push.ups.UPSService.1
            @Override // zf.b
            public void onComplete(zf.c cVar) {
                if (cVar.c()) {
                    UPSTurnCallBack.this.onResult(new CodeResult());
                } else {
                    ApiException apiException = (ApiException) cVar.a();
                    UPSTurnCallBack.this.onResult(new CodeResult(apiException.getStatusCode(), apiException.getMessage()));
                }
            }
        };
        d dVar = (d) turnOnPush;
        dVar.getClass();
        dVar.d(new Af.c(e.f59182c.f59184b, bVar));
    }

    public static void unRegisterToken(Context context, UPSUnRegisterCallBack uPSUnRegisterCallBack) {
        HMSLog.i("UPSService", "invoke unRegisterToken");
        Preconditions.checkNotNull(uPSUnRegisterCallBack);
        if (!c.b()) {
            uPSUnRegisterCallBack.onResult(new TokenResult(ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.getExternalCode()));
            return;
        }
        try {
            HmsInstanceId.getInstance(context).deleteToken(null, null);
            uPSUnRegisterCallBack.onResult(new TokenResult());
        } catch (ApiException e10) {
            uPSUnRegisterCallBack.onResult(new TokenResult(e10.getStatusCode(), e10.getMessage()));
        }
    }
}
