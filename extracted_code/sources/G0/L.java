package G0;

import A.AbstractC0032a;
import A0.AbstractC0073q;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class L extends K {

    /* renamed from: a, reason: collision with root package name */
    public final String f5316a;

    /* renamed from: b, reason: collision with root package name */
    public final List f5317b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5318c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0073q f5319d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5320e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0073q f5321f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5322g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5323h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5324i;

    /* renamed from: j, reason: collision with root package name */
    public final int f5325j;

    /* renamed from: k, reason: collision with root package name */
    public final float f5326k;

    /* renamed from: l, reason: collision with root package name */
    public final float f5327l;
    public final float m;
    public final float n;

    public L(float f6, float f10, float f11, float f12, float f13, float f14, float f15, int i10, int i11, int i12, AbstractC0073q abstractC0073q, AbstractC0073q abstractC0073q2, String str, List list) {
        this.f5316a = str;
        this.f5317b = list;
        this.f5318c = i10;
        this.f5319d = abstractC0073q;
        this.f5320e = f6;
        this.f5321f = abstractC0073q2;
        this.f5322g = f10;
        this.f5323h = f11;
        this.f5324i = i11;
        this.f5325j = i12;
        this.f5326k = f12;
        this.f5327l = f13;
        this.m = f14;
        this.n = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            L l10 = (L) obj;
            return Intrinsics.areEqual(this.f5316a, l10.f5316a) && Intrinsics.areEqual(this.f5319d, l10.f5319d) && this.f5320e == l10.f5320e && Intrinsics.areEqual(this.f5321f, l10.f5321f) && this.f5322g == l10.f5322g && this.f5323h == l10.f5323h && this.f5324i == l10.f5324i && this.f5325j == l10.f5325j && this.f5326k == l10.f5326k && this.f5327l == l10.f5327l && this.m == l10.m && this.n == l10.n && this.f5318c == l10.f5318c && Intrinsics.areEqual(this.f5317b, l10.f5317b);
        }
        return false;
    }

    public final int hashCode() {
        int g8 = A.B.g(this.f5316a.hashCode() * 31, 31, this.f5317b);
        AbstractC0073q abstractC0073q = this.f5319d;
        int c2 = AbstractC0032a.c(this.f5320e, (g8 + (abstractC0073q != null ? abstractC0073q.hashCode() : 0)) * 31, 31);
        AbstractC0073q abstractC0073q2 = this.f5321f;
        return Integer.hashCode(this.f5318c) + AbstractC0032a.c(this.n, AbstractC0032a.c(this.m, AbstractC0032a.c(this.f5327l, AbstractC0032a.c(this.f5326k, A.B.e(this.f5325j, A.B.e(this.f5324i, AbstractC0032a.c(this.f5323h, AbstractC0032a.c(this.f5322g, (c2 + (abstractC0073q2 != null ? abstractC0073q2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
