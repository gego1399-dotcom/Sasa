package He;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final Y f6349a;

    /* renamed from: b, reason: collision with root package name */
    public final C0421b f6350b;

    public P(Y y6, C0421b c0421b) {
        EnumC0433n enumC0433n = EnumC0433n.f6483b;
        this.f6349a = y6;
        this.f6350b = c0421b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p10 = (P) obj;
        EnumC0433n enumC0433n = EnumC0433n.f6483b;
        return Intrinsics.areEqual(this.f6349a, p10.f6349a) && Intrinsics.areEqual(this.f6350b, p10.f6350b);
    }

    public final int hashCode() {
        return this.f6350b.hashCode() + ((this.f6349a.hashCode() + (EnumC0433n.f6483b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + EnumC0433n.f6483b + ", sessionData=" + this.f6349a + ", applicationInfo=" + this.f6350b + ')';
    }
}
