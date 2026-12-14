package Mk;

import Ak.AbstractC0117n;
import Qk.AbstractC0744z;
import ak.InterfaceC1160D;
import ak.InterfaceC1170N;
import ak.InterfaceC1183b;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import bk.C1534f;
import bk.C1535g;
import bk.InterfaceC1536h;
import dk.AbstractC3003C;
import dk.S;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import r3.AbstractC4694c;
import uk.C4993l;
import uk.C5005y;
import uk.EnumC4980A;
import uk.EnumC5006z;
import uk.G;
import uk.Q;
import uk.Z;
import uk.f0;
import wk.AbstractC5122a;
import wk.AbstractC5125d;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final B9.g f10419a;

    /* renamed from: b, reason: collision with root package name */
    public final Y.i f10420b;

    public s(B9.g gVar) {
        this.f10419a = gVar;
        i iVar = (i) gVar.f1728b;
        this.f10420b = new Y.i(iVar.f10373b, iVar.f10383l);
    }

    public final v a(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j instanceof InterfaceC1160D) {
            C5432c c5432c = ((AbstractC3003C) ((InterfaceC1160D) interfaceC1191j)).f42759e;
            B9.g gVar = this.f10419a;
            return new u(c5432c, (InterfaceC5126e) gVar.f1729c, (I3.k) gVar.f1731e, (Ok.k) gVar.f1734h);
        }
        if (interfaceC1191j instanceof Ok.j) {
            return ((Ok.j) interfaceC1191j).f11517w;
        }
        return null;
    }

    public final InterfaceC1536h b(AbstractC0117n abstractC0117n, int i10, int i11) {
        return !AbstractC5125d.f57105c.e(i10).booleanValue() ? C1535g.f23178a : new Ok.v(((i) this.f10419a.f1728b).f10372a, new o(this, abstractC0117n, i11, 0));
    }

    public final InterfaceC1536h c(G g8, boolean z5) {
        return !AbstractC5125d.f57105c.e(g8.f56004d).booleanValue() ? C1535g.f23178a : new Ok.v(((i) this.f10419a.f1728b).f10372a, new p(this, z5, g8));
    }

    public final Ok.c d(C4993l c4993l, boolean z5) {
        B9.g b7;
        B9.g gVar = this.f10419a;
        InterfaceC1191j interfaceC1191j = (InterfaceC1191j) gVar.f1730d;
        Intrinsics.b(interfaceC1191j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC1186e interfaceC1186e = (InterfaceC1186e) interfaceC1191j;
        Ok.c cVar = new Ok.c(interfaceC1186e, null, b(c4993l, c4993l.f56336d, 1), z5, 1, c4993l, (InterfaceC5126e) gVar.f1729c, (I3.k) gVar.f1731e, (C5127f) gVar.f1732f, (Ok.k) gVar.f1734h, null);
        b7 = gVar.b(cVar, CollectionsKt.emptyList(), (InterfaceC5126e) gVar.f1729c, (I3.k) gVar.f1731e, (C5127f) gVar.f1732f, (AbstractC5122a) gVar.f1733g);
        s sVar = (s) b7.f1736j;
        List list = c4993l.f56337e;
        Intrinsics.c(list, "proto.valueParameterList");
        cVar.r3(sVar.g(list, c4993l, 1), kc.d.u((f0) AbstractC5125d.f57106d.e(c4993l.f56336d)));
        cVar.n3(interfaceC1186e.m());
        cVar.f42897r = interfaceC1186e.r1();
        cVar.f42900v = !AbstractC5125d.n.e(c4993l.f56336d).booleanValue();
        return cVar;
    }

    public final Ok.s e(C5005y proto) {
        int i10;
        B9.g b7;
        int collectionSizeOrDefault;
        AbstractC0744z g8;
        B9.g gVar = this.f10419a;
        InterfaceC5126e interfaceC5126e = (InterfaceC5126e) gVar.f1729c;
        I3.k typeTable = (I3.k) gVar.f1731e;
        Intrinsics.d(proto, "proto");
        int i11 = 1;
        if ((proto.f56424c & 1) == 1) {
            i10 = proto.f56425d;
        } else {
            int i12 = proto.f56426e;
            i10 = ((i12 >> 8) << 6) + (i12 & 63);
        }
        InterfaceC1536h b8 = b(proto, i10, 1);
        int i13 = proto.f56424c;
        int i14 = i13 & 32;
        C1534f c1534f = C1535g.f23178a;
        InterfaceC1536h aVar = (i14 == 32 || (i13 & 64) == 64) ? new Ok.a(((i) gVar.f1728b).f10372a, new o(this, proto, i11, 1)) : c1534f;
        int i15 = i10;
        Ok.s sVar = new Ok.s((InterfaceC1191j) gVar.f1730d, null, b8, jc.g.y(interfaceC5126e, proto.f56427f), kc.d.G((EnumC5006z) AbstractC5125d.f57115o.e(i10)), proto, (InterfaceC5126e) gVar.f1729c, (I3.k) gVar.f1731e, Intrinsics.areEqual(Gk.e.g((InterfaceC1191j) gVar.f1730d).c(jc.g.y(interfaceC5126e, proto.f56427f)), y.f10435a) ? C5127f.f57126a : (C5127f) gVar.f1732f, (Ok.k) gVar.f1734h, null);
        List list = proto.f56430i;
        Intrinsics.c(list, "proto.typeParameterList");
        b7 = gVar.b(sVar, list, (InterfaceC5126e) gVar.f1729c, (I3.k) gVar.f1731e, (C5127f) gVar.f1732f, (AbstractC5122a) gVar.f1733g);
        C c2 = (C) b7.f1735i;
        Q k10 = AbstractC4694c.k(proto, typeTable);
        dk.u k11 = (k10 == null || (g8 = c2.g(k10)) == null) ? null : Ck.n.k(sVar, g8, aVar);
        InterfaceC1191j interfaceC1191j = (InterfaceC1191j) gVar.f1730d;
        InterfaceC1186e interfaceC1186e = interfaceC1191j instanceof InterfaceC1186e ? (InterfaceC1186e) interfaceC1191j : null;
        dk.u s22 = interfaceC1186e != null ? interfaceC1186e.s2() : null;
        Intrinsics.d(typeTable, "typeTable");
        List list2 = proto.f56433l;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List contextReceiverTypeIdList = proto.m;
            Intrinsics.c(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list3 = contextReceiverTypeIdList;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (Integer it : list3) {
                Intrinsics.c(it, "it");
                arrayList.add(typeTable.b(it.intValue()));
            }
            list2 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        for (Object obj : list2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            dk.u e10 = Ck.n.e(sVar, c2.g((Q) obj), null, c1534f, i16);
            if (e10 != null) {
                arrayList2.add(e10);
            }
            i16 = i17;
        }
        List b10 = c2.b();
        s sVar2 = (s) b7.f1736j;
        List list4 = proto.f56434o;
        Intrinsics.c(list4, "proto.valueParameterList");
        sVar.r3(k11, s22, arrayList2, b10, sVar2.g(list4, proto, 1), c2.g(AbstractC4694c.l(proto, typeTable)), j.d((EnumC4980A) AbstractC5125d.f57107e.e(i15)), kc.d.u((f0) AbstractC5125d.f57106d.e(i15)), kotlin.collections.t.f50853a);
        sVar.m = AbstractC5125d.f57116p.e(i15).booleanValue();
        sVar.n = AbstractC5125d.f57117q.e(i15).booleanValue();
        sVar.f42894o = AbstractC5125d.f57120t.e(i15).booleanValue();
        sVar.f42895p = AbstractC5125d.f57118r.e(i15).booleanValue();
        sVar.f42896q = AbstractC5125d.f57119s.e(i15).booleanValue();
        sVar.u = AbstractC5125d.u.e(i15).booleanValue();
        sVar.f42897r = AbstractC5125d.f57121v.e(i15).booleanValue();
        sVar.f42900v = !AbstractC5125d.f57122w.e(i15).booleanValue();
        ((i) gVar.f1728b).m.getClass();
        Intrinsics.d(typeTable, "typeTable");
        return sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0153  */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [dk.K] */
    /* JADX WARN: Type inference failed for: r3v27, types: [Pk.h] */
    /* JADX WARN: Type inference failed for: r6v0, types: [Ok.r, ak.L, ak.b, dk.I, dk.n] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ok.r f(uk.G r29) {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Mk.s.f(uk.G):Ok.r");
    }

    public final List g(List list, AbstractC0117n abstractC0117n, int i10) {
        int collectionSizeOrDefault;
        s sVar = this;
        B9.g gVar = sVar.f10419a;
        I3.k typeTable = (I3.k) gVar.f1731e;
        C c2 = (C) gVar.f1735i;
        InterfaceC1191j interfaceC1191j = (InterfaceC1191j) gVar.f1730d;
        Intrinsics.b(interfaceC1191j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC1183b interfaceC1183b = (InterfaceC1183b) interfaceC1191j;
        InterfaceC1191j j10 = interfaceC1183b.j();
        Intrinsics.c(j10, "callableDescriptor.containingDeclaration");
        v a2 = sVar.a(j10);
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        int i11 = 0;
        for (Object obj : list2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Z z5 = (Z) obj;
            int i13 = (z5.f56160c & 1) == 1 ? z5.f56161d : 0;
            InterfaceC1536h vVar = (a2 == null || !AbstractC5125d.f57105c.e(i13).booleanValue()) ? C1535g.f23178a : new Ok.v(((i) gVar.f1728b).f10372a, new r(sVar, a2, abstractC0117n, i10, i11, z5));
            C5435f y6 = jc.g.y((InterfaceC5126e) gVar.f1729c, z5.f56162e);
            AbstractC0744z g8 = c2.g(AbstractC4694c.r(z5, typeTable));
            boolean booleanValue = AbstractC5125d.f57096G.e(i13).booleanValue();
            boolean booleanValue2 = AbstractC5125d.f57097H.e(i13).booleanValue();
            boolean booleanValue3 = AbstractC5125d.f57098I.e(i13).booleanValue();
            Intrinsics.d(typeTable, "typeTable");
            int i14 = z5.f56160c;
            AbstractC0744z abstractC0744z = null;
            Q b7 = (i14 & 16) == 16 ? z5.f56165h : (i14 & 32) == 32 ? typeTable.b(z5.f56166i) : null;
            if (b7 != null) {
                abstractC0744z = c2.g(b7);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new S(interfaceC1183b, null, i11, vVar, y6, g8, booleanValue, booleanValue2, booleanValue3, abstractC0744z, InterfaceC1170N.f20014i0));
            sVar = this;
            arrayList = arrayList2;
            i11 = i12;
        }
        return CollectionsKt.G0(arrayList);
    }
}
