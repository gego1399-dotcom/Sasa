package nk;

import C2.C0216i;
import Qk.AbstractC0744z;
import ak.C1195n;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import bk.C1534f;
import bk.C1535g;
import dc.C2914i0;
import dk.C3013i;
import dk.S;
import gk.AbstractC3405E;
import gk.C3401A;
import gk.C3404D;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import jk.AbstractC3960B;
import jk.AbstractC3990s;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import mk.C4329c;
import mk.InterfaceC4331e;
import ok.C4536a;
import qd.AbstractC4660e;
import rk.C4731c;

/* loaded from: classes4.dex */
public final class m extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53255c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Km.f f53256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f53257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Km.f fVar, o oVar) {
        super(0);
        this.f53256d = fVar;
        this.f53257e = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [nk.o] */
    /* JADX WARN: Type inference failed for: r2v8, types: [nk.o] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [lk.b] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [dk.i, dk.t, lk.b] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        o oVar;
        ?? r42;
        ?? r32;
        Object obj;
        ArrayList arrayList;
        ?? r22;
        Pair pair;
        List d7;
        int collectionSizeOrDefault;
        switch (this.f53255c) {
            case 0:
                o oVar2 = this.f53257e;
                gk.r rVar = oVar2.f53260o;
                Km.f fVar = oVar2.f53191b;
                InterfaceC1186e interfaceC1186e = oVar2.n;
                Constructor<?>[] declaredConstructors = rVar.f45513a.getDeclaredConstructors();
                Intrinsics.c(declaredConstructors, "klass.declaredConstructors");
                List<gk.u> p22 = al.m.p2(al.m.n2(al.m.f2(ArraysKt.p(declaredConstructors), gk.k.f45506a), gk.l.f45507a));
                ArrayList arrayList2 = new ArrayList(p22.size());
                for (gk.u uVar : p22) {
                    C4329c E10 = android.support.v4.media.session.a.E(fVar, uVar);
                    C4327a c4327a = (C4327a) fVar.f9360b;
                    lk.b u32 = lk.b.u3(interfaceC1186e, E10, false, c4327a.f52090j.c(uVar));
                    Km.f fVar2 = new Km.f(c4327a, new C0216i(fVar, u32, uVar, interfaceC1186e.o().size()), (Lazy) fVar.f9362d);
                    Constructor constructor = uVar.f45517a;
                    Type[] types = constructor.getGenericParameterTypes();
                    Intrinsics.c(types, "types");
                    if (types.length == 0) {
                        d7 = CollectionsKt.emptyList();
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            types = (Type[]) ArraysKt.A(1, types.length, types);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < types.length) {
                            throw new IllegalStateException("Illegal generic signature: " + constructor);
                        }
                        if (parameterAnnotations.length > types.length) {
                            parameterAnnotations = (Annotation[][]) ArraysKt.A(parameterAnnotations.length - types.length, parameterAnnotations.length, parameterAnnotations);
                        }
                        d7 = uVar.d(types, parameterAnnotations, constructor.isVarArgs());
                    }
                    Dc.c u = AbstractC4436A.u(fVar2, u32, d7);
                    List o3 = interfaceC1186e.o();
                    Intrinsics.c(o3, "classDescriptor.declaredTypeParameters");
                    List list = o3;
                    ArrayList typeParameters = uVar.getTypeParameters();
                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(typeParameters, 10);
                    ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        InterfaceC1173Q c2 = ((InterfaceC4331e) fVar2.f9361c).c((gk.F) it.next());
                        Intrinsics.checkNotNull(c2);
                        arrayList3.add(c2);
                    }
                    u32.s3((List) u.f3498c, Qb.a.E(uVar.e()), CollectionsKt.h0(list, arrayList3));
                    u32.l3(false);
                    u32.m3(u.f3497b);
                    u32.n3(interfaceC1186e.m());
                    ((C4327a) fVar2.f9360b).f52087g.getClass();
                    arrayList2.add(u32);
                }
                boolean h6 = rVar.h();
                Class cls = rVar.f45513a;
                C1534f c1534f = C1535g.f23178a;
                Km.f fVar3 = this.f53256d;
                if (h6) {
                    lk.b u33 = lk.b.u3(interfaceC1186e, c1534f, true, ((C4327a) fVar.f9360b).f52090j.c(rVar));
                    ArrayList f6 = rVar.f();
                    ArrayList arrayList4 = new ArrayList(f6.size());
                    oVar = oVar2;
                    C4536a M8 = com.bumptech.glide.c.M(2, false, null, 6);
                    Iterator it2 = f6.iterator();
                    int i10 = 0;
                    while (it2.hasNext()) {
                        C3404D c3404d = (C3404D) it2.next();
                        arrayList4.add(new S(u33, null, i10, c1534f, c3404d.c(), ((C2914i0) fVar.f9364f).v(c3404d.f(), M8), false, false, false, null, ((C4327a) fVar.f9360b).f52090j.c(c3404d)));
                        i10++;
                    }
                    u33.m3(false);
                    C1195n PROTECTED_AND_PACKAGE = interfaceC1186e.getVisibility();
                    Intrinsics.c(PROTECTED_AND_PACKAGE, "classDescriptor.visibility");
                    if (Intrinsics.areEqual(PROTECTED_AND_PACKAGE, AbstractC3990s.f50252b)) {
                        PROTECTED_AND_PACKAGE = AbstractC3990s.f50253c;
                        Intrinsics.c(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                    }
                    u33.r3(arrayList4, PROTECTED_AND_PACKAGE);
                    u33.l3(false);
                    u33.n3(interfaceC1186e.m());
                    int i11 = 2;
                    String d8 = AbstractC4660e.d(u33, 2);
                    if (!arrayList2.isEmpty()) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            if (!Intrinsics.areEqual(AbstractC4660e.d((C3013i) it3.next(), i11), d8)) {
                                i11 = 2;
                            }
                        }
                    }
                    arrayList2.add(u33);
                    ((C4327a) fVar3.f9360b).f52087g.getClass();
                } else {
                    oVar = oVar2;
                }
                ((Hk.a) ((C4327a) fVar3.f9360b).f52101x).a(fVar3, interfaceC1186e, arrayList2);
                C4731c c4731c = ((C4327a) fVar3.f9360b).f52096r;
                boolean isEmpty = arrayList2.isEmpty();
                Collection collection = arrayList2;
                if (isEmpty) {
                    boolean isAnnotation = cls.isAnnotation();
                    cls.isInterface();
                    if (isAnnotation) {
                        C4327a c4327a2 = (C4327a) fVar.f9360b;
                        C2914i0 c2914i0 = (C2914i0) fVar.f9364f;
                        lk.b u34 = lk.b.u3(interfaceC1186e, c1534f, true, c4327a2.f52090j.c(rVar));
                        if (isAnnotation) {
                            Collection e10 = rVar.e();
                            r32 = new ArrayList(e10.size());
                            C4536a M10 = com.bumptech.glide.c.M(2, true, null, 6);
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj2 : e10) {
                                if (Intrinsics.areEqual(((C3401A) obj2).c(), AbstractC3960B.f50158b)) {
                                    arrayList5.add(obj2);
                                } else {
                                    arrayList6.add(obj2);
                                }
                            }
                            arrayList5.size();
                            C3401A c3401a = (C3401A) CollectionsKt.L(arrayList5);
                            if (c3401a != null) {
                                AbstractC3405E g8 = c3401a.g();
                                if (g8 instanceof gk.j) {
                                    gk.j jVar = (gk.j) g8;
                                    pair = new Pair(c2914i0.u(jVar, M10, true), c2914i0.v(jVar.f45504b, M10));
                                } else {
                                    pair = new Pair(c2914i0.v(g8, M10), null);
                                }
                                AbstractC0744z abstractC0744z = (AbstractC0744z) pair.f50799a;
                                AbstractC0744z abstractC0744z2 = (AbstractC0744z) pair.f50800b;
                                arrayList = arrayList6;
                                lk.b bVar = u34;
                                ?? r23 = oVar;
                                r23.x(r32, bVar, 0, c3401a, abstractC0744z, abstractC0744z2);
                                r22 = r23;
                                r42 = bVar;
                            } else {
                                r42 = u34;
                                arrayList = arrayList6;
                                r22 = oVar;
                            }
                            int i12 = c3401a != null ? 1 : 0;
                            Iterator it4 = arrayList.iterator();
                            int i13 = 0;
                            while (it4.hasNext()) {
                                C3401A c3401a2 = (C3401A) it4.next();
                                r22.x(r32, r42, i13 + i12, c3401a2, c2914i0.v(c3401a2.g(), M10), null);
                                i13++;
                            }
                        } else {
                            r42 = u34;
                            r32 = Collections.EMPTY_LIST;
                        }
                        r42.m3(false);
                        C1195n PROTECTED_AND_PACKAGE2 = interfaceC1186e.getVisibility();
                        Intrinsics.c(PROTECTED_AND_PACKAGE2, "classDescriptor.visibility");
                        if (Intrinsics.areEqual(PROTECTED_AND_PACKAGE2, AbstractC3990s.f50252b)) {
                            PROTECTED_AND_PACKAGE2 = AbstractC3990s.f50253c;
                            Intrinsics.c(PROTECTED_AND_PACKAGE2, "PROTECTED_AND_PACKAGE");
                        }
                        r42.r3(r32, PROTECTED_AND_PACKAGE2);
                        r42.l3(true);
                        r42.n3(interfaceC1186e.m());
                        ((C4327a) fVar.f9360b).f52087g.getClass();
                        obj = r42;
                    } else {
                        obj = null;
                    }
                    collection = CollectionsKt.X(obj);
                }
                return CollectionsKt.G0(c4731c.e(fVar3, collection));
            default:
                Km.f fVar4 = this.f53256d;
                return CollectionsKt.K0(((Hk.a) ((C4327a) fVar4.f9360b).f52101x).f(fVar4, this.f53257e.n));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Km.f fVar) {
        super(0);
        this.f53257e = oVar;
        this.f53256d = fVar;
    }
}
