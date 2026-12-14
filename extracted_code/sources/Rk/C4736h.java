package rk;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rk.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4736h {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC4735g f54658a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54659b;

    public C4736h(EnumC4735g enumC4735g) {
        this.f54658a = enumC4735g;
        this.f54659b = false;
    }

    public static C4736h a(C4736h c4736h, EnumC4735g qualifier, boolean z5, int i10) {
        if ((i10 & 1) != 0) {
            qualifier = c4736h.f54658a;
        }
        if ((i10 & 2) != 0) {
            z5 = c4736h.f54659b;
        }
        c4736h.getClass();
        Intrinsics.d(qualifier, "qualifier");
        return new C4736h(qualifier, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4736h)) {
            return false;
        }
        C4736h c4736h = (C4736h) obj;
        return this.f54658a == c4736h.f54658a && this.f54659b == c4736h.f54659b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f54658a.hashCode() * 31;
        boolean z5 = this.f54659b;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return hashCode + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f54658a);
        sb2.append(", isForWarningOnly=");
        return AbstractC0032a.h(sb2, this.f54659b, ')');
    }

    public C4736h(EnumC4735g enumC4735g, boolean z5) {
        this.f54658a = enumC4735g;
        this.f54659b = z5;
    }
}
