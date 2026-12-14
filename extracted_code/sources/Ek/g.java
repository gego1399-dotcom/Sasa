package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1206y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4298a;

    public g(Object obj) {
        this.f4298a = obj;
    }

    public abstract AbstractC0744z a(InterfaceC1206y interfaceC1206y);

    public Object b() {
        return this.f4298a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object b7 = b();
        g gVar = obj instanceof g ? (g) obj : null;
        return Intrinsics.areEqual(b7, gVar != null ? gVar.b() : null);
    }

    public final int hashCode() {
        Object b7 = b();
        if (b7 != null) {
            return b7.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
