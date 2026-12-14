package Kk;

import Qk.AbstractC0744z;
import Qk.F;
import ak.InterfaceC1186e;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1186e f9274a;

    public c(InterfaceC1186e interfaceC1186e) {
        this.f9274a = interfaceC1186e;
    }

    public final boolean equals(Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return Intrinsics.areEqual(this.f9274a, cVar != null ? cVar.f9274a : null);
    }

    @Override // Kk.d
    public final AbstractC0744z getType() {
        F m = this.f9274a.m();
        Intrinsics.c(m, "classDescriptor.defaultType");
        return m;
    }

    public final int hashCode() {
        return this.f9274a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        F m = this.f9274a.m();
        Intrinsics.c(m, "classDescriptor.defaultType");
        sb2.append(m);
        sb2.append('}');
        return sb2.toString();
    }
}
