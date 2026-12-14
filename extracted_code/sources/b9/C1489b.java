package b9;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: b9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1489b extends y {

    /* renamed from: c, reason: collision with root package name */
    public final String f22932c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1489b(String locale) {
        super(locale, null);
        Intrinsics.d(locale, "locale");
        this.f22932c = locale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1489b) && Intrinsics.areEqual(this.f22932c, ((C1489b) obj).f22932c);
    }

    public final int hashCode() {
        return this.f22932c.hashCode();
    }

    public final String toString() {
        return A.B.m("Customised(locale=", this.f22932c, ")");
    }
}
