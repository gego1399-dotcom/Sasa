package io.sentry.rrweb;

import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.rrweb.RRWebEvent;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class l extends RRWebEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49492a;

    /* renamed from: b, reason: collision with root package name */
    public int f49493b;

    /* renamed from: c, reason: collision with root package name */
    public int f49494c;

    /* renamed from: d, reason: collision with root package name */
    public HashMap f49495d;

    public l() {
        super(RRWebEventType.Meta);
        this.f49492a = "";
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f49493b == lVar.f49493b && this.f49494c == lVar.f49494c && io.sentry.util.a.g(this.f49492a, lVar.f49492a);
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f49492a, Integer.valueOf(this.f49493b), Integer.valueOf(this.f49494c)});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        objectWriter.D();
        objectWriter.q("href").u(this.f49492a);
        objectWriter.q(Param.HEIGHT).e(this.f49493b);
        objectWriter.q(Param.WIDTH).e(this.f49494c);
        HashMap hashMap = this.f49495d;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49495d.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
        objectWriter.F();
    }
}
