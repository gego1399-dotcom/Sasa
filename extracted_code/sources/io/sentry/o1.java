package io.sentry;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class o1 implements P {

    /* renamed from: a, reason: collision with root package name */
    public final List f49209a;

    /* renamed from: b, reason: collision with root package name */
    public HashMap f49210b;

    public o1(List list) {
        this.f49209a = list;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("items").I(iLogger, this.f49209a);
        HashMap hashMap = this.f49210b;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49210b.get(str));
            }
        }
        objectWriter.F();
    }
}
