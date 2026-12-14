package u9;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC4916c f55447a;

    /* renamed from: b, reason: collision with root package name */
    public final int f55448b;

    /* renamed from: c, reason: collision with root package name */
    public final String f55449c;

    public e(EnumC4916c enumC4916c, int i10, String str) {
        this.f55447a = enumC4916c;
        this.f55448b = i10;
        this.f55449c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f55447a == eVar.f55447a && this.f55448b == eVar.f55448b && Intrinsics.areEqual(this.f55449c, eVar.f55449c);
    }

    public final int hashCode() {
        return this.f55449c.hashCode() + B.e(this.f55448b, this.f55447a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WebViewError(type=");
        sb2.append(this.f55447a);
        sb2.append(", code=");
        sb2.append(this.f55448b);
        sb2.append(", description=");
        return B.q(sb2, this.f55449c, ")");
    }
}
