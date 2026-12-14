package e0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final O.a f43714a;

    /* renamed from: b, reason: collision with root package name */
    public final O.a f43715b;

    /* renamed from: c, reason: collision with root package name */
    public final O.a f43716c;

    /* renamed from: d, reason: collision with root package name */
    public final O.a f43717d;

    /* renamed from: e, reason: collision with root package name */
    public final O.a f43718e;

    public o1() {
        O.f fVar = n1.f43705a;
        O.f fVar2 = n1.f43706b;
        O.f fVar3 = n1.f43707c;
        O.f fVar4 = n1.f43708d;
        O.f fVar5 = n1.f43709e;
        this.f43714a = fVar;
        this.f43715b = fVar2;
        this.f43716c = fVar3;
        this.f43717d = fVar4;
        this.f43718e = fVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return Intrinsics.areEqual(this.f43714a, o1Var.f43714a) && Intrinsics.areEqual(this.f43715b, o1Var.f43715b) && Intrinsics.areEqual(this.f43716c, o1Var.f43716c) && Intrinsics.areEqual(this.f43717d, o1Var.f43717d) && Intrinsics.areEqual(this.f43718e, o1Var.f43718e);
    }

    public final int hashCode() {
        return this.f43718e.hashCode() + ((this.f43717d.hashCode() + ((this.f43716c.hashCode() + ((this.f43715b.hashCode() + (this.f43714a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f43714a + ", small=" + this.f43715b + ", medium=" + this.f43716c + ", large=" + this.f43717d + ", extraLarge=" + this.f43718e + ')';
    }
}
