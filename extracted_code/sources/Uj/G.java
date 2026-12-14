package Uj;

import B.O0;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class G extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16250c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H f16251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(H h6, int i10) {
        super(0);
        this.f16250c = i10;
        this.f16251d = h6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        Object obj;
        Vj.e rVar;
        Vj.e qVar;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        GenericDeclaration z5;
        int collectionSizeOrDefault4;
        Vj.t tVar;
        Vj.t rVar2;
        int i10 = this.f16250c;
        H h6 = this.f16251d;
        switch (i10) {
            case 0:
                C5431b c5431b = y0.f16405a;
                Object obj2 = h6.f16255h;
                InterfaceC1201t n = h6.n();
                F f6 = h6.f16253f;
                Cm.l c2 = y0.c(n);
                if (c2 instanceof C0953j) {
                    if (h6.o()) {
                        Class d7 = f6.d();
                        List parameters = h6.getParameters();
                        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10);
                        ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
                        Iterator it = parameters.iterator();
                        while (it.hasNext()) {
                            String name = ((V) ((Rj.o) it.next())).getName();
                            Intrinsics.checkNotNull(name);
                            arrayList.add(name);
                        }
                        return new Vj.a(d7, arrayList, 2);
                    }
                    String desc = ((C0953j) c2).f16327c.f58554c;
                    f6.getClass();
                    Intrinsics.d(desc, "desc");
                    obj = F.z(f6.d(), f6.w(desc));
                } else if (c2 instanceof C0954k) {
                    yk.e eVar = ((C0954k) c2).f16332c;
                    obj = f6.j(eVar.f58553b, eVar.f58554c);
                } else if (c2 instanceof C0952i) {
                    obj = ((C0952i) c2).f16324c;
                } else {
                    if (!(c2 instanceof C0951h)) {
                        if (!(c2 instanceof C0950g)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        List list = ((C0950g) c2).f16317c;
                        Class d8 = f6.d();
                        List list2 = list;
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new Vj.a(d8, arrayList2, 2, 1, list);
                    }
                    obj = ((C0951h) c2).f16320c;
                }
                if (obj instanceof Constructor) {
                    qVar = H.w(h6, (Constructor) obj, h6.n(), false);
                } else {
                    if (!(obj instanceof Method)) {
                        throw new r0("Could not compute caller for function: " + h6.n() + " (member = " + obj + ')');
                    }
                    Method method = (Method) obj;
                    if (!Modifier.isStatic(method.getModifiers())) {
                        rVar = h6.p() ? new Vj.p(method, kotlin.jvm.internal.j.q(obj2, h6.n())) : new Vj.s(method);
                    } else if (((O0) h6.n()).getAnnotations().E0(A0.f16243a) != null) {
                        qVar = h6.p() ? new Vj.q(method, false, 4) : new Vj.s(4, 1, method, true);
                    } else {
                        rVar = h6.p() ? new Vj.r(method, kotlin.jvm.internal.j.q(obj2, h6.n())) : new Vj.s(6, 2, method, false);
                    }
                    qVar = rVar;
                }
                return kotlin.jvm.internal.j.s(qVar, h6.n(), false);
            default:
                C5431b c5431b2 = y0.f16405a;
                InterfaceC1201t n3 = h6.n();
                F f10 = h6.f16253f;
                Cm.l c4 = y0.c(n3);
                if (c4 instanceof C0954k) {
                    yk.e eVar2 = ((C0954k) c4).f16332c;
                    String name2 = eVar2.f58553b;
                    String desc2 = eVar2.f58554c;
                    Member b7 = h6.j().b();
                    Intrinsics.checkNotNull(b7);
                    boolean isStatic = Modifier.isStatic(b7.getModifiers());
                    boolean z6 = !isStatic;
                    f10.getClass();
                    Intrinsics.d(name2, "name");
                    Intrinsics.d(desc2, "desc");
                    if (!Intrinsics.areEqual(name2, "<init>")) {
                        ArrayList arrayList3 = new ArrayList();
                        if (!isStatic) {
                            arrayList3.add(f10.d());
                        }
                        f10.i(arrayList3, desc2, false);
                        z5 = F.x(f10.o(), name2.concat("$default"), (Class[]) arrayList3.toArray(new Class[0]), f10.y(StringsKt.D1(desc2, ')', 0, 6) + 1, desc2.length(), desc2), z6);
                    }
                    z5 = null;
                } else if (!(c4 instanceof C0953j)) {
                    if (c4 instanceof C0950g) {
                        List list3 = ((C0950g) c4).f16317c;
                        Class d10 = f10.d();
                        List list4 = list3;
                        collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                        ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault3);
                        Iterator it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(((Method) it3.next()).getName());
                        }
                        return new Vj.a(d10, arrayList4, 1, 1, list3);
                    }
                    z5 = null;
                } else {
                    if (h6.o()) {
                        Class d11 = f10.d();
                        List parameters2 = h6.getParameters();
                        collectionSizeOrDefault4 = CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters2, 10);
                        ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault4);
                        Iterator it4 = parameters2.iterator();
                        while (it4.hasNext()) {
                            String name3 = ((V) ((Rj.o) it4.next())).getName();
                            Intrinsics.checkNotNull(name3);
                            arrayList5.add(name3);
                        }
                        return new Vj.a(d11, arrayList5, 1);
                    }
                    String desc3 = ((C0953j) c4).f16327c.f58554c;
                    f10.getClass();
                    Intrinsics.d(desc3, "desc");
                    Class d12 = f10.d();
                    ArrayList arrayList6 = new ArrayList();
                    f10.i(arrayList6, desc3, true);
                    Unit unit = Unit.INSTANCE;
                    z5 = F.z(d12, arrayList6);
                }
                if (z5 instanceof Constructor) {
                    tVar = H.w(h6, (Constructor) z5, h6.n(), true);
                } else if (z5 instanceof Method) {
                    if (((O0) h6.n()).getAnnotations().E0(A0.f16243a) != null) {
                        InterfaceC1191j j10 = h6.n().j();
                        Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        if (!((InterfaceC1186e) j10).a1()) {
                            Method method2 = (Method) z5;
                            rVar2 = h6.p() ? new Vj.q(method2, false, 4) : new Vj.s(4, 1, method2, true);
                            tVar = rVar2;
                        }
                    }
                    Method method3 = (Method) z5;
                    rVar2 = h6.p() ? new Vj.r(method3, kotlin.jvm.internal.j.q(h6.f16255h, h6.n())) : new Vj.s(6, 2, method3, false);
                    tVar = rVar2;
                } else {
                    tVar = null;
                }
                if (tVar != null) {
                    return kotlin.jvm.internal.j.s(tVar, h6.n(), true);
                }
                return null;
        }
    }
}
