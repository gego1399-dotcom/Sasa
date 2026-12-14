package Gl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0406c {
    public static final C0406c n = new C0406c(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* renamed from: o, reason: collision with root package name */
    public static final C0406c f5896o;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5897a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5898b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5899c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5900d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5901e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5902f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5903g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5904h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5905i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f5906j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f5907k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f5908l;
    public String m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Intrinsics.d(timeUnit, "timeUnit");
        long seconds = timeUnit.toSeconds(Integer.MAX_VALUE);
        f5896o = new C0406c(false, false, -1, -1, false, false, false, seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE, -1, true, false, false, null);
    }

    public C0406c(boolean z5, boolean z6, int i10, int i11, boolean z10, boolean z11, boolean z12, int i12, int i13, boolean z13, boolean z14, boolean z15, String str) {
        this.f5897a = z5;
        this.f5898b = z6;
        this.f5899c = i10;
        this.f5900d = i11;
        this.f5901e = z10;
        this.f5902f = z11;
        this.f5903g = z12;
        this.f5904h = i12;
        this.f5905i = i13;
        this.f5906j = z13;
        this.f5907k = z14;
        this.f5908l = z15;
        this.m = str;
    }

    public final String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f5897a) {
            sb2.append("no-cache, ");
        }
        if (this.f5898b) {
            sb2.append("no-store, ");
        }
        int i10 = this.f5899c;
        if (i10 != -1) {
            sb2.append("max-age=");
            sb2.append(i10);
            sb2.append(", ");
        }
        int i11 = this.f5900d;
        if (i11 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i11);
            sb2.append(", ");
        }
        if (this.f5901e) {
            sb2.append("private, ");
        }
        if (this.f5902f) {
            sb2.append("public, ");
        }
        if (this.f5903g) {
            sb2.append("must-revalidate, ");
        }
        int i12 = this.f5904h;
        if (i12 != -1) {
            sb2.append("max-stale=");
            sb2.append(i12);
            sb2.append(", ");
        }
        int i13 = this.f5905i;
        if (i13 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i13);
            sb2.append(", ");
        }
        if (this.f5906j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f5907k) {
            sb2.append("no-transform, ");
        }
        if (this.f5908l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        this.m = sb3;
        return sb3;
    }
}
