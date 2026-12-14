package hi;

import java.util.ArrayList;

/* renamed from: hi.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3608h {

    /* renamed from: a, reason: collision with root package name */
    public Long f46405a;

    /* renamed from: b, reason: collision with root package name */
    public Double f46406b;

    public static C3608h a(ArrayList arrayList) {
        Long valueOf;
        C3608h c3608h = new C3608h();
        Object obj = arrayList.get(0);
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        c3608h.f46405a = valueOf;
        Double d7 = (Double) arrayList.get(1);
        if (d7 == null) {
            throw new IllegalStateException("Nonnull field \"speed\" is null.");
        }
        c3608h.f46406b = d7;
        return c3608h;
    }

    public final Double b() {
        return this.f46406b;
    }

    public final Long c() {
        return this.f46405a;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f46405a);
        arrayList.add(this.f46406b);
        return arrayList;
    }
}
