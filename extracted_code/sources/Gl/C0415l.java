package Gl;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0415l {

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f5945j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f5946k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f5947l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    public final String f5948a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5949b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5950c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5951d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5952e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5953f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5954g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f5955h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f5956i;

    public C0415l(String str, String str2, long j10, String str3, String str4, boolean z5, boolean z6, boolean z10, boolean z11) {
        this.f5948a = str;
        this.f5949b = str2;
        this.f5950c = j10;
        this.f5951d = str3;
        this.f5952e = str4;
        this.f5953f = z5;
        this.f5954g = z6;
        this.f5955h = z10;
        this.f5956i = z11;
    }

    public final String a() {
        return this.f5948a;
    }

    public final String b() {
        return this.f5949b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0415l)) {
            return false;
        }
        C0415l c0415l = (C0415l) obj;
        return Intrinsics.areEqual(c0415l.f5948a, this.f5948a) && Intrinsics.areEqual(c0415l.f5949b, this.f5949b) && c0415l.f5950c == this.f5950c && Intrinsics.areEqual(c0415l.f5951d, this.f5951d) && Intrinsics.areEqual(c0415l.f5952e, this.f5952e) && c0415l.f5953f == this.f5953f && c0415l.f5954g == this.f5954g && c0415l.f5955h == this.f5955h && c0415l.f5956i == this.f5956i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5956i) + A.B.h(A.B.h(A.B.h(Rh.C.e(Rh.C.e(A.B.f(Rh.C.e(Rh.C.e(527, 31, this.f5948a), 31, this.f5949b), 31, this.f5950c), 31, this.f5951d), 31, this.f5952e), 31, this.f5953f), 31, this.f5954g), 31, this.f5955h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f5948a);
        sb2.append('=');
        sb2.append(this.f5949b);
        if (this.f5955h) {
            long j10 = this.f5950c;
            if (j10 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String format = ((DateFormat) Ll.c.f9896a.get()).format(new Date(j10));
                Intrinsics.c(format, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(format);
            }
        }
        if (!this.f5956i) {
            sb2.append("; domain=");
            sb2.append(this.f5951d);
        }
        sb2.append("; path=");
        sb2.append(this.f5952e);
        if (this.f5953f) {
            sb2.append("; secure");
        }
        if (this.f5954g) {
            sb2.append("; httponly");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString()");
        return sb3;
    }
}
