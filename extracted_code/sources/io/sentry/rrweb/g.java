package io.sentry.rrweb;

import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class g extends d implements P {

    /* renamed from: b, reason: collision with root package name */
    public f f49475b;

    /* renamed from: c, reason: collision with root package name */
    public int f49476c;

    /* renamed from: d, reason: collision with root package name */
    public float f49477d;

    /* renamed from: e, reason: collision with root package name */
    public float f49478e;

    /* renamed from: f, reason: collision with root package name */
    public int f49479f;

    /* renamed from: g, reason: collision with root package name */
    public int f49480g;

    /* renamed from: h, reason: collision with root package name */
    public HashMap f49481h;

    /* renamed from: i, reason: collision with root package name */
    public HashMap f49482i;

    public g() {
        super(c.MouseInteraction);
        this.f49479f = 2;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        objectWriter.D();
        kotlin.jvm.internal.k.V(this, objectWriter, iLogger);
        objectWriter.q("type").I(iLogger, this.f49475b);
        objectWriter.q(User.JsonKeys.ID).e(this.f49476c);
        objectWriter.q(Param.f34045X).g(this.f49477d);
        objectWriter.q(Param.f34046Y).g(this.f49478e);
        objectWriter.q("pointerType").e(this.f49479f);
        objectWriter.q("pointerId").e(this.f49480g);
        HashMap hashMap = this.f49482i;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49482i.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
        HashMap hashMap2 = this.f49481h;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                Object obj2 = this.f49481h.get(str2);
                objectWriter.q(str2);
                objectWriter.I(iLogger, obj2);
            }
        }
        objectWriter.F();
    }
}
