package Uj;

import B.V0;
import Qk.C0734o;
import ak.C1171O;
import ck.C1662a;
import ck.InterfaceC1663b;
import ck.InterfaceC1665d;
import dc.C2912h0;
import dc.C2914i0;
import dk.C3001A;
import dk.C3016l;
import fk.C3318b;
import gk.AbstractC3410e;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import jk.C3975d;
import jk.C3988q;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import mk.C4328b;
import mk.C4330d;
import rk.C4731c;
import sk.C4809e;
import sk.C4810f;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f16378a = new ConcurrentHashMap();

    public static final fk.f a(Class cls) {
        InterfaceC1663b interfaceC1663b;
        InterfaceC1665d interfaceC1665d;
        Intrinsics.d(cls, "<this>");
        ClassLoader d7 = AbstractC3410e.d(cls);
        B0 b0 = new B0(d7);
        ConcurrentHashMap concurrentHashMap = f16378a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(b0);
        if (weakReference != null) {
            fk.f fVar = (fk.f) weakReference.get();
            if (fVar != null) {
                return fVar;
            }
            concurrentHashMap.remove(b0, weakReference);
        }
        C3318b c3318b = new C3318b(d7);
        ClassLoader classLoader = Unit.class.getClassLoader();
        Intrinsics.c(classLoader, "Unit::class.java.classLoader");
        C3318b c3318b2 = new C3318b(classLoader);
        C3318b c3318b3 = new C3318b(d7);
        String moduleName = "runtime module for " + d7;
        fk.e eVar = fk.e.f44783b;
        fk.e eVar2 = fk.e.f44784c;
        Intrinsics.d(moduleName, "moduleName");
        Pk.l lVar = new Pk.l("DeserializationComponentsForJava.ModuleData");
        Zj.i iVar = new Zj.i(lVar);
        C3001A c3001a = new C3001A(C5435f.g("<" + moduleName + '>'), lVar, iVar, 56);
        Pk.n nVar = lVar.f12505a;
        nVar.lock();
        try {
            if (iVar.f18400a != null) {
                throw new AssertionError("Built-ins module is already set: " + iVar.f18400a + " (attempting to reset to " + c3001a + ")");
            }
            iVar.f18400a = c3001a;
            nVar.unlock();
            iVar.f19360f = new Xj.k(c3001a, 1);
            C4809e c4809e = new C4809e();
            boolean z5 = false;
            io.flutter.plugin.platform.y yVar = new io.flutter.plugin.platform.y(23, z5);
            V0 v02 = new V0(lVar, c3001a);
            C4810f c4810f = C4810f.f54920c;
            kk.i iVar2 = kk.i.f50743c;
            kk.i iVar3 = kk.i.f50741a;
            Fi.N n = new Fi.N(lVar, CollectionsKt.emptyList());
            C1171O c1171o = C1171O.f20016c;
            Xj.l lVar2 = new Xj.l(c3001a, v02);
            jk.x xVar = jk.x.f50264c;
            C3975d c3975d = new C3975d(xVar);
            C4328b c4328b = C4328b.f52102a;
            C4731c c4731c = new C4731c();
            Rk.k.f14603b.getClass();
            Rk.l lVar3 = Rk.j.f14602b;
            C4330d c4330d = new C4330d(new C4327a(lVar, c3318b3, c3318b, c4809e, iVar2, eVar, iVar3, n, eVar2, yVar, c4810f, c1171o, ik.a.f47202a, c3001a, lVar2, c3975d, c4731c, C3988q.f50247a, c4328b, lVar3, xVar, new C4810f()));
            yk.f jvmMetadataVersion = yk.f.f58555g;
            Intrinsics.d(jvmMetadataVersion, "jvmMetadataVersion");
            C2912h0 c2912h0 = new C2912h0(24, c3318b, c4809e, z5);
            A8.a aVar = new A8.a(c3001a, v02, lVar, c3318b);
            aVar.f690b = jvmMetadataVersion;
            List h6 = kotlin.collections.o.h(C0734o.f13048a);
            Xj.h hVar = c3001a.f42745d;
            Zj.i iVar4 = hVar instanceof Zj.i ? (Zj.i) hVar : null;
            C4810f c4810f2 = C4810f.f54919b;
            List emptyList = CollectionsKt.emptyList();
            if (iVar4 == null || (interfaceC1663b = iVar4.J()) == null) {
                interfaceC1663b = C1662a.f24106b;
            }
            InterfaceC1663b interfaceC1663b2 = interfaceC1663b;
            if (iVar4 == null || (interfaceC1665d = iVar4.J()) == null) {
                interfaceC1665d = C1662a.f24108d;
            }
            Mk.i iVar5 = new Mk.i(lVar, c3001a, c2912h0, aVar, c4330d, eVar, c4810f2, emptyList, v02, interfaceC1663b2, interfaceC1665d, yk.h.f58562a, lVar3, new Fi.N(lVar, CollectionsKt.emptyList()), h6, 262144);
            c4809e.f54918a = iVar5;
            yVar.f47495b = new Fi.N(3, c4330d);
            Zj.o additionalClassPartsProvider = iVar.J();
            Zj.o platformDependentDeclarationFilter = iVar.J();
            Fi.N n3 = new Fi.N(lVar, CollectionsKt.emptyList());
            Intrinsics.d(additionalClassPartsProvider, "additionalClassPartsProvider");
            Intrinsics.d(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
            Zj.p pVar = new Zj.p(lVar, c3318b2, c3001a);
            Fi.N n10 = new Fi.N(19, pVar);
            Nk.a aVar2 = Nk.a.m;
            pVar.f19383c = new Mk.i(lVar, c3001a, n10, new io.sentry.internal.debugmeta.b(c3001a, v02, aVar2), pVar, Mk.l.f10394a, Mk.j.f10391c, CollectionsKt.listOf(new Yj.a(lVar, c3001a), new Zj.g(lVar, c3001a)), v02, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar2.f9881a, lVar3, n3, null, 786432);
            List descriptors = ArraysKt.k0(new C3001A[]{c3001a});
            Intrinsics.d(descriptors, "descriptors");
            c3001a.f42748g = new dk.z(0, descriptors, CollectionsKt.emptyList());
            c3001a.f42749h = new C3016l(CollectionsKt.listOf(c4330d, pVar), "CompositeProvider@RuntimeModuleData for " + c3001a);
            fk.f fVar2 = new fk.f(iVar5, new C2914i0(c4809e, c3318b));
            while (true) {
                WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(b0, new WeakReference(fVar2));
                if (weakReference2 == null) {
                    return fVar2;
                }
                fk.f fVar3 = (fk.f) weakReference2.get();
                if (fVar3 != null) {
                    return fVar3;
                }
                concurrentHashMap.remove(b0, weakReference2);
            }
        } finally {
        }
    }
}
