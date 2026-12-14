package d1;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2832c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f41660a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41661b;

    /* renamed from: c, reason: collision with root package name */
    public int f41662c;

    /* renamed from: d, reason: collision with root package name */
    public final String f41663d;

    public C2832c(Object obj, int i10, int i11, String str) {
        this.f41660a = obj;
        this.f41661b = i10;
        this.f41662c = i11;
        this.f41663d = str;
    }

    public final C2834e a(int i10) {
        int i11 = this.f41662c;
        if (i11 != Integer.MIN_VALUE) {
            i10 = i11;
        }
        if (!(i10 != Integer.MIN_VALUE)) {
            j1.a.b("Item.end should be set first");
        }
        return new C2834e(this.f41660a, this.f41661b, i10, this.f41663d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2832c)) {
            return false;
        }
        C2832c c2832c = (C2832c) obj;
        return Intrinsics.areEqual(this.f41660a, c2832c.f41660a) && this.f41661b == c2832c.f41661b && this.f41662c == c2832c.f41662c && Intrinsics.areEqual(this.f41663d, c2832c.f41663d);
    }

    public final int hashCode() {
        Object obj = this.f41660a;
        return this.f41663d.hashCode() + A.B.e(this.f41662c, A.B.e(this.f41661b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MutableRange(item=");
        sb2.append(this.f41660a);
        sb2.append(", start=");
        sb2.append(this.f41661b);
        sb2.append(", end=");
        sb2.append(this.f41662c);
        sb2.append(", tag=");
        return Rh.C.s(sb2, this.f41663d, ')');
    }

    public /* synthetic */ C2832c(InterfaceC2831b interfaceC2831b, int i10, int i11, String str, int i12) {
        this(interfaceC2831b, i10, (i12 & 4) != 0 ? LinearLayoutManager.INVALID_OFFSET : i11, (i12 & 8) != 0 ? "" : str);
    }
}
