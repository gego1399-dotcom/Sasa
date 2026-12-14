package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class z implements P {

    /* renamed from: a, reason: collision with root package name */
    public final String f49457a;

    /* renamed from: b, reason: collision with root package name */
    public final List f49458b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f49459c;

    public z(String str, List list) {
        this.f49457a = str;
        this.f49458b = list;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        String str = this.f49457a;
        if (str != null) {
            objectWriter.q("rendering_system").u(str);
        }
        List list = this.f49458b;
        if (list != null) {
            objectWriter.q("windows").I(iLogger, list);
        }
        HashMap hashMap = this.f49459c;
        if (hashMap != null) {
            for (String str2 : hashMap.keySet()) {
                objectWriter.q(str2).I(iLogger, this.f49459c.get(str2));
            }
        }
        objectWriter.F();
    }
}
