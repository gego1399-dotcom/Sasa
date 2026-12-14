package D8;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    public final int f3411a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3412b;

    public a(int i10, String message) {
        Intrinsics.d(message, "message");
        this.f3411a = i10;
        this.f3412b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3411a == aVar.f3411a && Intrinsics.areEqual(this.f3412b, aVar.f3412b);
    }

    public final int hashCode() {
        return this.f3412b.hashCode() + (Integer.hashCode(this.f3411a) * 31);
    }

    public final String toString() {
        return "Error(code=" + this.f3411a + ", message=" + this.f3412b + ")";
    }
}
