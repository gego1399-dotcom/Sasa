package z2;

import android.net.Uri;
import hd.l0;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: q, reason: collision with root package name */
    public static final Object f58790q = new Object();

    /* renamed from: r, reason: collision with root package name */
    public static final C5398y f58791r;

    /* renamed from: b, reason: collision with root package name */
    public Object f58793b;

    /* renamed from: d, reason: collision with root package name */
    public Object f58795d;

    /* renamed from: e, reason: collision with root package name */
    public long f58796e;

    /* renamed from: f, reason: collision with root package name */
    public long f58797f;

    /* renamed from: g, reason: collision with root package name */
    public long f58798g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f58799h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f58800i;

    /* renamed from: j, reason: collision with root package name */
    public C5394u f58801j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f58802k;

    /* renamed from: l, reason: collision with root package name */
    public long f58803l;
    public long m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f58804o;

    /* renamed from: p, reason: collision with root package name */
    public long f58805p;

    /* renamed from: a, reason: collision with root package name */
    public Object f58792a = f58790q;

    /* renamed from: c, reason: collision with root package name */
    public C5398y f58794c = f58791r;

    static {
        C5391q c5391q = new C5391q();
        hd.F f6 = hd.J.f46228b;
        l0 l0Var = l0.f46302e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f46302e;
        C5393t c5393t = new C5393t();
        C5396w c5396w = C5396w.f58970a;
        Uri uri = Uri.EMPTY;
        f58791r = new C5398y("androidx.media3.common.Timeline", new C5392s(c5391q), uri != null ? new C5395v(uri, null, null, list, null, l0Var2, -9223372036854775807L) : null, new C5394u(c5393t), C5373B.f58735B, c5396w);
        j0.f.q(1, 2, 3, 4, 5);
        j0.f.q(6, 7, 8, 9, 10);
        C2.P.L(11);
        C2.P.L(12);
        C2.P.L(13);
    }

    public final boolean a() {
        return this.f58801j != null;
    }

    public final void b(C5398y c5398y, Object obj, long j10, long j11, long j12, boolean z5, boolean z6, C5394u c5394u, long j13, long j14, int i10, long j15) {
        this.f58792a = f58790q;
        this.f58794c = c5398y != null ? c5398y : f58791r;
        if (c5398y != null) {
            C5395v c5395v = c5398y.f58972b;
        }
        this.f58793b = null;
        this.f58795d = obj;
        this.f58796e = j10;
        this.f58797f = j11;
        this.f58798g = j12;
        this.f58799h = z5;
        this.f58800i = z6;
        this.f58801j = c5394u;
        this.f58803l = j13;
        this.m = j14;
        this.n = 0;
        this.f58804o = i10;
        this.f58805p = j15;
        this.f58802k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !P.class.equals(obj.getClass())) {
            return false;
        }
        P p10 = (P) obj;
        return Objects.equals(this.f58792a, p10.f58792a) && Objects.equals(this.f58794c, p10.f58794c) && Objects.equals(this.f58795d, p10.f58795d) && Objects.equals(this.f58801j, p10.f58801j) && this.f58796e == p10.f58796e && this.f58797f == p10.f58797f && this.f58798g == p10.f58798g && this.f58799h == p10.f58799h && this.f58800i == p10.f58800i && this.f58802k == p10.f58802k && this.f58803l == p10.f58803l && this.m == p10.m && this.n == p10.n && this.f58804o == p10.f58804o && this.f58805p == p10.f58805p;
    }

    public final int hashCode() {
        int hashCode = (this.f58794c.hashCode() + ((this.f58792a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f58795d;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C5394u c5394u = this.f58801j;
        int hashCode3 = (hashCode2 + (c5394u != null ? c5394u.hashCode() : 0)) * 31;
        long j10 = this.f58796e;
        int i10 = (hashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f58797f;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f58798g;
        int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f58799h ? 1 : 0)) * 31) + (this.f58800i ? 1 : 0)) * 31) + (this.f58802k ? 1 : 0)) * 31;
        long j13 = this.f58803l;
        int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.m;
        int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.n) * 31) + this.f58804o) * 31;
        long j15 = this.f58805p;
        return i14 + ((int) (j15 ^ (j15 >>> 32)));
    }
}
