package Uj;

import Rj.InterfaceC0847c;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import Rj.InterfaceC0850f;
import Rj.InterfaceC0851g;
import Rj.InterfaceC0854j;
import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.AbstractC4081c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public class w0 extends kotlin.jvm.internal.x {
    public static F o(AbstractC4081c abstractC4081c) {
        InterfaceC0850f owner = abstractC4081c.getOwner();
        return owner instanceof F ? (F) owner : C0948e.f16308b;
    }

    @Override // kotlin.jvm.internal.x
    public final InterfaceC0851g a(kotlin.jvm.internal.h hVar) {
        return new H(o(hVar), hVar.getName(), hVar.getSignature(), hVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.x
    public final InterfaceC0848d b(Class cls) {
        return AbstractC0946c.a(cls);
    }

    @Override // kotlin.jvm.internal.x
    public final InterfaceC0850f c(String str, Class jClass) {
        C0947d c0947d = AbstractC0946c.f16298a;
        Intrinsics.d(jClass, "jClass");
        return (InterfaceC0850f) AbstractC0946c.f16299b.b(jClass);
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.y d(Rj.y yVar) {
        return Ol.d.o(yVar);
    }

    @Override // kotlin.jvm.internal.x
    public final InterfaceC0854j e(f0.C c2) {
        return new J(o(c2), c2.getName(), c2.getSignature(), c2.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.l f(kotlin.jvm.internal.m mVar) {
        return new L(o(mVar), mVar.getName(), mVar.getSignature(), mVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.s g(K.k kVar) {
        return new Y(o(kVar), kVar.getName(), kVar.getSignature(), kVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.u h(kotlin.jvm.internal.p pVar) {
        return new C0945b0(o(pVar), pVar.getName(), pVar.getSignature(), pVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.w i(kotlin.jvm.internal.q qVar) {
        return new e0(o(qVar), qVar.getName(), qVar.getSignature());
    }

    @Override // kotlin.jvm.internal.x
    public final String j(kotlin.jvm.internal.g gVar) {
        H b7;
        H G5 = AbstractC2083t.G(gVar);
        if (G5 == null || (b7 = A0.b(G5)) == null) {
            return super.j(gVar);
        }
        Bk.t tVar = x0.f16403a;
        return x0.c(b7.n());
    }

    @Override // kotlin.jvm.internal.x
    public final String k(Lambda lambda) {
        return j(lambda);
    }

    @Override // kotlin.jvm.internal.x
    public final void l(Rj.z zVar, List list) {
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.y m(InterfaceC0849e interfaceC0849e, List arguments, boolean z5) {
        if (!(interfaceC0849e instanceof kotlin.jvm.internal.d)) {
            return za.i.p(interfaceC0849e, arguments, z5, Collections.EMPTY_LIST);
        }
        Class jClass = ((kotlin.jvm.internal.d) interfaceC0849e).d();
        C0947d c0947d = AbstractC0946c.f16298a;
        Intrinsics.d(jClass, "jClass");
        Intrinsics.d(arguments, "arguments");
        if (arguments.isEmpty()) {
            return z5 ? (Rj.y) AbstractC0946c.f16301d.b(jClass) : (Rj.y) AbstractC0946c.f16300c.b(jClass);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) AbstractC0946c.f16302e.b(jClass);
        Pair pair = new Pair(arguments, Boolean.valueOf(z5));
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            n0 p10 = za.i.p(AbstractC0946c.a(jClass), arguments, z5, CollectionsKt.emptyList());
            Object putIfAbsent = concurrentHashMap.putIfAbsent(pair, p10);
            obj = putIfAbsent == null ? p10 : putIfAbsent;
        }
        return (Rj.y) obj;
    }

    @Override // kotlin.jvm.internal.x
    public final Rj.z n(InterfaceC0848d interfaceC0848d) {
        List<Rj.z> typeParameters;
        if (interfaceC0848d != null) {
            typeParameters = interfaceC0848d.getTypeParameters();
        } else {
            if (!(interfaceC0848d instanceof InterfaceC0847c)) {
                throw new IllegalArgumentException("Type parameter container must be a class or a callable: " + interfaceC0848d);
            }
            typeParameters = ((InterfaceC0847c) interfaceC0848d).getTypeParameters();
        }
        for (Rj.z zVar : typeParameters) {
            if (zVar.getName().equals("PluginConfigT")) {
                return zVar;
            }
        }
        throw new IllegalArgumentException("Type parameter PluginConfigT is not found in container: " + interfaceC0848d);
    }
}
