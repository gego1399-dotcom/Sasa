package fh;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final j f44752a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f44753b;

    public k(j jVar) {
        this.f44752a = jVar;
        this.f44753b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f44752a == kVar.f44752a && Intrinsics.areEqual(this.f44753b, kVar.f44753b);
    }

    public final int hashCode() {
        int hashCode = this.f44752a.hashCode() * 31;
        Throwable th2 = this.f44753b;
        return hashCode + (th2 == null ? 0 : th2.hashCode());
    }

    public final String toString() {
        return "Result(outcome=" + this.f44752a + ", error=" + this.f44753b + ")";
    }

    public k(j jVar, Throwable th2) {
        this.f44752a = jVar;
        this.f44753b = th2;
    }
}
