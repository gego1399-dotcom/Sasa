package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2175g0 {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f30209c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final V0 f30210a = new V0();

    /* renamed from: b, reason: collision with root package name */
    public boolean f30211b;

    static {
        new C2175g0(0);
    }

    public C2175g0() {
    }

    public static void b(AbstractC2135c0 abstractC2135c0, EnumC2186h1 enumC2186h1, int i10, Object obj) {
        if (enumC2186h1 == EnumC2186h1.f30228d) {
            abstractC2135c0.q0(i10, 3);
            ((AbstractC2245n0) ((M) obj)).d(abstractC2135c0);
            abstractC2135c0.q0(i10, 4);
            return;
        }
        abstractC2135c0.q0(i10, enumC2186h1.f30232b);
        EnumC2196i1 enumC2196i1 = EnumC2196i1.f30239a;
        switch (enumC2186h1.ordinal()) {
            case 0:
                abstractC2135c0.H0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC2135c0.F0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC2135c0.G0(((Long) obj).longValue());
                break;
            case 3:
                abstractC2135c0.G0(((Long) obj).longValue());
                break;
            case 4:
                abstractC2135c0.D0(((Integer) obj).intValue());
                break;
            case 5:
                abstractC2135c0.H0(((Long) obj).longValue());
                break;
            case 6:
                abstractC2135c0.F0(((Integer) obj).intValue());
                break;
            case 7:
                abstractC2135c0.C0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof V)) {
                    abstractC2135c0.I0((String) obj);
                    break;
                } else {
                    abstractC2135c0.z0((V) obj);
                    break;
                }
            case 9:
                ((AbstractC2245n0) ((M) obj)).d(abstractC2135c0);
                break;
            case 10:
                abstractC2135c0.B0((M) obj);
                break;
            case 11:
                if (!(obj instanceof V)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC2135c0.A0(bArr.length, bArr);
                    break;
                } else {
                    abstractC2135c0.z0((V) obj);
                    break;
                }
            case 12:
                abstractC2135c0.E0(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC2265p0)) {
                    abstractC2135c0.D0(((Integer) obj).intValue());
                    break;
                } else {
                    abstractC2135c0.D0(((InterfaceC2265p0) obj).b());
                    break;
                }
            case 14:
                abstractC2135c0.F0(((Integer) obj).intValue());
                break;
            case 15:
                abstractC2135c0.H0(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC2135c0.E0((intValue >> 31) ^ (intValue + intValue));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                abstractC2135c0.G0((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    public final void a() {
        if (this.f30211b) {
            return;
        }
        V0 v02 = this.f30210a;
        int i10 = v02.f30014b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = v02.a(i11).f30037b;
            if (obj instanceof AbstractC2245n0) {
                ((AbstractC2245n0) obj).h();
            }
        }
        Iterator it = v02.b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC2245n0) {
                ((AbstractC2245n0) value).h();
            }
        }
        if (!v02.f30016d) {
            if (v02.f30014b > 0) {
                v02.a(0).f30036a.getClass();
                throw new ClassCastException();
            }
            Iterator it2 = v02.b().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!v02.f30016d) {
            v02.f30015c = v02.f30015c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(v02.f30015c);
            v02.f30018f = v02.f30018f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(v02.f30018f);
            v02.f30016d = true;
        }
        this.f30211b = true;
    }

    public final Object clone() {
        C2175g0 c2175g0 = new C2175g0();
        V0 v02 = this.f30210a;
        if (v02.f30014b > 0) {
            v02.a(0).f30036a.getClass();
            throw new ClassCastException();
        }
        Iterator it = v02.b().iterator();
        if (!it.hasNext()) {
            return c2175g0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2175g0) {
            return this.f30210a.equals(((C2175g0) obj).f30210a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30210a.hashCode();
    }

    public C2175g0(int i10) {
        a();
        a();
    }
}
