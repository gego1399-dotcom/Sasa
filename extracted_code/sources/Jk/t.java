package Jk;

import A.D;
import Qk.X;
import Qk.a0;
import ak.InterfaceC1172P;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class t implements o {

    /* renamed from: b, reason: collision with root package name */
    public final o f8595b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f8596c;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f8597d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f8598e;

    /* renamed from: f, reason: collision with root package name */
    public final Lazy f8599f;

    public t(o workerScope, a0 givenSubstitutor) {
        Intrinsics.d(workerScope, "workerScope");
        Intrinsics.d(givenSubstitutor, "givenSubstitutor");
        this.f8595b = workerScope;
        this.f8596c = LazyKt.lazy(new D(7, givenSubstitutor));
        X f6 = givenSubstitutor.f();
        Intrinsics.c(f6, "givenSubstitutor.substitution");
        this.f8597d = new a0(AbstractC2093y.J(f6));
        this.f8599f = LazyKt.lazy(new D(6, this));
    }

    @Override // Jk.o
    public final Set a() {
        return this.f8595b.a();
    }

    @Override // Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        InterfaceC1188g b7 = this.f8595b.b(name, location);
        if (b7 != null) {
            return (InterfaceC1188g) h(b7);
        }
        return null;
    }

    @Override // Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return i(this.f8595b.c(name, bVar));
    }

    @Override // Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return i(this.f8595b.d(name, bVar));
    }

    @Override // Jk.q
    public final Collection e(f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        return (Collection) this.f8599f.getValue();
    }

    @Override // Jk.o
    public final Set f() {
        return this.f8595b.f();
    }

    @Override // Jk.o
    public final Set g() {
        return this.f8595b.g();
    }

    public final InterfaceC1191j h(InterfaceC1191j interfaceC1191j) {
        a0 a0Var = this.f8597d;
        if (a0Var.f13018a.e()) {
            return interfaceC1191j;
        }
        if (this.f8598e == null) {
            this.f8598e = new HashMap();
        }
        HashMap hashMap = this.f8598e;
        Intrinsics.checkNotNull(hashMap);
        Object obj = hashMap.get(interfaceC1191j);
        if (obj == null) {
            if (!(interfaceC1191j instanceof InterfaceC1172P)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC1191j).toString());
            }
            obj = ((InterfaceC1172P) interfaceC1191j).c(a0Var);
            if (obj == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC1191j + " substitution fails");
            }
            hashMap.put(interfaceC1191j, obj);
        }
        return (InterfaceC1191j) obj;
    }

    public final Collection i(Collection collection) {
        if (this.f8597d.f13018a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((InterfaceC1191j) it.next()));
        }
        return linkedHashSet;
    }
}
