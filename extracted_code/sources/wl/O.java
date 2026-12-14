package wl;

import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class O implements Rj.y {

    /* renamed from: a, reason: collision with root package name */
    public final Rj.y f57171a;

    public O(Rj.y origin) {
        Intrinsics.d(origin, "origin");
        this.f57171a = origin;
    }

    @Override // Rj.y
    public final boolean a() {
        return this.f57171a.a();
    }

    @Override // Rj.y
    public final InterfaceC0849e b() {
        return this.f57171a.b();
    }

    @Override // Rj.y
    public final List e() {
        return this.f57171a.e();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        O o3 = obj instanceof O ? (O) obj : null;
        Rj.y yVar = o3 != null ? o3.f57171a : null;
        Rj.y yVar2 = this.f57171a;
        if (!Intrinsics.areEqual(yVar2, yVar)) {
            return false;
        }
        InterfaceC0849e b7 = yVar2.b();
        if (b7 instanceof InterfaceC0848d) {
            Rj.y yVar3 = obj instanceof Rj.y ? (Rj.y) obj : null;
            InterfaceC0849e b8 = yVar3 != null ? yVar3.b() : null;
            if (b8 != null && (b8 instanceof InterfaceC0848d)) {
                return Intrinsics.areEqual(A2.k.A((InterfaceC0848d) b7), A2.k.A((InterfaceC0848d) b8));
            }
        }
        return false;
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        return this.f57171a.getAnnotations();
    }

    public final int hashCode() {
        return this.f57171a.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f57171a;
    }
}
