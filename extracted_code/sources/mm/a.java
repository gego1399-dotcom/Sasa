package mm;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f52112a;

    public a(String str) {
        this.f52112a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f52112a, ((a) obj).f52112a);
    }

    public final int hashCode() {
        return this.f52112a.hashCode();
    }

    public final String toString() {
        return this.f52112a;
    }
}
