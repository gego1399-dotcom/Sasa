package R2;

import P4.y;
import android.net.Uri;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f13281a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f13282b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f13283c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13284d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13285e;

    /* renamed from: f, reason: collision with root package name */
    public final long f13286f;

    /* renamed from: g, reason: collision with root package name */
    public final long f13287g;

    /* renamed from: h, reason: collision with root package name */
    public final List f13288h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f13289i;

    /* renamed from: j, reason: collision with root package name */
    public final long f13290j;

    /* renamed from: k, reason: collision with root package name */
    public final long f13291k;

    /* renamed from: l, reason: collision with root package name */
    public final J f13292l;
    public final J m;
    public final l0 n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f13293o;

    /* renamed from: p, reason: collision with root package name */
    public final String f13294p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13295q;

    /* renamed from: r, reason: collision with root package name */
    public final long f13296r;

    /* renamed from: s, reason: collision with root package name */
    public final long f13297s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13298t;

    public f(String str, Uri uri, Uri uri2, long j10, long j11, long j12, long j13, ArrayList arrayList, boolean z5, long j14, long j15, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z6, String str2, String str3, long j16, long j17, String str4) {
        y.k((uri == null || uri2 == null) && !(uri == null && uri2 == null));
        this.f13281a = str;
        this.f13282b = uri;
        this.f13283c = uri2;
        this.f13284d = j10;
        this.f13285e = j11;
        this.f13286f = j12;
        this.f13287g = j13;
        this.f13288h = arrayList;
        this.f13289i = z5;
        this.f13290j = j14;
        this.f13291k = j15;
        this.f13292l = J.D(arrayList2);
        this.m = J.D(arrayList3);
        this.n = J.L(new I3.d(7), arrayList4);
        this.f13293o = z6;
        this.f13294p = str2;
        this.f13295q = str3;
        this.f13296r = j16;
        this.f13297s = j17;
        this.f13298t = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13284d == fVar.f13284d && this.f13285e == fVar.f13285e && this.f13286f == fVar.f13286f && this.f13287g == fVar.f13287g && this.f13289i == fVar.f13289i && this.f13290j == fVar.f13290j && this.f13291k == fVar.f13291k && this.f13293o == fVar.f13293o && this.f13296r == fVar.f13296r && this.f13297s == fVar.f13297s && Objects.equals(this.f13281a, fVar.f13281a) && Objects.equals(this.f13282b, fVar.f13282b) && Objects.equals(this.f13283c, fVar.f13283c) && Objects.equals(this.f13288h, fVar.f13288h) && Objects.equals(this.f13292l, fVar.f13292l) && Objects.equals(this.m, fVar.m) && Objects.equals(this.n, fVar.n) && Objects.equals(this.f13294p, fVar.f13294p) && Objects.equals(this.f13295q, fVar.f13295q) && Objects.equals(this.f13298t, fVar.f13298t);
    }

    public final int hashCode() {
        return Objects.hash(this.f13281a, this.f13282b, this.f13283c, Long.valueOf(this.f13284d), Long.valueOf(this.f13285e), Long.valueOf(this.f13286f), Long.valueOf(this.f13287g), this.f13288h, Boolean.valueOf(this.f13289i), Long.valueOf(this.f13290j), Long.valueOf(this.f13291k), this.f13292l, this.m, this.n, Boolean.valueOf(this.f13293o), this.f13294p, this.f13295q, Long.valueOf(this.f13296r), Long.valueOf(this.f13297s), this.f13298t);
    }
}
