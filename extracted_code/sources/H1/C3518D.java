package h1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: h1.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3518D {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3530i f46021a;

    /* renamed from: b, reason: collision with root package name */
    public final s f46022b;

    /* renamed from: c, reason: collision with root package name */
    public final int f46023c;

    /* renamed from: d, reason: collision with root package name */
    public final int f46024d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f46025e;

    public C3518D(AbstractC3530i abstractC3530i, s sVar, int i10, int i11, Object obj) {
        this.f46021a = abstractC3530i;
        this.f46022b = sVar;
        this.f46023c = i10;
        this.f46024d = i11;
        this.f46025e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3518D)) {
            return false;
        }
        C3518D c3518d = (C3518D) obj;
        return Intrinsics.areEqual(this.f46021a, c3518d.f46021a) && Intrinsics.areEqual(this.f46022b, c3518d.f46022b) && this.f46023c == c3518d.f46023c && this.f46024d == c3518d.f46024d && Intrinsics.areEqual(this.f46025e, c3518d.f46025e);
    }

    public final int hashCode() {
        AbstractC3530i abstractC3530i = this.f46021a;
        int e10 = A.B.e(this.f46024d, A.B.e(this.f46023c, (((abstractC3530i == null ? 0 : abstractC3530i.hashCode()) * 31) + this.f46022b.f46071a) * 31, 31), 31);
        Object obj = this.f46025e;
        return e10 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f46021a);
        sb2.append(", fontWeight=");
        sb2.append(this.f46022b);
        sb2.append(", fontStyle=");
        String str = "Invalid";
        int i10 = this.f46023c;
        sb2.append((Object) (i10 == 0 ? "Normal" : i10 == 1 ? "Italic" : "Invalid"));
        sb2.append(", fontSynthesis=");
        int i11 = this.f46024d;
        if (i11 == 0) {
            str = "None";
        } else if (i11 == 1) {
            str = "Weight";
        } else if (i11 == 2) {
            str = "Style";
        } else if (i11 == 65535) {
            str = "All";
        }
        sb2.append((Object) str);
        sb2.append(", resourceLoaderCacheKey=");
        sb2.append(this.f46025e);
        sb2.append(')');
        return sb2.toString();
    }
}
