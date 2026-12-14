package io.sentry.rrweb;

import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.protocol.User;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class i implements P {

    /* renamed from: a, reason: collision with root package name */
    public int f49483a;

    /* renamed from: b, reason: collision with root package name */
    public float f49484b;

    /* renamed from: c, reason: collision with root package name */
    public float f49485c;

    /* renamed from: d, reason: collision with root package name */
    public long f49486d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f49487e;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q(User.JsonKeys.ID).e(this.f49483a);
        objectWriter.q(Param.f34045X).g(this.f49484b);
        objectWriter.q(Param.f34046Y).g(this.f49485c);
        objectWriter.q("timeOffset").e(this.f49486d);
        HashMap hashMap = this.f49487e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49487e.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }
}
