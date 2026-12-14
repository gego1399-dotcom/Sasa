package io.sentry.rrweb;

import Rh.C;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class p extends RRWebEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49505a;

    /* renamed from: b, reason: collision with root package name */
    public int f49506b;

    /* renamed from: c, reason: collision with root package name */
    public long f49507c;

    /* renamed from: d, reason: collision with root package name */
    public long f49508d;

    /* renamed from: e, reason: collision with root package name */
    public String f49509e;

    /* renamed from: f, reason: collision with root package name */
    public String f49510f;

    /* renamed from: g, reason: collision with root package name */
    public int f49511g;

    /* renamed from: h, reason: collision with root package name */
    public int f49512h;

    /* renamed from: i, reason: collision with root package name */
    public int f49513i;

    /* renamed from: j, reason: collision with root package name */
    public String f49514j;

    /* renamed from: k, reason: collision with root package name */
    public int f49515k;

    /* renamed from: l, reason: collision with root package name */
    public int f49516l;
    public int m;
    public HashMap n;

    /* renamed from: o, reason: collision with root package name */
    public ConcurrentHashMap f49517o;

    /* renamed from: p, reason: collision with root package name */
    public ConcurrentHashMap f49518p;

    public p() {
        super(RRWebEventType.Custom);
        this.f49509e = "h264";
        this.f49510f = "mp4";
        this.f49514j = "constant";
        this.f49505a = "video";
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f49506b == pVar.f49506b && this.f49507c == pVar.f49507c && this.f49508d == pVar.f49508d && this.f49511g == pVar.f49511g && this.f49512h == pVar.f49512h && this.f49513i == pVar.f49513i && this.f49515k == pVar.f49515k && this.f49516l == pVar.f49516l && this.m == pVar.m && io.sentry.util.a.g(this.f49505a, pVar.f49505a) && io.sentry.util.a.g(this.f49509e, pVar.f49509e) && io.sentry.util.a.g(this.f49510f, pVar.f49510f) && io.sentry.util.a.g(this.f49514j, pVar.f49514j);
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f49505a, Integer.valueOf(this.f49506b), Long.valueOf(this.f49507c), Long.valueOf(this.f49508d), this.f49509e, this.f49510f, Integer.valueOf(this.f49511g), Integer.valueOf(this.f49512h), Integer.valueOf(this.f49513i), this.f49514j, Integer.valueOf(this.f49515k), Integer.valueOf(this.f49516l), Integer.valueOf(this.m)});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        objectWriter.D();
        objectWriter.q("tag").u(this.f49505a);
        objectWriter.q(RRWebOptionsEvent.JsonKeys.PAYLOAD);
        objectWriter.D();
        objectWriter.q("segmentId").e(this.f49506b);
        objectWriter.q("size").e(this.f49507c);
        objectWriter.q(Param.DURATION).e(this.f49508d);
        objectWriter.q("encoding").u(this.f49509e);
        objectWriter.q("container").u(this.f49510f);
        objectWriter.q(Param.HEIGHT).e(this.f49511g);
        objectWriter.q(Param.WIDTH).e(this.f49512h);
        objectWriter.q("frameCount").e(this.f49513i);
        objectWriter.q("frameRate").e(this.f49515k);
        objectWriter.q("frameRateType").u(this.f49514j);
        objectWriter.q("left").e(this.f49516l);
        objectWriter.q("top").e(this.m);
        ConcurrentHashMap concurrentHashMap = this.f49517o;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49517o, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
        ConcurrentHashMap concurrentHashMap2 = this.f49518p;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                C.z(this.f49518p, str2, objectWriter, str2, iLogger);
            }
        }
        objectWriter.F();
        HashMap hashMap = this.n;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                Object obj = this.n.get(str3);
                objectWriter.q(str3);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }
}
