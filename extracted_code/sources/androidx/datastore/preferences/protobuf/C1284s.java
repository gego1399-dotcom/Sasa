package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1284s {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f21321c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final c0 f21322a = c0.f();

    /* renamed from: b, reason: collision with root package name */
    public boolean f21323b;

    static {
        new C1284s(0);
    }

    public C1284s() {
    }

    public static void b(C1279m c1279m, v0 v0Var, int i10, Object obj) {
        if (v0Var == v0.f21332d) {
            c1279m.x1(i10, 3);
            ((AbstractC1267a) obj).b(c1279m);
            c1279m.x1(i10, 4);
        }
        c1279m.x1(i10, v0Var.f21336b);
        switch (v0Var.ordinal()) {
            case 0:
                c1279m.r1(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c1279m.p1(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c1279m.B1(((Long) obj).longValue());
                break;
            case 3:
                c1279m.B1(((Long) obj).longValue());
                break;
            case 4:
                c1279m.t1(((Integer) obj).intValue());
                break;
            case 5:
                c1279m.r1(((Long) obj).longValue());
                break;
            case 6:
                c1279m.p1(((Integer) obj).intValue());
                break;
            case 7:
                c1279m.j1(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C1273g)) {
                    c1279m.w1((String) obj);
                    break;
                } else {
                    c1279m.n1((C1273g) obj);
                    break;
                }
            case 9:
                ((AbstractC1267a) obj).b(c1279m);
                break;
            case 10:
                AbstractC1267a abstractC1267a = (AbstractC1267a) obj;
                c1279m.getClass();
                c1279m.z1(((AbstractC1290y) abstractC1267a).a(null));
                abstractC1267a.b(c1279m);
                break;
            case 11:
                if (!(obj instanceof C1273g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c1279m.z1(length);
                    c1279m.k1(bArr, 0, length);
                    break;
                } else {
                    c1279m.n1((C1273g) obj);
                    break;
                }
            case 12:
                c1279m.z1(((Integer) obj).intValue());
                break;
            case 13:
                c1279m.t1(((Integer) obj).intValue());
                break;
            case 14:
                c1279m.p1(((Integer) obj).intValue());
                break;
            case 15:
                c1279m.r1(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c1279m.z1((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c1279m.B1((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f21323b) {
            return;
        }
        c0 c0Var = this.f21322a;
        int size = c0Var.f21260a.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry c2 = c0Var.c(i10);
            if (c2.getValue() instanceof AbstractC1290y) {
                AbstractC1290y abstractC1290y = (AbstractC1290y) c2.getValue();
                abstractC1290y.getClass();
                X x10 = X.f21243c;
                x10.getClass();
                x10.a(abstractC1290y.getClass()).a(abstractC1290y);
                abstractC1290y.h();
            }
        }
        if (!c0Var.f21262c) {
            if (c0Var.f21260a.size() > 0) {
                c0Var.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c0Var.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c0Var.f21262c) {
            c0Var.f21261b = c0Var.f21261b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c0Var.f21261b);
            c0Var.f21264e = c0Var.f21264e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c0Var.f21264e);
            c0Var.f21262c = true;
        }
        this.f21323b = true;
    }

    public final Object clone() {
        C1284s c1284s = new C1284s();
        c0 c0Var = this.f21322a;
        if (c0Var.f21260a.size() > 0) {
            Map.Entry c2 = c0Var.c(0);
            A.B.u(c2.getKey());
            c2.getValue();
            throw null;
        }
        Iterator it = c0Var.d().iterator();
        if (!it.hasNext()) {
            return c1284s;
        }
        Map.Entry entry = (Map.Entry) it.next();
        A.B.u(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1284s) {
            return this.f21322a.equals(((C1284s) obj).f21322a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21322a.hashCode();
    }

    public C1284s(int i10) {
        a();
        a();
    }
}
