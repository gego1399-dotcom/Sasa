package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.support.api.entity.opendevice.HuaweiOpendeviceNaming;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;
import com.huawei.hms.utils.JsonUtil;

/* loaded from: classes4.dex */
public class OpenDeviceClientImpl extends HuaweiApi<OpenDeviceOptions> implements OpenDeviceClient {

    /* renamed from: a, reason: collision with root package name */
    private static final OpenDeviceHmsClientBuilder f34779a = new OpenDeviceHmsClientBuilder();

    /* renamed from: b, reason: collision with root package name */
    private static final Api<OpenDeviceOptions> f34780b = new Api<>(HuaweiApiAvailability.HMS_API_NAME_OD);

    /* renamed from: c, reason: collision with root package name */
    private static OpenDeviceOptions f34781c = new OpenDeviceOptions();

    public OpenDeviceClientImpl(Context context) {
        super(context, f34780b, f34781c, f34779a);
        super.setKitSdkVersion(60700300);
    }

    @Override // com.huawei.hms.opendevice.OpenDeviceClient
    public zf.c getOdid() {
        return doWrite(new OpenDeviceTaskApiCall(HuaweiOpendeviceNaming.GET_ODID, JsonUtil.createJsonString(null), HiAnalyticsClient.reportEntry(getContext(), HuaweiOpendeviceNaming.GET_ODID, 60700300)));
    }
}
