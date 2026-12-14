package G0;

import A.AbstractC0032a;
import A0.C0076u;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: G0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0397f {

    /* renamed from: k, reason: collision with root package name */
    public static int f5372k;

    /* renamed from: l, reason: collision with root package name */
    public static final E6.v f5373l = new E6.v(8);

    /* renamed from: a, reason: collision with root package name */
    public final String f5374a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5375b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5376c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5377d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5378e;

    /* renamed from: f, reason: collision with root package name */
    public final I f5379f;

    /* renamed from: g, reason: collision with root package name */
    public final long f5380g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5381h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f5382i;

    /* renamed from: j, reason: collision with root package name */
    public final int f5383j;

    public C0397f(String str, float f6, float f10, float f11, float f12, I i10, long j10, int i11, boolean z5) {
        int i12;
        synchronized (f5373l) {
            i12 = f5372k;
            f5372k = i12 + 1;
        }
        this.f5374a = str;
        this.f5375b = f6;
        this.f5376c = f10;
        this.f5377d = f11;
        this.f5378e = f12;
        this.f5379f = i10;
        this.f5380g = j10;
        this.f5381h = i11;
        this.f5382i = z5;
        this.f5383j = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0397f)) {
            return false;
        }
        C0397f c0397f = (C0397f) obj;
        return Intrinsics.areEqual(this.f5374a, c0397f.f5374a) && q1.i.a(this.f5375b, c0397f.f5375b) && q1.i.a(this.f5376c, c0397f.f5376c) && this.f5377d == c0397f.f5377d && this.f5378e == c0397f.f5378e && Intrinsics.areEqual(this.f5379f, c0397f.f5379f) && C0076u.c(this.f5380g, c0397f.f5380g) && this.f5381h == c0397f.f5381h && this.f5382i == c0397f.f5382i;
    }

    public final int hashCode() {
        int hashCode = (this.f5379f.hashCode() + AbstractC0032a.c(this.f5378e, AbstractC0032a.c(this.f5377d, AbstractC0032a.c(this.f5376c, AbstractC0032a.c(this.f5375b, this.f5374a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i10 = C0076u.f327i;
        return Boolean.hashCode(this.f5382i) + A.B.e(this.f5381h, A.B.f(hashCode, 31, this.f5380g), 31);
    }
}
