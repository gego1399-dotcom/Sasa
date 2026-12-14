package io.sentry.protocol;

import com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.CopyAndPayFragment;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.protocol.User;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import v.AbstractC5009a;

/* loaded from: classes.dex */
public final class f implements P {

    /* renamed from: A, reason: collision with root package name */
    public String f49313A;

    /* renamed from: B, reason: collision with root package name */
    public String f49314B;

    /* renamed from: C, reason: collision with root package name */
    public String f49315C;

    /* renamed from: D, reason: collision with root package name */
    public Float f49316D;

    /* renamed from: E, reason: collision with root package name */
    public Integer f49317E;

    /* renamed from: F, reason: collision with root package name */
    public Double f49318F;

    /* renamed from: G, reason: collision with root package name */
    public String f49319G;

    /* renamed from: H, reason: collision with root package name */
    public String f49320H;

    /* renamed from: I, reason: collision with root package name */
    public ConcurrentHashMap f49321I;

    /* renamed from: a, reason: collision with root package name */
    public String f49322a;

    /* renamed from: b, reason: collision with root package name */
    public String f49323b;

    /* renamed from: c, reason: collision with root package name */
    public String f49324c;

    /* renamed from: d, reason: collision with root package name */
    public String f49325d;

    /* renamed from: e, reason: collision with root package name */
    public String f49326e;

    /* renamed from: f, reason: collision with root package name */
    public String f49327f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f49328g;

    /* renamed from: h, reason: collision with root package name */
    public Float f49329h;

    /* renamed from: i, reason: collision with root package name */
    public Boolean f49330i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f49331j;

    /* renamed from: k, reason: collision with root package name */
    public e f49332k;

    /* renamed from: l, reason: collision with root package name */
    public Boolean f49333l;
    public Long m;
    public Long n;

    /* renamed from: o, reason: collision with root package name */
    public Long f49334o;

    /* renamed from: p, reason: collision with root package name */
    public Boolean f49335p;

    /* renamed from: q, reason: collision with root package name */
    public Long f49336q;

    /* renamed from: r, reason: collision with root package name */
    public Long f49337r;

    /* renamed from: s, reason: collision with root package name */
    public Long f49338s;

    /* renamed from: t, reason: collision with root package name */
    public Long f49339t;
    public Integer u;

    /* renamed from: v, reason: collision with root package name */
    public Integer f49340v;

    /* renamed from: w, reason: collision with root package name */
    public Float f49341w;

    /* renamed from: x, reason: collision with root package name */
    public Integer f49342x;

    /* renamed from: y, reason: collision with root package name */
    public Date f49343y;

