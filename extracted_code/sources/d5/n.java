package d5;

import b5.AbstractC1474j;
import g0.AbstractC3328c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n extends f {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1474j f41844a;

    /* renamed from: b, reason: collision with root package name */
    public final String f41845b;

    /* renamed from: c, reason: collision with root package name */
    public final int f41846c;

    public n(AbstractC1474j abstractC1474j, String str, int i10) {
        this.f41844a = abstractC1474j;
        this.f41845b = str;
        this.f41846c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f41844a, nVar.f41844a) && Intrinsics.areEqual(this.f41845b, nVar.f41845b) && this.f41846c == nVar.f41846c;
    }

    public final int hashCode() {
        int hashCode = this.f41844a.hashCode() * 31;
        String str = this.f41845b;
        return AbstractC3328c.d(this.f41846c) + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }
}
