package Rj;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class B {

    /* renamed from: c, reason: collision with root package name */
    public static final B f14555c = new B(null, null);

    /* renamed from: a, reason: collision with root package name */
    public final C f14556a;

    /* renamed from: b, reason: collision with root package name */
    public final y f14557b;

    public B(C c2, y yVar) {
        String str;
        this.f14556a = c2;
        this.f14557b = yVar;
        if ((c2 == null) == (yVar == null)) {
            return;
        }
        if (c2 == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + c2 + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b7 = (B) obj;
        return this.f14556a == b7.f14556a && Intrinsics.areEqual(this.f14557b, b7.f14557b);
    }

    public final int hashCode() {
        C c2 = this.f14556a;
        int hashCode = (c2 == null ? 0 : c2.hashCode()) * 31;
        y yVar = this.f14557b;
        return hashCode + (yVar != null ? yVar.hashCode() : 0);
    }

    public final String toString() {
        C c2 = this.f14556a;
        int i10 = c2 == null ? -1 : A.f14554a[c2.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        y yVar = this.f14557b;
        if (i10 == 1) {
            return String.valueOf(yVar);
        }
        if (i10 == 2) {
            return "in " + yVar;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + yVar;
    }
}
