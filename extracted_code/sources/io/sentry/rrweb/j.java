package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends d implements P {

    /* renamed from: b, reason: collision with root package name */
    public int f49488b;

    /* renamed from: c, reason: collision with root package name */
    public List f49489c;

    /* renamed from: d, reason: collision with root package name */
    public HashMap f49490d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f49491e;

    public j() {
        super(c.TouchMove);
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        objectWriter.D();
        kotlin.jvm.internal.k.V(this, objectWriter, iLogger);
        List list = this.f49489c;
        if (list != null && !list.isEmpty()) {
            objectWriter.q("positions").I(iLogger, this.f49489c);
        }
        objectWriter.q("pointerId").e(this.f49488b);
        HashMap hashMap = this.f49491e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49491e.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
        HashMap hashMap2 = this.f49490d;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                Object obj2 = this.f49490d.get(str2);
                objectWriter.q(str2);
                objectWriter.I(iLogger, obj2);
            }
        }
        objectWriter.F();
    }
}
