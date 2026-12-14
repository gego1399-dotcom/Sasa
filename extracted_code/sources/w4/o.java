package W4;

import A.B;
import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import O4.H;
import O4.J;
import O4.y;
import Rh.C;
import androidx.work.OverwritingInputMerger;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: z, reason: collision with root package name */
    public static final String f17582z;

    /* renamed from: a, reason: collision with root package name */
    public final String f17583a;

    /* renamed from: b, reason: collision with root package name */
    public J f17584b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17585c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17586d;

    /* renamed from: e, reason: collision with root package name */
    public final C0641h f17587e;

    /* renamed from: f, reason: collision with root package name */
    public final C0641h f17588f;

    /* renamed from: g, reason: collision with root package name */
    public long f17589g;

    /* renamed from: h, reason: collision with root package name */
    public long f17590h;

    /* renamed from: i, reason: collision with root package name */
    public long f17591i;

    /* renamed from: j, reason: collision with root package name */
    public C0638e f17592j;

    /* renamed from: k, reason: collision with root package name */
    public final int f17593k;

    /* renamed from: l, reason: collision with root package name */
    public final EnumC0634a f17594l;
    public final long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public final long f17595o;

    /* renamed from: p, reason: collision with root package name */
    public final long f17596p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17597q;

    /* renamed from: r, reason: collision with root package name */
    public final H f17598r;

    /* renamed from: s, reason: collision with root package name */
    public final int f17599s;

    /* renamed from: t, reason: collision with root package name */
    public final int f17600t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public int f17601v;

    /* renamed from: w, reason: collision with root package name */
    public final int f17602w;

    /* renamed from: x, reason: collision with root package name */
    public String f17603x;

    /* renamed from: y, reason: collision with root package name */
    public final Boolean f17604y;

    static {
        String d7 = y.d("WorkSpec");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f17582z = d7;
    }

    public o(String id2, J state, String workerClassName, String inputMergerClassName, C0641h input, C0641h output, long j10, long j11, long j12, C0638e constraints, int i10, EnumC0634a backoffPolicy, long j13, long j14, long j15, long j16, boolean z5, H outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(state, "state");
        Intrinsics.d(workerClassName, "workerClassName");
        Intrinsics.d(inputMergerClassName, "inputMergerClassName");
        Intrinsics.d(input, "input");
        Intrinsics.d(output, "output");
        Intrinsics.d(constraints, "constraints");
        Intrinsics.d(backoffPolicy, "backoffPolicy");
        Intrinsics.d(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f17583a = id2;
        this.f17584b = state;
        this.f17585c = workerClassName;
        this.f17586d = inputMergerClassName;
        this.f17587e = input;
        this.f17588f = output;
        this.f17589g = j10;
        this.f17590h = j11;
        this.f17591i = j12;
        this.f17592j = constraints;
        this.f17593k = i10;
        this.f17594l = backoffPolicy;
        this.m = j13;
        this.n = j14;
        this.f17595o = j15;
        this.f17596p = j16;
        this.f17597q = z5;
        this.f17598r = outOfQuotaPolicy;
        this.f17599s = i11;
        this.f17600t = i12;
        this.u = j17;
        this.f17601v = i13;
        this.f17602w = i14;
        this.f17603x = str;
        this.f17604y = bool;
    }

    public static o b(o oVar, String str, J j10, String str2, C0641h c0641h, int i10, long j11, int i11, int i12, long j12, int i13, int i14) {
        String id2 = (i14 & 1) != 0 ? oVar.f17583a : str;
        J state = (i14 & 2) != 0 ? oVar.f17584b : j10;
        String workerClassName = (i14 & 4) != 0 ? oVar.f17585c : str2;
        String inputMergerClassName = oVar.f17586d;
        C0641h input = (i14 & 16) != 0 ? oVar.f17587e : c0641h;
        C0641h output = oVar.f17588f;
        long j13 = oVar.f17589g;
        long j14 = oVar.f17590h;
        long j15 = oVar.f17591i;
        C0638e constraints = oVar.f17592j;
        int i15 = (i14 & 1024) != 0 ? oVar.f17593k : i10;
        EnumC0634a backoffPolicy = oVar.f17594l;
        long j16 = oVar.m;
        long j17 = (i14 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? oVar.n : j11;
        long j18 = oVar.f17595o;
        long j19 = oVar.f17596p;
        boolean z5 = oVar.f17597q;
        H outOfQuotaPolicy = oVar.f17598r;
        int i16 = (i14 & 262144) != 0 ? oVar.f17599s : i11;
        int i17 = (i14 & 524288) != 0 ? oVar.f17600t : i12;
        long j20 = (i14 & 1048576) != 0 ? oVar.u : j12;
        int i18 = (i14 & 2097152) != 0 ? oVar.f17601v : i13;
        int i19 = oVar.f17602w;
        String str3 = oVar.f17603x;
        Boolean bool = oVar.f17604y;
        oVar.getClass();
        Intrinsics.d(id2, "id");
        Intrinsics.d(state, "state");
        Intrinsics.d(workerClassName, "workerClassName");
        Intrinsics.d(inputMergerClassName, "inputMergerClassName");
        Intrinsics.d(input, "input");
        Intrinsics.d(output, "output");
        Intrinsics.d(constraints, "constraints");
        Intrinsics.d(backoffPolicy, "backoffPolicy");
        Intrinsics.d(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new o(id2, state, workerClassName, inputMergerClassName, input, output, j13, j14, j15, constraints, i15, backoffPolicy, j16, j17, j18, j19, z5, outOfQuotaPolicy, i16, i17, j20, i18, i19, str3, bool);
    }

    public final long a() {
        J j10 = this.f17584b;
        J j11 = J.f11079a;
        int i10 = this.f17593k;
        boolean z5 = j10 == j11 && i10 > 0;
        long j12 = this.n;
        boolean c2 = c();
        long j13 = this.f17589g;
        long j14 = this.f17591i;
        long j15 = this.f17590h;
        long j16 = this.u;
        EnumC0634a backoffPolicy = this.f17594l;
        Intrinsics.d(backoffPolicy, "backoffPolicy");
        boolean z6 = z5;
        int i11 = this.f17599s;
        if (j16 != Long.MAX_VALUE && c2) {
            if (i11 != 0) {
                long j17 = j12 + 900000;
                if (j16 < j17) {
                    return j17;
                }
            }
            return j16;
        }
        if (z6) {
            EnumC0634a enumC0634a = EnumC0634a.f11097b;
            long j18 = this.m;
            long scalb = backoffPolicy == enumC0634a ? j18 * i10 : (long) Math.scalb(j18, i10 - 1);
            if (scalb > 18000000) {
                scalb = 18000000;
            }
            return j12 + scalb;
        }
        if (c2) {
            long j19 = i11 == 0 ? j12 + j13 : j12 + j15;
            return (j14 == j15 || i11 != 0) ? j19 : (j15 - j14) + j19;
        }
        if (j12 == -1) {
            return Long.MAX_VALUE;
        }
        return j12 + j13;
    }

    public final boolean c() {
        return this.f17590h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f17583a, oVar.f17583a) && this.f17584b == oVar.f17584b && Intrinsics.areEqual(this.f17585c, oVar.f17585c) && Intrinsics.areEqual(this.f17586d, oVar.f17586d) && Intrinsics.areEqual(this.f17587e, oVar.f17587e) && Intrinsics.areEqual(this.f17588f, oVar.f17588f) && this.f17589g == oVar.f17589g && this.f17590h == oVar.f17590h && this.f17591i == oVar.f17591i && Intrinsics.areEqual(this.f17592j, oVar.f17592j) && this.f17593k == oVar.f17593k && this.f17594l == oVar.f17594l && this.m == oVar.m && this.n == oVar.n && this.f17595o == oVar.f17595o && this.f17596p == oVar.f17596p && this.f17597q == oVar.f17597q && this.f17598r == oVar.f17598r && this.f17599s == oVar.f17599s && this.f17600t == oVar.f17600t && this.u == oVar.u && this.f17601v == oVar.f17601v && this.f17602w == oVar.f17602w && Intrinsics.areEqual(this.f17603x, oVar.f17603x) && Intrinsics.areEqual(this.f17604y, oVar.f17604y);
    }

    public final int hashCode() {
        int e10 = B.e(this.f17602w, B.e(this.f17601v, B.f(B.e(this.f17600t, B.e(this.f17599s, (this.f17598r.hashCode() + B.h(B.f(B.f(B.f(B.f((this.f17594l.hashCode() + B.e(this.f17593k, (this.f17592j.hashCode() + B.f(B.f(B.f((this.f17588f.hashCode() + ((this.f17587e.hashCode() + C.e(C.e((this.f17584b.hashCode() + (this.f17583a.hashCode() * 31)) * 31, 31, this.f17585c), 31, this.f17586d)) * 31)) * 31, 31, this.f17589g), 31, this.f17590h), 31, this.f17591i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.f17595o), 31, this.f17596p), 31, this.f17597q)) * 31, 31), 31), 31, this.u), 31), 31);
        String str = this.f17603x;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f17604y;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return C.s(new StringBuilder("{WorkSpec: "), this.f17583a, '}');
    }

    public /* synthetic */ o(String str, J j10, String str2, String str3, C0641h c0641h, C0641h c0641h2, long j11, long j12, long j13, C0638e c0638e, int i10, EnumC0634a enumC0634a, long j14, long j15, long j16, long j17, boolean z5, H h6, int i11, long j18, int i12, int i13, String str4, Boolean bool, int i14) {
        this(str, (i14 & 2) != 0 ? J.f11079a : j10, str2, (i14 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i14 & 16) != 0 ? C0641h.f11128b : c0641h, (i14 & 32) != 0 ? C0641h.f11128b : c0641h2, (i14 & 64) != 0 ? 0L : j11, (i14 & 128) != 0 ? 0L : j12, (i14 & 256) != 0 ? 0L : j13, (i14 & 512) != 0 ? C0638e.f11115j : c0638e, (i14 & 1024) != 0 ? 0 : i10, (i14 & 2048) != 0 ? EnumC0634a.f11096a : enumC0634a, (i14 & 4096) != 0 ? 30000L : j14, (i14 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? -1L : j15, (i14 & 16384) == 0 ? j16 : 0L, (32768 & i14) != 0 ? -1L : j17, (65536 & i14) != 0 ? false : z5, (131072 & i14) != 0 ? H.f11076a : h6, (262144 & i14) != 0 ? 0 : i11, 0, (1048576 & i14) != 0 ? Long.MAX_VALUE : j18, (2097152 & i14) != 0 ? 0 : i12, (4194304 & i14) != 0 ? -256 : i13, (8388608 & i14) != 0 ? null : str4, (i14 & 16777216) != 0 ? Boolean.FALSE : bool);
    }
}
