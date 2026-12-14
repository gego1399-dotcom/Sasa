package S4;

import A.AbstractC0032a;
import A.B;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15001a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15002b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15003c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15004d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15005e;

    public e(boolean z5, boolean z6, boolean z10, boolean z11, boolean z12) {
        this.f15001a = z5;
        this.f15002b = z6;
        this.f15003c = z10;
        this.f15004d = z11;
        this.f15005e = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f15001a == eVar.f15001a && this.f15002b == eVar.f15002b && this.f15003c == eVar.f15003c && this.f15004d == eVar.f15004d && this.f15005e == eVar.f15005e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15005e) + B.h(B.h(B.h(Boolean.hashCode(this.f15001a) * 31, 31, this.f15002b), 31, this.f15003c), 31, this.f15004d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f15001a);
        sb2.append(", isValidated=");
        sb2.append(this.f15002b);
        sb2.append(", isMetered=");
        sb2.append(this.f15003c);
        sb2.append(", isNotRoaming=");
        sb2.append(this.f15004d);
        sb2.append(", isBlocked=");
        return AbstractC0032a.h(sb2, this.f15005e, ')');
    }
}
