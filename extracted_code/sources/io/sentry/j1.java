package io.sentry;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class j1 implements P {

    /* renamed from: a, reason: collision with root package name */
    public final List f49176a;

    /* renamed from: b, reason: collision with root package name */
    public HashMap f49177b;

    public j1(List list) {
        this.f49176a = list;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("items").I(iLogger, this.f49176a);
        HashMap hashMap = this.f49177b;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49177b.get(str));
            }
        }
        objectWriter.F();
    }
}
