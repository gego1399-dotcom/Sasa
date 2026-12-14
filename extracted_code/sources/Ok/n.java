package Ok;

import Gl.C0409f;
import Mk.C;
import Qk.F;
import Rd.A0;
import ak.InterfaceC1191j;
import bk.C1535g;
import bk.C1537i;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import uk.C4982a;
import uk.C4988g;
import uk.C5005y;
import uk.G;
import uk.Q;
import uk.T;
import uk.f0;
import wk.AbstractC5122a;
import wk.AbstractC5125d;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class n extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11522c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f11523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i10) {
        super(1);
        this.f11522c = i10;
        this.f11523d = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List p22;
        List p23;
        int collectionSizeOrDefault;
        B9.g b7;
        Q underlyingType;
        Q expandedType;
        switch (this.f11522c) {
            case 0:
                C5435f it = (C5435f) obj;
                Intrinsics.d(it, "it");
                o oVar = this.f11523d;
                LinkedHashMap linkedHashMap = oVar.f11525a;
                C4982a PARSER = C5005y.f56422v;
                Intrinsics.c(PARSER, "PARSER");
                p pVar = oVar.f11533i;
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                List<C5005y> emptyList = (bArr == null || (p22 = al.m.p2(al.m.j2(new C0409f(PARSER, new ByteArrayInputStream(bArr), pVar, 1)))) == null) ? CollectionsKt.emptyList() : p22;
                ArrayList arrayList = new ArrayList(emptyList.size());
                for (C5005y it2 : emptyList) {
                    Mk.s sVar = (Mk.s) pVar.f11535b.f1736j;
                    Intrinsics.c(it2, "it");
                    s e10 = sVar.e(it2);
                    if (!pVar.r(e10)) {
                        e10 = null;
                    }
                    if (e10 != null) {
                        arrayList.add(e10);
                    }
                }
                pVar.j(arrayList, it);
                return A0.o(arrayList);
            case 1:
                C5435f it3 = (C5435f) obj;
                Intrinsics.d(it3, "it");
                o oVar2 = this.f11523d;
                LinkedHashMap linkedHashMap2 = oVar2.f11526b;
                C4982a PARSER2 = G.f56001v;
                Intrinsics.c(PARSER2, "PARSER");
                p pVar2 = oVar2.f11533i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(it3);
                List<G> emptyList2 = (bArr2 == null || (p23 = al.m.p2(al.m.j2(new C0409f(PARSER2, new ByteArrayInputStream(bArr2), pVar2, 1)))) == null) ? CollectionsKt.emptyList() : p23;
                ArrayList arrayList2 = new ArrayList(emptyList2.size());
                for (G it4 : emptyList2) {
                    Mk.s sVar2 = (Mk.s) pVar2.f11535b.f1736j;
                    Intrinsics.c(it4, "it");
                    arrayList2.add(sVar2.f(it4));
                }
                pVar2.k(arrayList2, it3);
                return A0.o(arrayList2);
            default:
                C5435f it5 = (C5435f) obj;
                Intrinsics.d(it5, "it");
                o oVar3 = this.f11523d;
                B9.g gVar = oVar3.f11533i.f11535b;
                byte[] bArr3 = (byte[]) oVar3.f11527c.get(it5);
                if (bArr3 != null) {
                    T t9 = (T) T.f56108p.b(new ByteArrayInputStream(bArr3), ((Mk.i) gVar.f1728b).f10385p);
                    if (t9 != null) {
                        Mk.s sVar3 = (Mk.s) gVar.f1736j;
                        B9.g gVar2 = sVar3.f10419a;
                        I3.k typeTable = (I3.k) gVar2.f1731e;
                        InterfaceC5126e interfaceC5126e = (InterfaceC5126e) gVar2.f1729c;
                        List list = t9.f56118k;
                        Intrinsics.c(list, "proto.annotationList");
                        List<C4988g> list2 = list;
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
                        for (C4988g it6 : list2) {
                            Y.i iVar = sVar3.f10420b;
                            Intrinsics.c(it6, "it");
                            arrayList3.add(iVar.E0(it6, interfaceC5126e));
                        }
                        t tVar = new t(((Mk.i) gVar2.f1728b).f10372a, (InterfaceC1191j) gVar2.f1730d, arrayList3.isEmpty() ? C1535g.f23178a : new C1537i(0, arrayList3), jc.g.y(interfaceC5126e, t9.f56112e), kc.d.u((f0) AbstractC5125d.f57106d.e(t9.f56111d)), t9, (InterfaceC5126e) gVar2.f1729c, (I3.k) gVar2.f1731e, (C5127f) gVar2.f1732f, (k) gVar2.f1734h);
                        List list3 = t9.f56113f;
                        Intrinsics.c(list3, "proto.typeParameterList");
                        b7 = gVar2.b(tVar, list3, (InterfaceC5126e) gVar2.f1729c, (I3.k) gVar2.f1731e, (C5127f) gVar2.f1732f, (AbstractC5122a) gVar2.f1733g);
                        C c2 = (C) b7.f1735i;
                        List b8 = c2.b();
                        Intrinsics.d(typeTable, "typeTable");
                        int i10 = t9.f56110c;
                        if ((i10 & 4) == 4) {
                            underlyingType = t9.f56114g;
                            Intrinsics.c(underlyingType, "underlyingType");
                        } else {
                            if ((i10 & 8) != 8) {
                                throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                            }
                            underlyingType = typeTable.b(t9.f56115h);
                        }
                        F d7 = c2.d(underlyingType, false);
                        int i11 = t9.f56110c;
                        if ((i11 & 16) == 16) {
                            expandedType = t9.f56116i;
                            Intrinsics.c(expandedType, "expandedType");
                        } else {
                            if ((i11 & 32) != 32) {
                                throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                            }
                            expandedType = typeTable.b(t9.f56117j);
                        }
                        tVar.g3(b8, d7, c2.d(expandedType, false));
                        return tVar;
                    }
                }
                return null;
        }
    }
}
