package io.sentry.protocol.profiling;

import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class c implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49403a;

    /* renamed from: b, reason: collision with root package name */
    public int f49404b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f49405c;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49403a != null) {
            objectWriter.q("name").I(iLogger, this.f49403a);
        }
        objectWriter.q(RemoteMessageConst.Notification.PRIORITY).I(iLogger, Integer.valueOf(this.f49404b));
        HashMap hashMap = this.f49405c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49405c.get(str));
            }
        }
        objectWriter.F();
    }
}
