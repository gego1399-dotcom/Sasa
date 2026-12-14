package W9;

import A.B;
import A0.C0076u;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final C0076u f17820a;

    /* renamed from: b, reason: collision with root package name */
    public final C0076u f17821b;

    /* renamed from: c, reason: collision with root package name */
    public final C0076u f17822c;

    /* renamed from: d, reason: collision with root package name */
    public final C0076u f17823d;

    /* renamed from: e, reason: collision with root package name */
    public final C0076u f17824e;

    /* renamed from: f, reason: collision with root package name */
    public final C0076u f17825f;

    /* renamed from: g, reason: collision with root package name */
    public final C0076u f17826g;

    /* renamed from: h, reason: collision with root package name */
    public final C0076u f17827h;

    /* renamed from: i, reason: collision with root package name */
    public final C0076u f17828i;

    /* renamed from: j, reason: collision with root package name */
    public final long f17829j;

    /* renamed from: k, reason: collision with root package name */
    public final C0076u f17830k;

    /* renamed from: l, reason: collision with root package name */
    public final C0076u f17831l;
    public final C0076u m;
    public final C0076u n;

    public f(C0076u c0076u, C0076u c0076u2, C0076u c0076u3, C0076u c0076u4, C0076u c0076u5, C0076u c0076u6, C0076u c0076u7, C0076u c0076u8, C0076u c0076u9, long j10, C0076u c0076u10, C0076u c0076u11, C0076u c0076u12, C0076u c0076u13) {
        this.f17820a = c0076u;
        this.f17821b = c0076u2;
        this.f17822c = c0076u3;
        this.f17823d = c0076u4;
        this.f17824e = c0076u5;
        this.f17825f = c0076u6;
        this.f17826g = c0076u7;
        this.f17827h = c0076u8;
        this.f17828i = c0076u9;
        this.f17829j = j10;
        this.f17830k = c0076u10;
        this.f17831l = c0076u11;
        this.m = c0076u12;
        this.n = c0076u13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f17820a, fVar.f17820a) && Intrinsics.areEqual(this.f17821b, fVar.f17821b) && Intrinsics.areEqual(this.f17822c, fVar.f17822c) && Intrinsics.areEqual(this.f17823d, fVar.f17823d) && Intrinsics.areEqual(this.f17824e, fVar.f17824e) && Intrinsics.areEqual(this.f17825f, fVar.f17825f) && Intrinsics.areEqual(this.f17826g, fVar.f17826g) && Intrinsics.areEqual(this.f17827h, fVar.f17827h) && Intrinsics.areEqual(this.f17828i, fVar.f17828i) && C0076u.c(this.f17829j, fVar.f17829j) && Intrinsics.areEqual(this.f17830k, fVar.f17830k) && Intrinsics.areEqual(this.f17831l, fVar.f17831l) && Intrinsics.areEqual(this.m, fVar.m) && Intrinsics.areEqual(this.n, fVar.n);
    }

    public final int hashCode() {
        C0076u c0076u = this.f17820a;
        int hashCode = (c0076u == null ? 0 : Long.hashCode(c0076u.f328a)) * 31;
        C0076u c0076u2 = this.f17821b;
        int hashCode2 = (hashCode + (c0076u2 == null ? 0 : Long.hashCode(c0076u2.f328a))) * 31;
        C0076u c0076u3 = this.f17822c;
        int hashCode3 = (hashCode2 + (c0076u3 == null ? 0 : Long.hashCode(c0076u3.f328a))) * 31;
        C0076u c0076u4 = this.f17823d;
        int hashCode4 = (hashCode3 + (c0076u4 == null ? 0 : Long.hashCode(c0076u4.f328a))) * 31;
        C0076u c0076u5 = this.f17824e;
        int hashCode5 = (hashCode4 + (c0076u5 == null ? 0 : Long.hashCode(c0076u5.f328a))) * 31;
        C0076u c0076u6 = this.f17825f;
        int hashCode6 = (hashCode5 + (c0076u6 == null ? 0 : Long.hashCode(c0076u6.f328a))) * 31;
        C0076u c0076u7 = this.f17826g;
        int hashCode7 = (hashCode6 + (c0076u7 == null ? 0 : Long.hashCode(c0076u7.f328a))) * 31;
        C0076u c0076u8 = this.f17827h;
        int hashCode8 = (hashCode7 + (c0076u8 == null ? 0 : Long.hashCode(c0076u8.f328a))) * 31;
        C0076u c0076u9 = this.f17828i;
        int hashCode9 = (hashCode8 + (c0076u9 == null ? 0 : Long.hashCode(c0076u9.f328a))) * 31;
        int i10 = C0076u.f327i;
        int f6 = B.f(hashCode9, 31, this.f17829j);
        C0076u c0076u10 = this.f17830k;
        int hashCode10 = (f6 + (c0076u10 == null ? 0 : Long.hashCode(c0076u10.f328a))) * 31;
        C0076u c0076u11 = this.f17831l;
        int hashCode11 = (hashCode10 + (c0076u11 == null ? 0 : Long.hashCode(c0076u11.f328a))) * 31;
        C0076u c0076u12 = this.m;
        int hashCode12 = (hashCode11 + (c0076u12 == null ? 0 : Long.hashCode(c0076u12.f328a))) * 31;
        C0076u c0076u13 = this.n;
        return hashCode12 + (c0076u13 != null ? Long.hashCode(c0076u13.f328a) : 0);
    }

    public final String toString() {
        return "InputFieldColors(textColor=" + this.f17820a + ", placeholderColor=" + this.f17821b + ", focusedLabelColor=" + this.f17822c + ", unfocusedLabelColor=" + this.f17823d + ", disabledLabelColor=" + this.f17824e + ", focusedIndicatorColor=" + this.f17825f + ", unfocusedIndicatorColor=" + this.f17826g + ", disabledIndicatorColor=" + this.f17827h + ", errorIndicatorColor=" + this.f17828i + ", containerColor=" + C0076u.i(this.f17829j) + ", cursorColor=" + this.f17830k + ", errorCursorColor=" + this.f17831l + ", cursorHandleColor=" + this.m + ", cursorHighlightColor=" + this.n + ")";
    }
}
