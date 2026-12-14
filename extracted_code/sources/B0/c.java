package B0;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f1334a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1335b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1336c;

    public c(int i10, long j10, String str) {
        this.f1334a = str;
        this.f1335b = j10;
        this.f1336c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i10);

    public abstract float b(int i10);

    public boolean c() {
        return false;
    }

    public abstract long d(float f6, float f10, float f11);

    public abstract float e(float f6, float f10, float f11);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f1336c == cVar.f1336c && Intrinsics.areEqual(this.f1334a, cVar.f1334a)) {
            return b.a(this.f1335b, cVar.f1335b);
        }
        return false;
    }

    public abstract long f(float f6, float f10, float f11, float f12, c cVar);

    public int hashCode() {
        int hashCode = this.f1334a.hashCode() * 31;
        int i10 = b.f1333e;
        return B.f(hashCode, 31, this.f1335b) + this.f1336c;
    }

    public final String toString() {
        return this.f1334a + " (id=" + this.f1336c + ", model=" + ((Object) b.b(this.f1335b)) + ')';
    }
}
