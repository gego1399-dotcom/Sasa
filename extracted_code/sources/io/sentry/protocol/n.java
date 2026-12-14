package io.sentry.protocol;

import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class n implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49385a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f49386b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f49387c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f49388d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f49389e;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49385a != null) {
            objectWriter.q(HianalyticsBaseData.SDK_NAME).u(this.f49385a);
        }
        if (this.f49386b != null) {
            objectWriter.q("version_major").C(this.f49386b);
        }
        if (this.f49387c != null) {
            objectWriter.q("version_minor").C(this.f49387c);
        }
        if (this.f49388d != null) {
            objectWriter.q("version_patchlevel").C(this.f49388d);
        }
        HashMap hashMap = this.f49389e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49389e.get(str));
            }
        }
        objectWriter.F();
    }
}
