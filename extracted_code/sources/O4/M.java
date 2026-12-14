package O4;

import Ad.X;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public Serializable f11087a;

    /* renamed from: b, reason: collision with root package name */
    public Object f11088b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11089c;

    public M(Class cls) {
        UUID randomUUID = UUID.randomUUID();
        Intrinsics.c(randomUUID, "randomUUID(...)");
        this.f11087a = randomUUID;
        String uuid = ((UUID) this.f11087a).toString();
        Intrinsics.c(uuid, "toString(...)");
        this.f11088b = new W4.o(uuid, (J) null, cls.getName(), (String) null, (C0641h) null, (C0641h) null, 0L, 0L, 0L, (C0638e) null, 0, (EnumC0634a) null, 0L, 0L, 0L, 0L, false, (H) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
        this.f11089c = kotlin.collections.G.p(cls.getName());
    }

    public N a() {
        N b7 = b();
        C0638e c0638e = ((W4.o) this.f11088b).f17592j;
        boolean z5 = c0638e.b() || c0638e.f11120e || c0638e.f11118c || c0638e.f11119d;
        W4.o oVar = (W4.o) this.f11088b;
        if (oVar.f17597q) {
            if (z5) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (oVar.f17589g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        String str = oVar.f17603x;
        if (str == null) {
            List Q12 = StringsKt.Q1(oVar.f17585c, new String[]{"."}, 0, 6);
            String str2 = Q12.size() == 1 ? (String) Q12.get(0) : (String) CollectionsKt.V(Q12);
            if (str2.length() > 127) {
                str2 = StringsKt.d2(127, str2);
            }
            oVar.f17603x = str2;
        } else if (str.length() > 127) {
            ((W4.o) this.f11088b).f17603x = StringsKt.d2(127, str);
        }
        UUID randomUUID = UUID.randomUUID();
        Intrinsics.c(randomUUID, "randomUUID(...)");
        this.f11087a = randomUUID;
        String uuid = randomUUID.toString();
        Intrinsics.c(uuid, "toString(...)");
        W4.o other = (W4.o) this.f11088b;
        Intrinsics.d(other, "other");
        this.f11088b = new W4.o(uuid, other.f17584b, other.f17585c, other.f17586d, new C0641h(other.f17587e), new C0641h(other.f17588f), other.f17589g, other.f17590h, other.f17591i, new C0638e(other.f17592j), other.f17593k, other.f17594l, other.m, other.n, other.f17595o, other.f17596p, other.f17597q, other.f17598r, other.f17599s, other.u, other.f17601v, other.f17602w, other.f17603x, other.f17604y, 524288);
        return b7;
    }

    public abstract N b();

    public int c() {
        return 1;
    }

    public abstract String d();

    public Object e(AbstractC2606a abstractC2606a, Class cls) {
        vd.k kVar = (vd.k) ((Map) this.f11088b).get(cls);
        if (kVar != null) {
            return kVar.a(abstractC2606a);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract ji.y f();

    public abstract X g();

    public abstract AbstractC2606a h(AbstractC2615j abstractC2615j);

    public abstract void i(AbstractC2606a abstractC2606a);

    public M(Class cls, vd.k... kVarArr) {
        this.f11087a = cls;
        HashMap hashMap = new HashMap();
        for (vd.k kVar : kVarArr) {
            Class cls2 = kVar.f56805a;
            if (!hashMap.containsKey(cls2)) {
                hashMap.put(cls2, kVar);
            } else {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
            }
        }
        if (kVarArr.length > 0) {
            this.f11089c = kVarArr[0].f56805a;
        } else {
            this.f11089c = Void.class;
        }
        this.f11088b = Collections.unmodifiableMap(hashMap);
    }
}
