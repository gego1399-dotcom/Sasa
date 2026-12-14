package com.google.android.gms.internal.measurement;

import android.os.Build;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.wallet.BuildConfig;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class N4 extends AbstractC2245n0 {
    private static final N4 zzaw;
    private static volatile O0 zzax;
    private long zzA;
    private int zzB;
    private String zzC;
    private String zzD;
    private boolean zzE;
    private InterfaceC2344x0 zzF;
    private String zzG;
    private int zzH;
    private int zzI;
    private int zzJ;
    private String zzK;
    private long zzL;
    private long zzM;
    private String zzN;
    private String zzO;
    private int zzP;
    private String zzQ;
    private O4 zzR;
    private InterfaceC2294s0 zzS;
    private long zzT;
    private long zzU;
    private String zzV;
    private String zzW;
    private int zzX;
    private boolean zzY;
    private String zzZ;
    private boolean zzaa;
    private J4 zzab;
    private String zzac;
    private InterfaceC2344x0 zzad;
    private String zzae;
    private long zzaf;
    private boolean zzag;
    private String zzah;
    private boolean zzai;
    private String zzaj;
    private int zzak;
    private String zzal;
    private C2328v4 zzam;
    private int zzan;
    private C2298s4 zzao;
    private String zzap;
    private V4 zzaq;
    private long zzar;
    private String zzas;
    private B4 zzat;
    private String zzau;
    private InterfaceC2344x0 zzav;
    private int zzb;
    private int zze;
    private int zzf;
    private InterfaceC2344x0 zzg;
    private InterfaceC2344x0 zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private String zzq;
    private int zzr;
    private String zzs;
    private String zzt;
    private String zzu;
    private long zzv;
    private long zzw;
    private String zzx;
    private boolean zzy;
    private String zzz;

    static {
        N4 n42 = new N4();
        zzaw = n42;
        AbstractC2245n0.n(N4.class, n42);
    }

    public N4() {
        R0 r02 = R0.f29943e;
        this.zzg = r02;
        this.zzh = r02;
        this.zzn = "";
        this.zzo = "";
        this.zzp = "";
        this.zzq = "";
        this.zzs = "";
        this.zzt = "";
        this.zzu = "";
        this.zzx = "";
        this.zzz = "";
        this.zzC = "";
        this.zzD = "";
        this.zzF = r02;
        this.zzG = "";
        this.zzK = "";
        this.zzN = "";
        this.zzO = "";
        this.zzQ = "";
        this.zzS = C2255o0.f30335e;
        this.zzV = "";
        this.zzW = "";
        this.zzZ = "";
        this.zzac = "";
        this.zzad = r02;
        this.zzae = "";
        this.zzah = "";
        this.zzaj = "";
        this.zzal = "";
        this.zzap = "";
        this.zzas = "";
        this.zzau = "";
        this.zzav = r02;
    }

    public static M4 X() {
        return (M4) zzaw.i();
    }

    public static M4 Y(N4 n42) {
        AbstractC2225l0 i10 = zzaw.i();
        i10.g(n42);
        return (M4) i10;
    }

    public final boolean A() {
        return this.zzy;
    }

    public final boolean A0() {
        return (this.zze & 32768) != 0;
    }

    public final /* synthetic */ void A1() {
        this.zzb |= 32768;
        this.zzw = 161000L;
    }

    public final String B() {
        return this.zzz;
    }

    public final long B0() {
        return this.zzaf;
    }

    public final /* synthetic */ void B1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzx = str;
    }

    public final boolean C() {
        return (this.zzb & 524288) != 0;
    }

    public final boolean C0() {
        return this.zzag;
    }

    public final /* synthetic */ void C1() {
        this.zzb &= -65537;
        this.zzx = zzaw.zzx;
    }

    public final long D() {
        return this.zzA;
    }

    public final boolean D0() {
        return (this.zze & 131072) != 0;
    }

    public final /* synthetic */ void D1(boolean z5) {
        this.zzb |= 131072;
        this.zzy = z5;
    }

    public final boolean E() {
        return (this.zzb & 1048576) != 0;
    }

    public final String E0() {
        return this.zzah;
    }

    public final /* synthetic */ void E1() {
        this.zzb &= -131073;
        this.zzy = false;
    }

    public final int F() {
        return this.zzB;
    }

    public final boolean F0() {
        return (this.zze & 262144) != 0;
    }

    public final /* synthetic */ void F1(String str) {
        str.getClass();
        this.zzb |= 262144;
        this.zzz = str;
    }

    public final String G() {
        return this.zzC;
    }

    public final boolean G0() {
        return this.zzai;
    }

    public final /* synthetic */ void G1() {
        this.zzb &= -262145;
        this.zzz = zzaw.zzz;
    }

    public final String H() {
        return this.zzD;
    }

    public final boolean H0() {
        return (this.zze & 524288) != 0;
    }

    public final /* synthetic */ void H1(long j10) {
        this.zzb |= 524288;
        this.zzA = j10;
    }

    public final boolean I() {
        return (this.zzb & 8388608) != 0;
    }

    public final String I0() {
        return this.zzaj;
    }

    public final /* synthetic */ void I1(int i10) {
        this.zzb |= 1048576;
        this.zzB = i10;
    }

    public final boolean J() {
        return this.zzE;
    }

    public final int J0() {
        return this.zzak;
    }

    public final /* synthetic */ void J1(String str) {
        this.zzb |= 2097152;
        this.zzC = str;
    }

    public final InterfaceC2344x0 K() {
        return this.zzF;
    }

    public final boolean K0() {
        return (this.zze & 4194304) != 0;
    }

    public final /* synthetic */ void K1() {
        this.zzb &= -2097153;
        this.zzC = zzaw.zzC;
    }

    public final String L() {
        return this.zzG;
    }

    public final C2328v4 L0() {
        C2328v4 c2328v4 = this.zzam;
        return c2328v4 == null ? C2328v4.A() : c2328v4;
    }

    public final /* synthetic */ void L1(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzD = str;
    }

    public final boolean M() {
        return (this.zzb & 33554432) != 0;
    }

    public final boolean M0() {
        return (this.zze & 8388608) != 0;
    }

    public final /* synthetic */ void M1() {
        this.zzb |= 8388608;
        this.zzE = false;
    }

    public final int N() {
        return this.zzH;
    }

    public final int N0() {
        return this.zzan;
    }

    public final void N1(ArrayList arrayList) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzF;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzF = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(arrayList, this.zzF);
    }

    public final boolean O() {
        return (this.zzb & 536870912) != 0;
    }

    public final boolean O0() {
        return (this.zze & 16777216) != 0;
    }

    public final void O1() {
        this.zzF = R0.f29943e;
    }

    public final long P() {
        return this.zzL;
    }

    public final C2298s4 P0() {
        C2298s4 c2298s4 = this.zzao;
        return c2298s4 == null ? C2298s4.Y() : c2298s4;
    }

    public final /* synthetic */ void P1(String str) {
        str.getClass();
        this.zzb |= 16777216;
        this.zzG = str;
    }

    public final boolean Q() {
        return (this.zzb & LinearLayoutManager.INVALID_OFFSET) != 0;
    }

    public final boolean Q0() {
        return (this.zze & 67108864) != 0;
    }

    public final /* synthetic */ void Q1(int i10) {
        this.zzb |= 33554432;
        this.zzH = i10;
    }

    public final String R() {
        return this.zzN;
    }

    public final V4 R0() {
        V4 v42 = this.zzaq;
        return v42 == null ? V4.u() : v42;
    }

    public final /* synthetic */ void R1() {
        this.zzb &= -268435457;
        this.zzK = zzaw.zzK;
    }

    public final boolean S() {
        return (this.zzb & 1) != 0;
    }

    public final int S0() {
        return this.zzf;
    }

    public final List S1() {
        return this.zzg;
    }

    public final boolean T() {
        return (this.zze & 134217728) != 0;
    }

    public final /* synthetic */ void T0(long j10) {
        this.zzb |= 536870912;
        this.zzL = j10;
    }

    public final void T1() {
        InterfaceC2344x0 interfaceC2344x0 = this.zzg;
        if (((N) interfaceC2344x0).f29837a) {
            return;
        }
        this.zzg = AbstractC1704b.f(interfaceC2344x0);
    }

    public final long U() {
        return this.zzar;
    }

    public final /* synthetic */ void U0(String str) {
        str.getClass();
        this.zzb |= LinearLayoutManager.INVALID_OFFSET;
        this.zzN = str;
    }

    public final void U1() {
        InterfaceC2344x0 interfaceC2344x0 = this.zzh;
        if (((N) interfaceC2344x0).f29837a) {
            return;
        }
        this.zzh = AbstractC1704b.f(interfaceC2344x0);
    }

    public final boolean V() {
        return (this.zze & 536870912) != 0;
    }

    public final /* synthetic */ void V0() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzN = zzaw.zzN;
    }

    public final void V1(List list) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzav;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzav = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(list, this.zzav);
    }

    public final B4 W() {
        B4 b42 = this.zzat;
        return b42 == null ? B4.u() : b42;
    }

    public final /* synthetic */ void W0(int i10) {
        this.zze |= 2;
        this.zzP = i10;
    }

    public final int W1() {
        return this.zzg.size();
    }

    public final void X0(List list) {
        List list2 = this.zzS;
        if (!((N) list2).f29837a) {
            int size = list2.size();
            this.zzS = ((C2255o0) list2).h(size + size);
        }
        AbstractC2225l0.b(list, this.zzS);
    }

    public final F4 X1(int i10) {
        return (F4) this.zzg.get(i10);
    }

    public final /* synthetic */ void Y0(long j10) {
        this.zze |= 16;
        this.zzT = j10;
    }

    public final InterfaceC2344x0 Y1() {
        return this.zzh;
    }

    public final /* synthetic */ void Z() {
        this.zzb |= 1;
        this.zzf = 1;
    }

    public final /* synthetic */ void Z0(long j10) {
        this.zze |= 32;
        this.zzU = j10;
    }

    public final int Z1() {
        return this.zzh.size();
    }

    public final /* synthetic */ void a0(int i10, F4 f42) {
        T1();
        this.zzg.set(i10, f42);
    }

    public final /* synthetic */ void a1(String str) {
        this.zze |= 128;
        this.zzW = str;
    }

    public final X4 a2(int i10) {
        return (X4) this.zzh.get(i10);
    }

    public final /* synthetic */ void b0(F4 f42) {
        T1();
        this.zzg.add(f42);
    }

    public final /* synthetic */ void b1(String str) {
        str.getClass();
        this.zze |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        this.zzac = str;
    }

    public final boolean b2() {
        return (this.zzb & 2) != 0;
    }

    public final void c0(Iterable iterable) {
        T1();
        AbstractC2225l0.b(iterable, this.zzg);
    }

    public final /* synthetic */ void c1() {
        this.zze &= -8193;
        this.zzac = zzaw.zzac;
    }

    public final long c2() {
        return this.zzi;
    }

    public final void d0() {
        this.zzg = R0.f29943e;
    }

    public final void d1(Set set) {
        InterfaceC2344x0 interfaceC2344x0 = this.zzad;
        if (!((N) interfaceC2344x0).f29837a) {
            this.zzad = AbstractC1704b.f(interfaceC2344x0);
        }
        AbstractC2225l0.b(set, this.zzad);
    }

    public final boolean d2() {
        return (this.zzb & 4) != 0;
    }

    public final /* synthetic */ void e0(int i10) {
        T1();
        this.zzg.remove(i10);
    }

    public final /* synthetic */ void e1(String str) {
        str.getClass();
        this.zze |= 16384;
        this.zzae = str;
    }

    public final long e2() {
        return this.zzj;
    }

    public final /* synthetic */ void f0(int i10, X4 x42) {
        U1();
        this.zzh.set(i10, x42);
    }

    public final /* synthetic */ void f1(long j10) {
        this.zze |= 32768;
        this.zzaf = j10;
    }

    public final boolean f2() {
        return (this.zzb & 8) != 0;
    }

    public final /* synthetic */ void g0(X4 x42) {
        U1();
        this.zzh.add(x42);
    }

    public final /* synthetic */ void g1(boolean z5) {
        this.zze |= 65536;
        this.zzag = z5;
    }

    public final long g2() {
        return this.zzk;
    }

    public final /* synthetic */ void h0(int i10) {
        U1();
        this.zzh.remove(i10);
    }

    public final /* synthetic */ void h1(String str) {
        this.zze |= 131072;
        this.zzah = str;
    }

    public final boolean h2() {
        return (this.zzb & 16) != 0;
    }

    public final /* synthetic */ void i0(long j10) {
        this.zzb |= 2;
        this.zzi = j10;
    }

    public final /* synthetic */ void i1(boolean z5) {
        this.zze |= 262144;
        this.zzai = z5;
    }

    public final long i2() {
        return this.zzl;
    }

    public final /* synthetic */ void j0() {
        this.zzb &= -3;
        this.zzi = 0L;
    }

    public final /* synthetic */ void j1(String str) {
        str.getClass();
        this.zze |= 524288;
        this.zzaj = str;
    }

    public final boolean j2() {
        return (this.zzb & 32) != 0;
    }

    public final /* synthetic */ void k0(long j10) {
        this.zzb |= 4;
        this.zzj = j10;
    }

    public final /* synthetic */ void k1(int i10) {
        this.zze |= 1048576;
        this.zzak = i10;
    }

    public final long k2() {
        return this.zzm;
    }

    public final /* synthetic */ void l0(long j10) {
        this.zzb |= 8;
        this.zzk = j10;
    }

    public final /* synthetic */ void l1(C2328v4 c2328v4) {
        this.zzam = c2328v4;
        this.zze |= 4194304;
    }

    public final String l2() {
        return this.zzn;
    }

    public final /* synthetic */ void m0(long j10) {
        this.zzb |= 16;
        this.zzl = j10;
    }

    public final /* synthetic */ void m1(int i10) {
        this.zze |= 8388608;
        this.zzan = i10;
    }

    public final String m2() {
        return this.zzo;
    }

    public final /* synthetic */ void n0() {
        this.zzb &= -17;
        this.zzl = 0L;
    }

    public final /* synthetic */ void n1(C2298s4 c2298s4) {
        this.zzao = c2298s4;
        this.zze |= 16777216;
    }

    public final String n2() {
        return this.zzp;
    }

    public final /* synthetic */ void o0(long j10) {
        this.zzb |= 32;
        this.zzm = j10;
    }

    public final /* synthetic */ void o1(V4 v42) {
        this.zzaq = v42;
        this.zze |= 67108864;
    }

    public final String o2() {
        return this.zzq;
    }

    public final /* synthetic */ void p0() {
        this.zzb &= -33;
        this.zzm = 0L;
    }

    public final /* synthetic */ void p1(long j10) {
        this.zze |= 134217728;
        this.zzar = j10;
    }

    public final boolean p2() {
        return (this.zzb & 1024) != 0;
    }

    public final /* synthetic */ void q0() {
        this.zzb |= 64;
        this.zzn = BuildConfig.PLATFORM_TYPE;
    }

    public final /* synthetic */ void q1(B4 b42) {
        this.zzat = b42;
        this.zze |= 536870912;
    }

    public final int q2() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2245n0
    public final Object r(int i10) {
        O0 o02;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S0(zzaw, "\u0004E\u0000\u0002\u0001YE\u0000\u0006\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=Xဈ>Y\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", F4.class, "zzh", X4.class, "zzi", "zzj", "zzk", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzl", "zzE", "zzF", C2348x4.class, "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", W3.f30049g, "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", O3.class});
        }
        if (i11 == 3) {
            return new N4();
        }
        if (i11 == 4) {
            return new M4(zzaw);
        }
        if (i11 == 5) {
            return zzaw;
        }
        if (i11 != 6) {
            throw null;
        }
        O0 o03 = zzax;
        if (o03 != null) {
            return o03;
        }
        synchronized (N4.class) {
            try {
                o02 = zzax;
                if (o02 == null) {
                    o02 = new C2235m0(zzaw);
                    zzax = o02;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o02;
    }

    public final /* synthetic */ void r0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzo = str;
    }

    public final /* synthetic */ void r1(String str) {
        str.getClass();
        this.zze |= 1073741824;
        this.zzau = str;
    }

    public final String r2() {
        return this.zzs;
    }

    public final String s() {
        return this.zzt;
    }

    public final boolean s0() {
        return (this.zze & 2) != 0;
    }

    public final /* synthetic */ void s1() {
        String str = Build.MODEL;
        str.getClass();
        this.zzb |= 256;
        this.zzp = str;
    }

    public final String t() {
        return this.zzu;
    }

    public final int t0() {
        return this.zzP;
    }

    public final /* synthetic */ void t1() {
        this.zzb &= -257;
        this.zzp = zzaw.zzp;
    }

    public final boolean u() {
        return (this.zzb & 16384) != 0;
    }

    public final boolean u0() {
        return (this.zze & 16) != 0;
    }

    public final /* synthetic */ void u1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzq = str;
    }

    public final long v() {
        return this.zzv;
    }

    public final long v0() {
        return this.zzT;
    }

    public final /* synthetic */ void v1(int i10) {
        this.zzb |= 1024;
        this.zzr = i10;
    }

    public final boolean w() {
        return (this.zzb & 32768) != 0;
    }

    public final boolean w0() {
        return (this.zze & 128) != 0;
    }

    public final /* synthetic */ void w1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzs = str;
    }

    public final long x() {
        return this.zzw;
    }

    public final String x0() {
        return this.zzW;
    }

    public final /* synthetic */ void x1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzt = str;
    }

    public final String y() {
        return this.zzx;
    }

    public final boolean y0() {
        return (this.zze & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0;
    }

    public final /* synthetic */ void y1(String str) {
        str.getClass();
        this.zzb |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        this.zzu = str;
    }

    public final boolean z() {
        return (this.zzb & 131072) != 0;
    }

    public final String z0() {
        return this.zzac;
    }

    public final /* synthetic */ void z1(long j10) {
        this.zzb |= 16384;
        this.zzv = j10;
    }
}
