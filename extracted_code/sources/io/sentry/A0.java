package io.sentry;

import com.huawei.hms.android.SystemUtils;
import io.sentry.protocol.User;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class A0 implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f47736a;

    /* renamed from: b, reason: collision with root package name */
    public String f47737b;

    /* renamed from: c, reason: collision with root package name */
    public String f47738c;

    /* renamed from: d, reason: collision with root package name */
    public Long f47739d;

    /* renamed from: e, reason: collision with root package name */
    public Long f47740e;

    /* renamed from: f, reason: collision with root package name */
    public Long f47741f;

    /* renamed from: g, reason: collision with root package name */
    public Long f47742g;

    /* renamed from: h, reason: collision with root package name */
    public ConcurrentHashMap f47743h;

    public A0(ITransaction iTransaction, Long l10, Long l11) {
        this.f47736a = iTransaction.g().toString();
        this.f47737b = iTransaction.r().f49704a.toString();
        this.f47738c = iTransaction.getName().isEmpty() ? SystemUtils.UNKNOWN : iTransaction.getName();
        this.f47739d = l10;
        this.f47741f = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A0.class != obj.getClass()) {
            return false;
        }
        A0 a02 = (A0) obj;
        return this.f47736a.equals(a02.f47736a) && this.f47737b.equals(a02.f47737b) && this.f47738c.equals(a02.f47738c) && this.f47739d.equals(a02.f47739d) && this.f47741f.equals(a02.f47741f) && io.sentry.util.a.g(this.f47742g, a02.f47742g) && io.sentry.util.a.g(this.f47740e, a02.f47740e) && io.sentry.util.a.g(this.f47743h, a02.f47743h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47736a, this.f47737b, this.f47738c, this.f47739d, this.f47740e, this.f47741f, this.f47742g, this.f47743h});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q(User.JsonKeys.ID).I(iLogger, this.f47736a);
        objectWriter.q("trace_id").I(iLogger, this.f47737b);
        objectWriter.q("name").I(iLogger, this.f47738c);
        objectWriter.q("relative_start_ns").I(iLogger, this.f47739d);
        objectWriter.q("relative_end_ns").I(iLogger, this.f47740e);
        objectWriter.q("relative_cpu_start_ms").I(iLogger, this.f47741f);
        objectWriter.q("relative_cpu_end_ms").I(iLogger, this.f47742g);
        ConcurrentHashMap concurrentHashMap = this.f47743h;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                Rh.C.z(this.f47743h, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