    /* renamed from: z, reason: collision with root package name */
    public TimeZone f49344z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (io.sentry.util.a.g(this.f49322a, fVar.f49322a) && io.sentry.util.a.g(this.f49323b, fVar.f49323b) && io.sentry.util.a.g(this.f49324c, fVar.f49324c) && io.sentry.util.a.g(this.f49325d, fVar.f49325d) && io.sentry.util.a.g(this.f49326e, fVar.f49326e) && io.sentry.util.a.g(this.f49327f, fVar.f49327f) && Arrays.equals(this.f49328g, fVar.f49328g) && io.sentry.util.a.g(this.f49329h, fVar.f49329h) && io.sentry.util.a.g(this.f49330i, fVar.f49330i) && io.sentry.util.a.g(this.f49331j, fVar.f49331j) && this.f49332k == fVar.f49332k && io.sentry.util.a.g(this.f49333l, fVar.f49333l) && io.sentry.util.a.g(this.m, fVar.m) && io.sentry.util.a.g(this.n, fVar.n) && io.sentry.util.a.g(this.f49334o, fVar.f49334o) && io.sentry.util.a.g(this.f49335p, fVar.f49335p) && io.sentry.util.a.g(this.f49336q, fVar.f49336q) && io.sentry.util.a.g(this.f49337r, fVar.f49337r) && io.sentry.util.a.g(this.f49338s, fVar.f49338s) && io.sentry.util.a.g(this.f49339t, fVar.f49339t) && io.sentry.util.a.g(this.u, fVar.u) && io.sentry.util.a.g(this.f49340v, fVar.f49340v) && io.sentry.util.a.g(this.f49341w, fVar.f49341w) && io.sentry.util.a.g(this.f49342x, fVar.f49342x) && io.sentry.util.a.g(this.f49343y, fVar.f49343y) && io.sentry.util.a.g(this.f49313A, fVar.f49313A) && io.sentry.util.a.g(this.f49314B, fVar.f49314B) && io.sentry.util.a.g(this.f49315C, fVar.f49315C) && io.sentry.util.a.g(this.f49316D, fVar.f49316D) && io.sentry.util.a.g(this.f49317E, fVar.f49317E) && io.sentry.util.a.g(this.f49318F, fVar.f49318F) && io.sentry.util.a.g(this.f49319G, fVar.f49319G) && io.sentry.util.a.g(this.f49320H, fVar.f49320H)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(new Object[]{this.f49322a, this.f49323b, this.f49324c, this.f49325d, this.f49326e, this.f49327f, this.f49329h, this.f49330i, this.f49331j, this.f49332k, this.f49333l, this.m, this.n, this.f49334o, this.f49335p, this.f49336q, this.f49337r, this.f49338s, this.f49339t, this.u, this.f49340v, this.f49341w, this.f49342x, this.f49343y, this.f49344z, this.f49313A, this.f49314B, this.f49315C, this.f49316D, this.f49317E, this.f49318F, this.f49319G, this.f49320H}) * 31) + Arrays.hashCode(this.f49328g);
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49322a != null) {
            objectWriter.q("name").u(this.f49322a);
        }
        if (this.f49323b != null) {
            objectWriter.q("manufacturer").u(this.f49323b);
        }
        if (this.f49324c != null) {
            objectWriter.q(CopyAndPayFragment.BRAND_KEY).u(this.f49324c);
        }
        if (this.f49325d != null) {
            objectWriter.q("family").u(this.f49325d);
        }
        if (this.f49326e != null) {
            objectWriter.q("model").u(this.f49326e);
        }
        if (this.f49327f != null) {
            objectWriter.q("model_id").u(this.f49327f);
        }
        if (this.f49328g != null) {
            objectWriter.q("archs").I(iLogger, this.f49328g);
        }
        if (this.f49329h != null) {
            objectWriter.q("battery_level").C(this.f49329h);
        }
        if (this.f49330i != null) {
            objectWriter.q("charging").L(this.f49330i);
        }
        if (this.f49331j != null) {
            objectWriter.q(AbstractC5009a.ONLINE_EXTRAS_KEY).L(this.f49331j);
        }
        if (this.f49332k != null) {
            objectWriter.q("orientation").I(iLogger, this.f49332k);
        }
        if (this.f49333l != null) {
            objectWriter.q("simulator").L(this.f49333l);
        }
        if (this.m != null) {
            objectWriter.q("memory_size").C(this.m);
        }
        if (this.n != null) {
            objectWriter.q("free_memory").C(this.n);
        }
        if (this.f49334o != null) {
            objectWriter.q("usable_memory").C(this.f49334o);
        }
        if (this.f49335p != null) {
            objectWriter.q("low_memory").L(this.f49335p);
        }
        if (this.f49336q != null) {
            objectWriter.q("storage_size").C(this.f49336q);
        }
        if (this.f49337r != null) {
            objectWriter.q("free_storage").C(this.f49337r);
        }
        if (this.f49338s != null) {
            objectWriter.q("external_storage_size").C(this.f49338s);
        }
        if (this.f49339t != null) {
            objectWriter.q("external_free_storage").C(this.f49339t);
        }
        if (this.u != null) {
            objectWriter.q("screen_width_pixels").C(this.u);
        }
        if (this.f49340v != null) {
            objectWriter.q("screen_height_pixels").C(this.f49340v);
        }
        if (this.f49341w != null) {
            objectWriter.q("screen_density").C(this.f49341w);
        }
        if (this.f49342x != null) {
            objectWriter.q("screen_dpi").C(this.f49342x);
        }
        if (this.f49343y != null) {
            objectWriter.q("boot_time").I(iLogger, this.f49343y);
        }
        if (this.f49344z != null) {
            objectWriter.q("timezone").I(iLogger, this.f49344z);
        }
        if (this.f49313A != null) {
            objectWriter.q(User.JsonKeys.ID).u(this.f49313A);
        }
        if (this.f49315C != null) {
            objectWriter.q("connection_type").u(this.f49315C);
        }
        if (this.f49316D != null) {
            objectWriter.q("battery_temperature").C(this.f49316D);
        }
        if (this.f49314B != null) {
            objectWriter.q("locale").u(this.f49314B);
        }
        if (this.f49317E != null) {
            objectWriter.q("processor_count").C(this.f49317E);
        }
        if (this.f49318F != null) {
            objectWriter.q("processor_frequency").C(this.f49318F);
        }
        if (this.f49319G != null) {
            objectWriter.q("cpu_description").u(this.f49319G);
        }
        if (this.f49320H != null) {
            objectWriter.q("chipset").u(this.f49320H);
        }
        ConcurrentHashMap concurrentHashMap = this.f49321I;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49321I.get(str));
            }
        }
        objectWriter.F();
    }
}
