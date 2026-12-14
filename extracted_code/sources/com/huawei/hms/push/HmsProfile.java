package com.huawei.hms.push;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.ProfileTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.ProfileReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import vf.AbstractC5060a;
import wf.C5111c;

/* loaded from: classes4.dex */
public class HmsProfile {
    public static final int CUSTOM_PROFILE = 2;
    public static final int HUAWEI_PROFILE = 1;

    /* renamed from: c, reason: collision with root package name */
    private static final String f34837c = "HmsProfile";

    /* renamed from: a, reason: collision with root package name */
    private Context f34838a;

    /* renamed from: b, reason: collision with root package name */
    private HuaweiApi<Api.ApiOptions.NoOptions> f34839b;

    private HmsProfile(Context context) {
        this.f34838a = null;
        Preconditions.checkNotNull(context);
        this.f34838a = context;
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f34839b = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f34839b = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f34839b.setKitSdkVersion(60700300);
    }

    private zf.c a(int i10, String str, int i11, String str2) {
        if (!isSupportProfile()) {
            Af.d dVar = new Af.d();
            ApiException apiException = ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.toApiException();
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
            return dVar;
        }
        if (!TextUtils.isEmpty(str)) {
            String a2 = a(this.f34838a);
            if (TextUtils.isEmpty(a2)) {
                HMSLog.i(f34837c, "agc connect services config missing project id.");
                Af.d dVar2 = new Af.d();
                ApiException apiException2 = ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
                synchronized (dVar2.f818a) {
                    try {
                        if (!dVar2.f819b) {
                            dVar2.f819b = true;
                            dVar2.f821d = apiException2;
                            dVar2.f818a.notifyAll();
                            dVar2.e();
                        }
                    } finally {
                    }
                }
                return dVar2;
            }
            if (str.equals(a2)) {
                str = "";
            }
        }
        ProfileReq profileReq = new ProfileReq();
        if (i10 == 0) {
            profileReq.setOperation(0);
            profileReq.setType(i11);
        } else {
            profileReq.setOperation(1);
        }
        String reportEntry = PushBiUtil.reportEntry(this.f34838a, PushNaming.PUSH_PROFILE);
        try {
            profileReq.setSubjectId(str);
            profileReq.setProfileId(Cf.a.b(str2));
            profileReq.setPkgName(this.f34838a.getPackageName());
            return this.f34839b.doWrite(new ProfileTask(PushNaming.PUSH_PROFILE, JsonUtil.createJsonString(profileReq), reportEntry));
        } catch (Exception e10) {
            if (e10.getCause() instanceof ApiException) {
                Af.d dVar3 = new Af.d();
                ApiException apiException3 = (ApiException) e10.getCause();
                synchronized (dVar3.f818a) {
                    try {
                        if (!dVar3.f819b) {
                            dVar3.f819b = true;
                            dVar3.f821d = apiException3;
                            dVar3.f818a.notifyAll();
                            dVar3.e();
                        }
                        PushBiUtil.reportExit(this.f34838a, PushNaming.PUSH_PROFILE, reportEntry, apiException3.getStatusCode());
                        return dVar3;
                    } finally {
                    }
                }
            }
            Af.d dVar4 = new Af.d();
            Context context = this.f34838a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            PushBiUtil.reportExit(context, PushNaming.PUSH_PROFILE, reportEntry, errorEnum);
            ApiException apiException4 = errorEnum.toApiException();
            synchronized (dVar4.f818a) {
                try {
                    if (!dVar4.f819b) {
                        dVar4.f819b = true;
                        dVar4.f821d = apiException4;
                        dVar4.f818a.notifyAll();
                        dVar4.e();
                    }
                    return dVar4;
                } finally {
                }
            }
        }
    }

    private boolean b(Context context) {
        return c.b(context) >= 110001400;
    }

    public static HmsProfile getInstance(Context context) {
        return new HmsProfile(context);
    }

    public zf.c addProfile(int i10, String str) {
        return addProfile("", i10, str);
    }

    public zf.c deleteProfile(String str) {
        return deleteProfile("", str);
    }

    public boolean isSupportProfile() {
        if (!c.d(this.f34838a)) {
            return true;
        }
        if (c.c()) {
            HMSLog.i(f34837c, "current EMUI version below 9.1, not support profile operation.");
            return false;
        }
        if (b(this.f34838a)) {
            return true;
        }
        HMSLog.i(f34837c, "current HwPushService.apk version below 11.0.1.400,please upgrade your HwPushService.apk version.");
        return false;
    }

    public zf.c addProfile(String str, int i10, String str2) {
        if (i10 != 1 && i10 != 2) {
            HMSLog.i(f34837c, "add profile type undefined.");
            Af.d dVar = new Af.d();
            ApiException apiException = ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException();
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
            return dVar;
        }
        if (!TextUtils.isEmpty(str2)) {
            return a(0, str, i10, str2);
        }
        HMSLog.i(f34837c, "add profile params is empty.");
        Af.d dVar2 = new Af.d();
        ApiException apiException2 = ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException();
        synchronized (dVar2.f818a) {
            try {
                if (!dVar2.f819b) {
                    dVar2.f819b = true;
                    dVar2.f821d = apiException2;
                    dVar2.f818a.notifyAll();
                    dVar2.e();
                }
            } finally {
            }
        }
        return dVar2;
    }

    public zf.c deleteProfile(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return a(1, str, -1, str2);
        }
        HMSLog.e(f34837c, "del profile params is empty.");
        Af.d dVar = new Af.d();
        ApiException apiException = ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException();
        synchronized (dVar.f818a) {
            try {
                if (!dVar.f819b) {
                    dVar.f819b = true;
                    dVar.f821d = apiException;
                    dVar.f818a.notifyAll();
                    dVar.e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    private static String a(Context context) {
        return ((C5111c) AbstractC5060a.c(context)).getString("client/project_id", null);
    }
}
