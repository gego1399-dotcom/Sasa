package Sk;

import Rh.C;
import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class j extends e {
    @Override // Sk.e, Jk.o
    public final Set a() {
        throw new IllegalStateException();
    }

    @Override // Sk.e, Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        throw new IllegalStateException(this.f15113b + ", required name: " + name);
    }

    @Override // Sk.e, Jk.o
    public final /* bridge */ /* synthetic */ Collection c(C5435f c5435f, ik.b bVar) {
        c(c5435f, bVar);
        throw null;
    }

    @Override // Sk.e, Jk.o
    public final /* bridge */ /* synthetic */ Collection d(C5435f c5435f, ik.b bVar) {
        d(c5435f, bVar);
        throw null;
    }

    @Override // Sk.e, Jk.q
    public final Collection e(Jk.f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        throw new IllegalStateException(this.f15113b);
    }

    @Override // Sk.e, Jk.o
    public final Set f() {
        throw new IllegalStateException();
    }

    @Override // Sk.e, Jk.o
    public final Set g() {
        throw new IllegalStateException();
    }

    @Override // Sk.e
    /* renamed from: h */
    public final Set d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        throw new IllegalStateException(this.f15113b + ", required name: " + name);
    }

    @Override // Sk.e
    /* renamed from: i */
    public final Set c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        throw new IllegalStateException(this.f15113b + ", required name: " + name);
    }

    @Override // Sk.e
    public final String toString() {
        return C.s(new StringBuilder("ThrowingScope{"), this.f15113b, '}');
    }
}
