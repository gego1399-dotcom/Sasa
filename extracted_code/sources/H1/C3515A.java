package h1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: h1.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3515A {

    /* renamed from: a, reason: collision with root package name */
    public final int f46016a;

    /* renamed from: b, reason: collision with root package name */
    public final s f46017b;

    /* renamed from: c, reason: collision with root package name */
    public final int f46018c;

    /* renamed from: d, reason: collision with root package name */
    public final r f46019d;

    public C3515A(int i10, s sVar, int i11, r rVar) {
        this.f46016a = i10;
        this.f46017b = sVar;
        this.f46018c = i11;
        this.f46019d = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3515A)) {
            return false;
        }
        C3515A c3515a = (C3515A) obj;
        return this.f46016a == c3515a.f46016a && Intrinsics.areEqual(this.f46017b, c3515a.f46017b) && this.f46018c == c3515a.f46018c && Intrinsics.areEqual(this.f46019d, c3515a.f46019d);
    }

    public final int hashCode() {
        return this.f46019d.f46061a.hashCode() + A.B.e(0, A.B.e(this.f46018c, ((this.f46016a * 31) + this.f46017b.f46071a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResourceFont(resId=");
        sb2.append(this.f46016a);
        sb2.append(", weight=");
        sb2.append(this.f46017b);
        sb2.append(", style=");
        int i10 = this.f46018c;
        sb2.append((Object) (i10 == 0 ? "Normal" : i10 == 1 ? "Italic" : "Invalid"));
        sb2.append(", loadingStrategy=Blocking)");
        return sb2.toString();
    }
}
