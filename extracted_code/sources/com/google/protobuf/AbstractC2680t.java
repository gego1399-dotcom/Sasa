package com.google.protobuf;

import com.google.android.gms.internal.identity.C2111q;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2680t extends B0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f33522d = Logger.getLogger(AbstractC2680t.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f33523e = N0.f33400e;

    /* renamed from: c, reason: collision with root package name */
    public C2111q f33524c;

    public static int A0(long j10) {
        return H0((j10 >> 63) ^ (j10 << 1));
    }

    public static int B0(int i10, String str) {
        return C0(str) + D0(i10);
    }

    public static int C0(String str) {
        int length;
        try {
            length = Q0.c(str);
        } catch (P0 unused) {
            length = str.getBytes(V.f33406a).length;
        }
        return F0(length) + length;
    }

    public static int D0(int i10) {
        return F0(i10 << 3);
    }

    public static int E0(int i10, int i11) {
        return F0(i11) + D0(i10);
    }

    public static int F0(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int G0(int i10, long j10) {
        return H0(j10) + D0(i10);
    }

    public static int H0(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static C2675q J0(byte[] bArr) {
        return new C2675q(bArr.length, bArr);
    }

    public static C2678s K0(OutputStream outputStream, int i10) {
        return new C2678s(outputStream, i10);
    }

    public static int d0(int i10) {
        return D0(i10) + 1;
    }

    public static int e0(int i10, AbstractC2663k abstractC2663k) {
        return f0(abstractC2663k) + D0(i10);
    }

    public static int f0(AbstractC2663k abstractC2663k) {
        int size = abstractC2663k.size();
        return F0(size) + size;
    }

    public static int g0(int i10) {
        return D0(i10) + 8;
    }

    public static int h0(int i10, int i11) {
        return o0(i11) + D0(i10);
    }

    public static int i0(int i10) {
        return o0(i10);
    }

    public static int j0(int i10) {
        return D0(i10) + 4;
    }

    public static int k0(int i10) {
        return D0(i10) + 8;
    }

    public static int l0(int i10) {
        return D0(i10) + 4;
    }

    public static int m0(int i10, InterfaceC2668m0 interfaceC2668m0, y0 y0Var) {
        return ((AbstractC2647c) interfaceC2668m0).getSerializedSize(y0Var) + (D0(i10) * 2);
    }

    public static int n0(int i10, int i11) {
        return o0(i11) + D0(i10);
    }

    public static int o0(int i10) {
        if (i10 >= 0) {
            return F0(i10);
        }
        return 10;
    }

    public static int p0(int i10, long j10) {
        return H0(j10) + D0(i10);
    }

    public static int q0(long j10) {
        return H0(j10);
    }

    public static int r0(int i10) {
        return F0(i10) + i10;
    }

    public static int s0(int i10, InterfaceC2668m0 interfaceC2668m0, y0 y0Var) {
        return t0(interfaceC2668m0, y0Var) + D0(i10);
    }

    public static int t0(InterfaceC2668m0 interfaceC2668m0, y0 y0Var) {
        int serializedSize = ((AbstractC2647c) interfaceC2668m0).getSerializedSize(y0Var);
        return F0(serializedSize) + serializedSize;
    }

    public static int u0(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static int v0(int i10) {
        return D0(i10) + 4;
    }

    public static int w0(int i10) {
        return D0(i10) + 8;
    }

    public static int x0(int i10, int i11) {
        return y0(i11) + D0(i10);
    }

    public static int y0(int i10) {
        return F0((i10 >> 31) ^ (i10 << 1));
    }

    public static int z0(int i10, long j10) {
        return A0(j10) + D0(i10);
    }

    public final void I0(String str, P0 p02) {
        f33522d.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) p02);
        byte[] bytes = str.getBytes(V.f33406a);
        try {
            d1(bytes.length);
            b0(0, bytes.length, bytes);
        } catch (IndexOutOfBoundsException e10) {
            throw new r(e10);
        }
    }

    public abstract int L0();

    public abstract void M0(byte b7);

    public abstract void N0(int i10, boolean z5);

    public abstract void O0(int i10, byte[] bArr);

    public abstract void P0(int i10, AbstractC2663k abstractC2663k);

    public abstract void Q0(AbstractC2663k abstractC2663k);

    public abstract void R0(int i10, int i11);

    public abstract void S0(int i10);

    public abstract void T0(int i10, long j10);

    public abstract void U0(long j10);

    public abstract void V0(int i10, int i11);

    public abstract void W0(int i10);

    public abstract void X0(int i10, InterfaceC2668m0 interfaceC2668m0, y0 y0Var);

    public abstract void Y0(InterfaceC2668m0 interfaceC2668m0);

    public abstract void Z0(int i10, String str);

    public abstract void a1(String str);

    public abstract void b1(int i10, int i11);

    public final void c0() {
        if (L0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void c1(int i10, int i11);

    public abstract void d1(int i10);

    public abstract void e1(int i10, long j10);

    public abstract void f1(long j10);
}
