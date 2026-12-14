package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import md.AbstractC4242s;
import md.InterfaceC4249z;
import tc.C4874j;
import tc.C4881q;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public final class V2 implements RemoteCall, InterfaceC4249z, InterfaceC4870f {

    /* renamed from: c, reason: collision with root package name */
    public static volatile V2 f30019c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30020a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f30021b;

    public /* synthetic */ V2(int i10, Object obj) {
        this.f30020a = i10;
        this.f30021b = obj;
    }

    public static V2 n() {
        if (f30019c == null) {
            synchronized (V2.class) {
                try {
                    if (f30019c == null) {
                        f30019c = new V2(0);
                    }
                } finally {
                }
            }
        }
        return f30019c;
    }

    public static V2 o(AbstractC2135c0 abstractC2135c0) {
        V2 v22 = abstractC2135c0.f30165a;
        return v22 != null ? v22 : new V2(abstractC2135c0);
    }

    public void A(int i10, boolean z5) {
        ((AbstractC2135c0) this.f30021b).w0(i10, z5);
    }

    public void B(int i10, String str) {
        ((AbstractC2135c0) this.f30021b).x0(i10, str);
    }

    public void C(int i10, V v10) {
        ((AbstractC2135c0) this.f30021b).y0(i10, v10);
    }

    public void D(int i10, int i11) {
        ((AbstractC2135c0) this.f30021b).s0(i10, i11);
    }

    public void E(int i10, int i11) {
        ((AbstractC2135c0) this.f30021b).s0(i10, (i11 >> 31) ^ (i11 + i11));
    }

    public void F(int i10, long j10) {
        ((AbstractC2135c0) this.f30021b).u0(i10, (j10 >> 63) ^ (j10 + j10));
    }

    public void G(int i10, Object obj, T0 t02) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        M m = (M) obj;
        abstractC2135c0.q0(i10, 2);
        abstractC2135c0.E0(m.b(t02));
        t02.g(m, this);
    }

    public void H(int i10, Object obj, T0 t02) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        abstractC2135c0.q0(i10, 3);
        t02.g((M) obj, this);
        abstractC2135c0.q0(i10, 4);
    }

    public void I(int i10) {
        ((AbstractC2135c0) this.f30021b).q0(i10, 3);
    }

    public void J(int i10) {
        ((AbstractC2135c0) this.f30021b).q0(i10, 4);
    }

    public void K(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof C2255o0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.r0(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2135c0.o0(((Integer) list.get(i13)).intValue());
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.D0(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        if (!z5) {
            while (i11 < c2255o0.f30337c) {
                abstractC2135c0.r0(i10, c2255o0.r(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2255o0.f30337c; i15++) {
            i14 += AbstractC2135c0.o0(c2255o0.r(i15));
        }
        abstractC2135c0.E0(i14);
        while (i11 < c2255o0.f30337c) {
            abstractC2135c0.D0(c2255o0.r(i11));
            i11++;
        }
    }

    public void L(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof C2255o0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.t0(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.F0(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        if (!z5) {
            while (i11 < c2255o0.f30337c) {
                abstractC2135c0.t0(i10, c2255o0.r(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2255o0.f30337c; i15++) {
            c2255o0.r(i15);
            i14 += 4;
        }
        abstractC2135c0.E0(i14);
        while (i11 < c2255o0.f30337c) {
            abstractC2135c0.F0(c2255o0.r(i11));
            i11++;
        }
    }

    public void M(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof D0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.u0(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2135c0.o0(((Long) list.get(i13)).longValue());
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.G0(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        D0 d02 = (D0) list;
        if (!z5) {
            while (i11 < d02.f29620c) {
                abstractC2135c0.u0(i10, d02.n(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < d02.f29620c; i15++) {
            i14 += AbstractC2135c0.o0(d02.n(i15));
        }
        abstractC2135c0.E0(i14);
        while (i11 < d02.f29620c) {
            abstractC2135c0.G0(d02.n(i11));
            i11++;
        }
    }

    public void N(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof D0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.u0(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2135c0.o0(((Long) list.get(i13)).longValue());
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.G0(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        D0 d02 = (D0) list;
        if (!z5) {
            while (i11 < d02.f29620c) {
                abstractC2135c0.u0(i10, d02.n(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < d02.f29620c; i15++) {
            i14 += AbstractC2135c0.o0(d02.n(i15));
        }
        abstractC2135c0.E0(i14);
        while (i11 < d02.f29620c) {
            abstractC2135c0.G0(d02.n(i11));
            i11++;
        }
    }

    public void a(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof D0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.v0(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.H0(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        D0 d02 = (D0) list;
        if (!z5) {
            while (i11 < d02.f29620c) {
                abstractC2135c0.v0(i10, d02.n(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < d02.f29620c; i15++) {
            d02.n(i15);
            i14 += 8;
        }
        abstractC2135c0.E0(i14);
        while (i11 < d02.f29620c) {
            abstractC2135c0.H0(d02.n(i11));
            i11++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        int i10 = this.f30020a;
        Object obj3 = this.f30021b;
        C4874j c4874j = (C4874j) obj2;
        C2260o5 c2260o5 = (C2260o5) obj;
        switch (i10) {
            case 3:
                int i11 = C2230l5.m;
                BinderC2220k5 binderC2220k5 = new BinderC2220k5(c4874j);
                C2250n5 c2250n5 = (C2250n5) c2260o5.getService();
                byte[] a2 = ((N5) obj3).a();
                Parcel I02 = c2250n5.I0();
                R2.c(I02, binderC2220k5);
                I02.writeByteArray(a2);
                c2250n5.L0(31, I02);
                break;
            default:
                C2250n5 c2250n52 = (C2250n5) c2260o5.getService();
                BinderC2180g5 binderC2180g5 = new BinderC2180g5((C2230l5) obj3, c4874j);
                Parcel I03 = c2250n52.I0();
                R2.c(I03, binderC2180g5);
                c2250n52.L0(27, I03);
                break;
        }
    }

    public void b(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        if (list instanceof AbstractC2195i0) {
            throw new ClassCastException();
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2135c0.t0(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            i12 += 4;
        }
        abstractC2135c0.E0(i12);
        while (i11 < list.size()) {
            abstractC2135c0.F0(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    public void c(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        if (list instanceof AbstractC2145d0) {
            throw new ClassCastException();
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2135c0.v0(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            i12 += 8;
        }
        abstractC2135c0.E0(i12);
        while (i11 < list.size()) {
            abstractC2135c0.H0(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // md.InterfaceC4249z
    public ListenableFuture call() {
        switch (this.f30020a) {
            case 5:
                md.c0 c0Var = new md.c0((Callable) this.f30021b);
                md.D.f51784a.execute(c0Var);
                return c0Var;
            default:
                return (AbstractC4242s) this.f30021b;
        }
    }

    public void d(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof C2255o0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.r0(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2135c0.o0(((Integer) list.get(i13)).intValue());
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.D0(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        if (!z5) {
            while (i11 < c2255o0.f30337c) {
                abstractC2135c0.r0(i10, c2255o0.r(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2255o0.f30337c; i15++) {
            i14 += AbstractC2135c0.o0(c2255o0.r(i15));
        }
        abstractC2135c0.E0(i14);
        while (i11 < c2255o0.f30337c) {
            abstractC2135c0.D0(c2255o0.r(i11));
            i11++;
        }
    }

    public void e(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        if (list instanceof Q) {
            throw new ClassCastException();
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2135c0.w0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            i12++;
        }
        abstractC2135c0.E0(i12);
        while (i11 < list.size()) {
            abstractC2135c0.C0(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public void f(int i10, List list) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof B0)) {
            while (i11 < list.size()) {
                abstractC2135c0.x0(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        B0 b0 = (B0) list;
        while (i11 < list.size()) {
            Object c2 = b0.c();
            if (c2 instanceof String) {
                abstractC2135c0.x0(i10, (String) c2);
            } else {
                abstractC2135c0.y0(i10, (V) c2);
            }
            i11++;
        }
    }

    public void g(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((AbstractC2135c0) this.f30021b).y0(i10, (V) list.get(i11));
        }
    }

    public void h(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof C2255o0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.s0(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += AbstractC2135c0.n0(((Integer) list.get(i13)).intValue());
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.E0(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        if (!z5) {
            while (i11 < c2255o0.f30337c) {
                abstractC2135c0.s0(i10, c2255o0.r(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2255o0.f30337c; i15++) {
            i14 += AbstractC2135c0.n0(c2255o0.r(i15));
        }
        abstractC2135c0.E0(i14);
        while (i11 < c2255o0.f30337c) {
            abstractC2135c0.E0(c2255o0.r(i11));
            i11++;
        }
    }

    public void i(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof C2255o0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.t0(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.F0(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        if (!z5) {
            while (i11 < c2255o0.f30337c) {
                abstractC2135c0.t0(i10, c2255o0.r(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2255o0.f30337c; i15++) {
            c2255o0.r(i15);
            i14 += 4;
        }
        abstractC2135c0.E0(i14);
        while (i11 < c2255o0.f30337c) {
            abstractC2135c0.F0(c2255o0.r(i11));
            i11++;
        }
    }

    public void j(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof D0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    abstractC2135c0.v0(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                abstractC2135c0.H0(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        D0 d02 = (D0) list;
        if (!z5) {
            while (i11 < d02.f29620c) {
                abstractC2135c0.v0(i10, d02.n(i11));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < d02.f29620c; i15++) {
            d02.n(i15);
            i14 += 8;
        }
        abstractC2135c0.E0(i14);
        while (i11 < d02.f29620c) {
            abstractC2135c0.H0(d02.n(i11));
            i11++;
        }
    }

    public void k(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof C2255o0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    abstractC2135c0.s0(i10, (intValue >> 31) ^ (intValue + intValue));
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                int intValue2 = ((Integer) list.get(i13)).intValue();
                i12 += AbstractC2135c0.n0((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                int intValue3 = ((Integer) list.get(i11)).intValue();
                abstractC2135c0.E0((intValue3 >> 31) ^ (intValue3 + intValue3));
                i11++;
            }
            return;
        }
        C2255o0 c2255o0 = (C2255o0) list;
        if (!z5) {
            while (i11 < c2255o0.f30337c) {
                int r5 = c2255o0.r(i11);
                abstractC2135c0.s0(i10, (r5 >> 31) ^ (r5 + r5));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2255o0.f30337c; i15++) {
            int r6 = c2255o0.r(i15);
            i14 += AbstractC2135c0.n0((r6 >> 31) ^ (r6 + r6));
        }
        abstractC2135c0.E0(i14);
        while (i11 < c2255o0.f30337c) {
            int r7 = c2255o0.r(i11);
            abstractC2135c0.E0((r7 >> 31) ^ (r7 + r7));
            i11++;
        }
    }

    public void l(int i10, List list, boolean z5) {
        AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
        int i11 = 0;
        if (!(list instanceof D0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    abstractC2135c0.u0(i10, (longValue >> 63) ^ (longValue + longValue));
                    i11++;
                }
                return;
            }
            abstractC2135c0.q0(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                long longValue2 = ((Long) list.get(i13)).longValue();
                i12 += AbstractC2135c0.o0((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            abstractC2135c0.E0(i12);
            while (i11 < list.size()) {
                long longValue3 = ((Long) list.get(i11)).longValue();
                abstractC2135c0.G0((longValue3 >> 63) ^ (longValue3 + longValue3));
                i11++;
            }
            return;
        }
        D0 d02 = (D0) list;
        if (!z5) {
            while (i11 < d02.f29620c) {
                long n = d02.n(i11);
                abstractC2135c0.u0(i10, (n >> 63) ^ (n + n));
                i11++;
            }
            return;
        }
        abstractC2135c0.q0(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < d02.f29620c; i15++) {
            long n3 = d02.n(i15);
            i14 += AbstractC2135c0.o0((n3 >> 63) ^ (n3 + n3));
        }
        abstractC2135c0.E0(i14);
        while (i11 < d02.f29620c) {
            long n10 = d02.n(i11);
            abstractC2135c0.G0((n10 >> 63) ^ (n10 + n10));
            i11++;
        }
    }

    public void m(int i10, com.google.android.gms.auth.api.signin.internal.i iVar, G0 g02) {
        for (Map.Entry entry : g02.entrySet()) {
            AbstractC2135c0 abstractC2135c0 = (AbstractC2135c0) this.f30021b;
            abstractC2135c0.q0(i10, 2);
            abstractC2135c0.E0(F0.b(iVar, entry.getKey(), entry.getValue()));
            F0.a(abstractC2135c0, iVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        C2289r5 c2289r5 = (C2289r5) this.f30021b;
        if (((C4881q) task).f55170d) {
            c2289r5.cancel(false);
            return;
        }
        if (task.m()) {
            c2289r5.l(task.j());
            return;
        }
        Exception i10 = task.i();
        if (i10 == null) {
            throw new IllegalStateException();
        }
        c2289r5.m(i10);
    }

    public void p(int i10, int i11) {
        ((AbstractC2135c0) this.f30021b).t0(i10, i11);
    }

    public void q(L7 l72) {
        ((CopyOnWriteArrayList) this.f30021b).add(0, l72);
    }

    public void r(int i10, long j10) {
        ((AbstractC2135c0) this.f30021b).u0(i10, j10);
    }

    public void s(int i10, long j10) {
        ((AbstractC2135c0) this.f30021b).v0(i10, j10);
    }

    public void t(float f6, int i10) {
        ((AbstractC2135c0) this.f30021b).t0(i10, Float.floatToRawIntBits(f6));
    }

    public void u(int i10, double d7) {
        ((AbstractC2135c0) this.f30021b).v0(i10, Double.doubleToRawLongBits(d7));
    }

    public void v(int i10, int i11) {
        ((AbstractC2135c0) this.f30021b).r0(i10, i11);
    }

    public void w(int i10, long j10) {
        ((AbstractC2135c0) this.f30021b).u0(i10, j10);
    }

    public void x(int i10, int i11) {
        ((AbstractC2135c0) this.f30021b).r0(i10, i11);
    }

    public void y(int i10, long j10) {
        ((AbstractC2135c0) this.f30021b).v0(i10, j10);
    }

    public void z(int i10, int i11) {
        ((AbstractC2135c0) this.f30021b).t0(i10, i11);
    }

    public V2(int i10) {
        this.f30020a = i10;
        switch (i10) {
            case 2:
                this.f30021b = new HashMap();
                break;
            default:
                this.f30021b = new CopyOnWriteArrayList();
                break;
        }
    }

    public V2(AbstractC2135c0 abstractC2135c0) {
        this.f30020a = 1;
        this.f30021b = abstractC2135c0;
        abstractC2135c0.f30165a = this;
    }
}
