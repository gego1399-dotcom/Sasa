package aa;

import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

/* renamed from: aa.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1135a {

    /* renamed from: a, reason: collision with root package name */
    public final C1136b f19861a;

    /* renamed from: b, reason: collision with root package name */
    public final C1138d f19862b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4837r f19863c;

    public C1135a(C1136b c1136b, C1138d c1138d, InterfaceC4837r containerModifier) {
        Intrinsics.d(containerModifier, "containerModifier");
        this.f19861a = c1136b;
        this.f19862b = c1138d;
        this.f19863c = containerModifier;
    }

    public static C1135a a(C1135a c1135a, C1136b c1136b) {
        C1138d c1138d = c1135a.f19862b;
        InterfaceC4837r containerModifier = c1135a.f19863c;
        c1135a.getClass();
        Intrinsics.d(containerModifier, "containerModifier");
        return new C1135a(c1136b, c1138d, containerModifier);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135a)) {
            return false;
        }
        C1135a c1135a = (C1135a) obj;
        return Intrinsics.areEqual(this.f19861a, c1135a.f19861a) && Intrinsics.areEqual(this.f19862b, c1135a.f19862b) && Intrinsics.areEqual(this.f19863c, c1135a.f19863c);
    }

    public final int hashCode() {
        return this.f19863c.hashCode() + ((this.f19862b.hashCode() + (this.f19861a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "InputComponentViewStyle(inputFieldStyle=" + this.f19861a + ", errorMessageStyle=" + this.f19862b + ", containerModifier=" + this.f19863c + ")";
    }
}
