package nc;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class X {

    /* renamed from: A, reason: collision with root package name */
    public Long f52475A;

    /* renamed from: B, reason: collision with root package name */
    public long f52476B;

    /* renamed from: C, reason: collision with root package name */
    public String f52477C;

    /* renamed from: D, reason: collision with root package name */
    public int f52478D;

    /* renamed from: E, reason: collision with root package name */
    public int f52479E;

    /* renamed from: F, reason: collision with root package name */
    public long f52480F;

    /* renamed from: G, reason: collision with root package name */
    public String f52481G;

    /* renamed from: H, reason: collision with root package name */
    public byte[] f52482H;

    /* renamed from: I, reason: collision with root package name */
    public int f52483I;

    /* renamed from: J, reason: collision with root package name */
    public long f52484J;

    /* renamed from: K, reason: collision with root package name */
    public long f52485K;

    /* renamed from: L, reason: collision with root package name */
    public long f52486L;

    /* renamed from: M, reason: collision with root package name */
    public long f52487M;

    /* renamed from: N, reason: collision with root package name */
    public long f52488N;

    /* renamed from: O, reason: collision with root package name */
    public long f52489O;

    /* renamed from: P, reason: collision with root package name */
    public long f52490P;

    /* renamed from: Q, reason: collision with root package name */
    public String f52491Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f52492R;

    /* renamed from: S, reason: collision with root package name */
    public long f52493S;

    /* renamed from: T, reason: collision with root package name */
    public long f52494T;

    /* renamed from: a, reason: collision with root package name */
    public final C4390i0 f52495a;

    /* renamed from: b, reason: collision with root package name */
    public final String f52496b;

    /* renamed from: c, reason: collision with root package name */
    public String f52497c;

    /* renamed from: d, reason: collision with root package name */
    public String f52498d;

    /* renamed from: e, reason: collision with root package name */
    public String f52499e;

    /* renamed from: f, reason: collision with root package name */
    public String f52500f;

    /* renamed from: g, reason: collision with root package name */
    public long f52501g;

    /* renamed from: h, reason: collision with root package name */
    public long f52502h;

    /* renamed from: i, reason: collision with root package name */
    public long f52503i;

    /* renamed from: j, reason: collision with root package name */
    public String f52504j;

    /* renamed from: k, reason: collision with root package name */
    public long f52505k;

    /* renamed from: l, reason: collision with root package name */
    public String f52506l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f52507o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f52508p;

    /* renamed from: q, reason: collision with root package name */
    public Boolean f52509q;

    /* renamed from: r, reason: collision with root package name */
    public long f52510r;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f52511s;

    /* renamed from: t, reason: collision with root package name */
    public String f52512t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public long f52513v;

    /* renamed from: w, reason: collision with root package name */
    public long f52514w;

    /* renamed from: x, reason: collision with root package name */
    public int f52515x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f52516y;

    /* renamed from: z, reason: collision with root package name */
    public Long f52517z;

    public X(C4390i0 c4390i0, String str) {
        Preconditions.checkNotNull(c4390i0);
        Preconditions.checkNotEmpty(str);
        this.f52495a = c4390i0;
        this.f52496b = str;
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
    }

    public final void A(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52513v != j10;
        this.f52513v = j10;
    }

    public final void B(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52514w != j10;
        this.f52514w = j10;
    }

    public final void C(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52476B != j10;
        this.f52476B = j10;
    }

    public final String D() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52477C;
    }

    public final String E() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52496b;
    }

    public final String F() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52497c;
    }

    public final void G(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= !Objects.equals(this.f52497c, str);
        this.f52497c = str;
    }

    public final String H() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52498d;
    }

    public final void I(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f52492R |= true ^ Objects.equals(this.f52498d, str);
        this.f52498d = str;
    }

    public final void J(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= !Objects.equals(this.f52499e, str);
        this.f52499e = str;
    }

    public final String K() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52500f;
    }

    public final void L(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= !Objects.equals(this.f52500f, str);
        this.f52500f = str;
    }

    public final void M(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52502h != j10;
        this.f52502h = j10;
    }

    public final void N(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52503i != j10;
        this.f52503i = j10;
    }

    public final String O() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52504j;
    }

    public final void P(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= !Objects.equals(this.f52504j, str);
        this.f52504j = str;
    }

    public final long Q() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52505k;
    }

    public final void R(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52505k != j10;
        this.f52505k = j10;
    }

    public final void S(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= !Objects.equals(this.f52506l, str);
        this.f52506l = str;
    }

    public final void T(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.m != j10;
        this.m = j10;
    }

    public final void a(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.n != j10;
        this.n = j10;
    }

    public final long b() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52510r;
    }

    public final void c(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52510r != j10;
        this.f52510r = j10;
    }

    public final void d(boolean z5) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52507o != z5;
        this.f52507o = z5;
    }

    public final void e(long j10) {
        Preconditions.checkArgument(j10 >= 0);
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52501g != j10;
        this.f52501g = j10;
    }

    public final void f(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52493S != j10;
        this.f52493S = j10;
    }

    public final void g(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52494T != j10;
        this.f52494T = j10;
    }

    public final void h(long j10) {
        C4390i0 c4390i0 = this.f52495a;
        C4384g0 c4384g0 = c4390i0.f52674h;
        S s6 = c4390i0.f52673g;
        C4390i0.m(c4384g0);
        c4384g0.B();
        long j11 = this.f52501g + j10;
        String str = this.f52496b;
        if (j11 > 2147483647L) {
            C4390i0.m(s6);
            s6.f52431j.c(S.J(str), "Bundle index overflow. appId");
            j11 = (-1) + j10;
        }
        long j12 = this.f52480F + 1;
        if (j12 > 2147483647L) {
            C4390i0.m(s6);
            s6.f52431j.c(S.J(str), "Delivery index overflow. appId");
            j12 = 0;
        }
        this.f52492R = true;
        this.f52501g = j11;
        this.f52480F = j12;
    }

    public final void i(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52485K != j10;
        this.f52485K = j10;
    }

    public final void j(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52486L != j10;
        this.f52486L = j10;
    }

    public final void k(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52487M != j10;
        this.f52487M = j10;
    }

    public final void l(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52488N != j10;
        this.f52488N = j10;
    }

    public final void m(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52490P != j10;
        this.f52490P = j10;
    }

    public final void n(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52489O != j10;
        this.f52489O = j10;
    }

    public final boolean o() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52492R;
    }

    public final void p(int i10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52478D != i10;
        this.f52478D = i10;
    }

    public final void q(int i10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52479E != i10;
        this.f52479E = i10;
    }

    public final void r(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52480F != j10;
        this.f52480F = j10;
    }

    public final String s() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52481G;
    }

    public final int t() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52483I;
    }

    public final void u(long j10) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= this.f52484J != j10;
        this.f52484J = j10;
    }

    public final String v() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        String str = this.f52491Q;
        w(null);
        return str;
    }

    public final void w(String str) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        this.f52492R |= !Objects.equals(this.f52491Q, str);
        this.f52491Q = str;
    }

    public final Boolean x() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.f52509q;
    }

    public final void y(List list) {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        if (Objects.equals(this.f52511s, list)) {
            return;
        }
        this.f52492R = true;
        this.f52511s = list != null ? new ArrayList(list) : null;
    }

    public final boolean z() {
        C4384g0 c4384g0 = this.f52495a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        return this.u;
    }
}
