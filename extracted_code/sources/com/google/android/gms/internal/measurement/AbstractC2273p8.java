package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2273p8 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2253n8 f30363d = new C2253n8();

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2273p8 f30364a;

    /* renamed from: b, reason: collision with root package name */
    public final y.U f30365b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f30366c = false;

    public /* synthetic */ AbstractC2273p8(AbstractC2273p8 abstractC2273p8, y.U u) {
        if (abstractC2273p8 != null) {
            P4.y.k(abstractC2273p8.f30366c);
        }
        this.f30364a = abstractC2273p8;
        this.f30365b = u;
    }

    public static AbstractC2273p8 a(AbstractC2273p8 abstractC2273p8, AbstractC2273p8 abstractC2273p82) {
        abstractC2273p8.getClass();
        AbstractC2273p8 abstractC2273p83 = C2263o8.f30343e;
        if (abstractC2273p8 == abstractC2273p83) {
            return abstractC2273p82;
        }
        abstractC2273p82.getClass();
        if (abstractC2273p82 == abstractC2273p83) {
            return abstractC2273p8;
        }
        hd.S<AbstractC2273p8> z5 = hd.S.z(2, abstractC2273p8, abstractC2273p82);
        if (z5.isEmpty()) {
            return abstractC2273p83;
        }
        if (z5.size() == 1) {
            return (AbstractC2273p8) z5.iterator().next();
        }
        int i10 = 0;
        for (AbstractC2273p8 abstractC2273p84 : z5) {
            do {
                i10 += abstractC2273p84.f30365b.f57902c;
                abstractC2273p84 = abstractC2273p84.f30364a;
            } while (abstractC2273p84 != null);
        }
        if (i10 == 0) {
            return C2263o8.f30343e;
        }
        y.U u = new y.U(i10);
        for (AbstractC2273p8 abstractC2273p85 : z5) {
            do {
                int i11 = 0;
                while (true) {
                    y.U u6 = abstractC2273p85.f30365b;
                    if (i11 >= u6.f57902c) {
                        break;
                    }
                    P4.y.i("Duplicate bindings: %s", u6.f(i11), u.put((C2253n8) u6.f(i11), u6.j(i11)) == null);
                    i11++;
                }
                abstractC2273p85 = abstractC2273p85.f30364a;
            } while (abstractC2273p85 != null);
        }
        return new C2263o8(null, u).b();
    }

    public final AbstractC2273p8 b() {
        if (this.f30366c) {
            throw new IllegalStateException("Already frozen");
        }
        this.f30366c = true;
        AbstractC2273p8 abstractC2273p8 = this.f30364a;
        return (abstractC2273p8 == null || !this.f30365b.isEmpty()) ? this : abstractC2273p8;
    }

    public final boolean c() {
        if (this.f30365b.containsKey(f30363d)) {
            return true;
        }
        AbstractC2273p8 abstractC2273p8 = this.f30364a;
        return abstractC2273p8 != null && abstractC2273p8.c();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanExtras<");
        for (AbstractC2273p8 abstractC2273p8 = this; abstractC2273p8 != null; abstractC2273p8 = abstractC2273p8.f30364a) {
            for (int i10 = 0; i10 < abstractC2273p8.f30365b.f57902c; i10++) {
                sb2.append("[");
                sb2.append(this.f30365b.j(i10));
                sb2.append("], ");
            }
        }
        sb2.append(">");
        return sb2.toString();
    }
}
