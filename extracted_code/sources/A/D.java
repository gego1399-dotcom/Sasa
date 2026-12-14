package A;

import B.I0;
import B.V0;
import Qk.AbstractC0722c;
import Qk.AbstractC0729j;
import Qk.AbstractC0744z;
import Qk.C0726g;
import Rd.A0;
import Rj.InterfaceC0848d;
import S0.C0862d;
import Uj.AbstractC0961s;
import ak.InterfaceC1168L;
import ak.InterfaceC1184c;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dk.AbstractC3006b;
import dk.AbstractC3017m;
import h0.C3513y;
import h0.E0;
import h0.H0;
import j0.C3901b;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t0.AbstractC4836q;
import uk.C4991j;
import uk.C5005y;
import wk.InterfaceC5126e;
import y.C5252J;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes3.dex */
public final class D extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(int i10, Object obj) {
        super(0);
        this.f11c = i10;
        this.f12d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, java.lang.String] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ?? emptyList;
        int collectionSizeOrDefault;
        C3513y c3513y;
        Type[] lowerBounds;
        switch (this.f11c) {
            case 0:
                I0 i02 = (I0) this.f12d;
                Object C22 = i02.f1015a.C2();
                T t9 = T.f72c;
                return Boolean.valueOf(C22 == t9 && ((H0) i02.f1018d).getValue() == t9);
            case 1:
                Bk.t tVar = (Bk.t) this.f12d;
                Bk.q changeOptions = Bk.q.f2118c;
                Intrinsics.d(changeOptions, "changeOptions");
                Bk.z zVar = tVar.f2121d;
                Bk.z zVar2 = new Bk.z();
                Field[] declaredFields = Bk.z.class.getDeclaredFields();
                Intrinsics.c(declaredFields, "this::class.java.declaredFields");
                int length = declaredFields.length;
                ?? r7 = 0;
                int i10 = 0;
                while (i10 < length) {
                    Field field = declaredFields[i10];
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj = field.get(zVar);
                        Bk.x xVar = obj instanceof Bk.x ? (Bk.x) obj : null;
                        if (xVar != null) {
                            String name = field.getName();
                            Intrinsics.c(name, "field.name");
                            kotlin.text.p.m1(name, "is", r7);
                            InterfaceC0848d b7 = kotlin.jvm.internal.w.f50902a.b(Bk.z.class);
                            String name2 = field.getName();
                            StringBuilder sb2 = new StringBuilder("get");
                            ?? name3 = field.getName();
                            Intrinsics.c(name3, "field.name");
                            int length2 = name3.length();
                            String str = name3;
                            if (length2 > 0) {
                                char upperCase = Character.toUpperCase(name3.charAt(r7));
                                String substring = name3.substring(1);
                                Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
                                str = upperCase + substring;
                            }
                            sb2.append(str);
                            new kotlin.jvm.internal.p(b7, name2, sb2.toString());
                            field.set(zVar2, new Bk.x(xVar.f2140a, zVar2));
                        }
                    }
                    i10++;
                    r7 = 0;
                }
                changeOptions.invoke(zVar2);
                zVar2.f2166a = true;
                return new Bk.t(zVar2);
            case 2:
                AbstractC0744z b8 = ((Qk.U) this.f12d).b();
                Intrinsics.c(b8, "this@createCapturedIfNeeded.type");
                return b8;
            case 3:
                F4.h hVar = (F4.h) this.f12d;
                return BigInteger.valueOf(hVar.f4960a).shiftLeft(32).or(BigInteger.valueOf(hVar.f4961b)).shiftLeft(32).or(BigInteger.valueOf(hVar.f4962c));
            case 4:
                VectorPainter vectorPainter = (VectorPainter) this.f12d;
                int i11 = vectorPainter.f20911k;
                E0 e02 = vectorPainter.f20908h;
                if (i11 == e02.e()) {
                    e02.g(e02.e() + 1);
                }
                return Unit.INSTANCE;
            case 5:
                Jk.h hVar2 = (Jk.h) this.f12d;
                List h6 = hVar2.h();
                List list = h6;
                ArrayList arrayList = new ArrayList(3);
                AbstractC3006b abstractC3006b = hVar2.f8577b;
                Collection k10 = abstractC3006b.v().k();
                Intrinsics.c(k10, "containingClass.typeConstructor.supertypes");
                ArrayList arrayList2 = new ArrayList();
                Iterator it = k10.iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, K0.c.D(((AbstractC0744z) it.next()).n0(), null, 3));
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (next instanceof InterfaceC1184c) {
                        arrayList3.add(next);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    C5435f name4 = ((InterfaceC1184c) next2).getName();
                    Object obj2 = linkedHashMap.get(name4);
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        linkedHashMap.put(name4, obj2);
                    }
                    ((List) obj2).add(next2);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    C5435f c5435f = (C5435f) entry.getKey();
                    List list2 = (List) entry.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj3 : list2) {
                        Boolean valueOf = Boolean.valueOf(((InterfaceC1184c) obj3) instanceof InterfaceC1201t);
                        Object obj4 = linkedHashMap2.get(valueOf);
                        if (obj4 == null) {
                            obj4 = new ArrayList();
                            linkedHashMap2.put(valueOf, obj4);
                        }
                        ((List) obj4).add(obj3);
                    }
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        boolean booleanValue = ((Boolean) entry2.getKey()).booleanValue();
                        List list3 = (List) entry2.getValue();
                        Ck.m mVar = Ck.m.f2781c;
                        List list4 = list3;
                        if (booleanValue) {
                            emptyList = new ArrayList();
                            for (Object obj5 : h6) {
                                if (Intrinsics.areEqual(((AbstractC3017m) ((InterfaceC1201t) obj5)).getName(), c5435f)) {
                                    emptyList.add(obj5);
                                }
                            }
                        } else {
                            emptyList = CollectionsKt.emptyList();
                        }
                        mVar.h(c5435f, list4, (Collection) emptyList, abstractC3006b, new Jk.g(arrayList, hVar2));
                    }
                }
                return CollectionsKt.h0(list, A0.o(arrayList));
            case 6:
                Jk.t tVar2 = (Jk.t) this.f12d;
                return tVar2.i(K0.c.D(tVar2.f8595b, null, 3));
            case 7:
                Qk.X f6 = ((Qk.a0) this.f12d).f();
                f6.getClass();
                return new Qk.a0(f6);
            case 8:
                return ((L0.d) this.f12d).f9523d;
            case 9:
                return ((L0.g) this.f12d).K0();
            case 10:
                Set keySet = ((LinkedHashMap) ((Nk.d) this.f12d).f10853i.f1079d).keySet();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj6 : keySet) {
                    C5431b c5431b = (C5431b) obj6;
                    if (c5431b.f59203b.e().d() && !Mk.g.f10368c.contains(c5431b)) {
                        arrayList4.add(obj6);
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10);
                ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault);
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((C5431b) it4.next()).i());
                }
                return arrayList5;
            case 11:
                V0 v02 = (V0) this.f12d;
                HashSet hashSet = new HashSet();
                Ok.j jVar = (Ok.j) v02.f1079d;
                Ok.i iVar = jVar.n;
                B9.g gVar = jVar.f11509l;
                C4991j c4991j = jVar.f11502e;
                Iterator it5 = iVar.k().iterator();
                while (it5.hasNext()) {
                    for (InterfaceC1191j interfaceC1191j : K0.c.D(((AbstractC0744z) it5.next()).n0(), null, 3)) {
                        if ((interfaceC1191j instanceof dk.L) || (interfaceC1191j instanceof InterfaceC1168L)) {
                            hashSet.add(interfaceC1191j.getName());
                        }
                    }
                }
                List list5 = c4991j.f56319q;
                Intrinsics.c(list5, "classProto.functionList");
                Iterator it6 = list5.iterator();
                while (it6.hasNext()) {
                    hashSet.add(jc.g.y((InterfaceC5126e) gVar.f1729c, ((C5005y) it6.next()).f56427f));
                }
                List list6 = c4991j.f56320r;
                Intrinsics.c(list6, "classProto.propertyList");
                Iterator it7 = list6.iterator();
                while (it7.hasNext()) {
                    hashSet.add(jc.g.y((InterfaceC5126e) gVar.f1729c, ((uk.G) it7.next()).f56006f));
                }
                return kotlin.collections.G.q(hashSet, hashSet);
            case 12:
                Ok.p pVar = (Ok.p) this.f12d;
                Set n = pVar.n();
                if (n == null) {
                    return null;
                }
                return kotlin.collections.G.q(kotlin.collections.G.q(pVar.m(), pVar.f11536c.f11527c.keySet()), n);
            case 13:
                Ok.u uVar = (Ok.u) this.f12d;
                B9.g gVar2 = uVar.f11563k;
                return CollectionsKt.G0(((Mk.i) gVar2.f1728b).f10376e.a(uVar.f11564l, (InterfaceC5126e) gVar2.f1729c));
            case 14:
                Q0.B b10 = (Q0.B) this.f12d;
                if (!((Boolean) ((H0) b10.f12538g).getValue()).booleanValue() && (c3513y = b10.f12534c) != null) {
                    c3513y.l();
                }
                return Unit.INSTANCE;
            case 15:
                Q0.I a2 = ((Q0.n0) this.f12d).a();
                LayoutNode layoutNode = a2.f12561a;
                if (a2.n != ((j0.e) ((C3901b) layoutNode.n()).f49727b).f49737c) {
                    C5252J c5252j = a2.f12566f;
                    Object[] objArr = c5252j.f57872c;
                    long[] jArr = c5252j.f57870a;
                    int length3 = jArr.length - 2;
                    if (length3 >= 0) {
                        int i12 = 0;
                        while (true) {
                            long j10 = jArr[i12];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                for (int i14 = 0; i14 < i13; i14++) {
                                    if ((255 & j10) < 128) {
                                        ((Q0.B) objArr[(i12 << 3) + i14]).f12535d = true;
                                    }
                                    j10 >>= 8;
                                }
                                if (i13 != 8) {
                                }
                            }
                            if (i12 != length3) {
                                i12++;
                            }
                        }
                    }
                    if (layoutNode.f20956g != null) {
                        if (!layoutNode.f20939F.f14681e) {
                            LayoutNode.Y(layoutNode, false, 7);
                        }
                    } else if (!layoutNode.q()) {
                        LayoutNode.a0(layoutNode, false, 7);
                    }
                }
                return Unit.INSTANCE;
            case 16:
                return new C0726g(((AbstractC0729j) this.f12d).a());
            case 17:
                return AbstractC0722c.s(((Qk.K) this.f12d).f12990a);
            case 18:
                return Sk.i.c(Sk.h.CANNOT_COMPUTE_ERASED_BOUND, ((Y.i) this.f12d).toString());
            case 19:
                R0.d dVar = (R0.d) this.f12d;
                j0.e eVar = dVar.f13073c;
                j0.e eVar2 = dVar.f13072b;
                j0.e eVar3 = dVar.f13075e;
                dVar.f13076f = false;
                HashSet hashSet2 = new HashSet();
                j0.e eVar4 = dVar.f13074d;
                Object[] objArr2 = eVar4.f49735a;
                int i15 = eVar4.f49737c;
                for (int i16 = 0; i16 < i15; i16++) {
                    LayoutNode layoutNode2 = (LayoutNode) objArr2[i16];
                    R0.g gVar3 = (R0.g) eVar3.f49735a[i16];
                    AbstractC4836q abstractC4836q = (AbstractC4836q) layoutNode2.f20938E.f14820g;
                    if (abstractC4836q.n) {
                        R0.d.b(abstractC4836q, gVar3, hashSet2);
                    }
                }
                eVar4.g();
                eVar3.g();
                Object[] objArr3 = eVar2.f49735a;
                int i17 = eVar2.f49737c;
                for (int i18 = 0; i18 < i17; i18++) {
                    C0862d c0862d = (C0862d) objArr3[i18];
                    R0.g gVar4 = (R0.g) eVar.f49735a[i18];
                    if (c0862d.n) {
                        R0.d.b(c0862d, gVar4, hashSet2);
                    }
                }
                eVar2.g();
                eVar.g();
                Iterator it8 = hashSet2.iterator();
                while (it8.hasNext()) {
                    ((C0862d) it8.next()).M0();
                }
                return Unit.INSTANCE;
            case 20:
                Function0 function0 = ((Rk.i) this.f12d).f14597b;
                if (function0 != null) {
                    return (List) function0.invoke();
                }
                return null;
            case 21:
                return "This collections cannot be empty! input types: " + CollectionsKt.T((LinkedHashSet) this.f12d, null, null, null, null, 63);
            case 22:
                S0.O o3 = ((LayoutNode) this.f12d).f20939F;
                o3.f14690p.f14779z = true;
                S0.X x10 = o3.f14691q;
                if (x10 != null) {
                    x10.f14732t = true;
                }
                return Unit.INSTANCE;
            case 23:
                Function1 function1 = (Function1) this.f12d;
                A0.N n3 = NodeCoordinator.f20975M;
                function1.invoke(n3);
                n3.f261q = n3.f257k.a(n3.m, n3.f259o, n3.n);
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                dl.J.h(((T0.U) this.f12d).f15320c, null);
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                AbstractC0961s abstractC0961s = (AbstractC0961s) this.f12d;
                Type type = null;
                if (abstractC0961s.isSuspend()) {
                    Object W5 = CollectionsKt.W(abstractC0961s.j().a());
                    ParameterizedType parameterizedType = W5 instanceof ParameterizedType ? (ParameterizedType) W5 : null;
                    if (Intrinsics.areEqual(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        Intrinsics.c(actualTypeArguments, "continuationType.actualTypeArguments");
                        Object X10 = ArraysKt.X(actualTypeArguments);
                        WildcardType wildcardType = X10 instanceof WildcardType ? (WildcardType) X10 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) ArraysKt.H(lowerBounds);
                        }
                    }
                }
                return type == null ? abstractC0961s.j().getReturnType() : type;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new Uj.I((Uj.J) this.f12d);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new Uj.M((Uj.N) this.f12d);
            default:
                return com.bumptech.glide.d.p(((Uj.T) this.f12d).f16276b);
        }
    }
}
