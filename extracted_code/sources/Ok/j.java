package Ok;

import B.V0;
import Mk.C;
import Mk.w;
import ak.AbstractC1177V;
import ak.C1169M;
import ak.C1171O;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import bk.C1535g;
import bk.InterfaceC1536h;
import dk.AbstractC3006b;
import dk.C3013i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import pi.AbstractC4599j;
import uk.C4991j;
import uk.EnumC4980A;
import uk.EnumC4990i;
import uk.Q;
import uk.X;
import uk.e0;
import uk.f0;
import wk.AbstractC5122a;
import wk.AbstractC5125d;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class j extends AbstractC3006b implements InterfaceC1191j {

    /* renamed from: e, reason: collision with root package name */
    public final C4991j f11502e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC5122a f11503f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC1170N f11504g;

    /* renamed from: h, reason: collision with root package name */
    public final C5431b f11505h;

    /* renamed from: i, reason: collision with root package name */
    public final int f11506i;

    /* renamed from: j, reason: collision with root package name */
    public final C1195n f11507j;

    /* renamed from: k, reason: collision with root package name */
    public final int f11508k;

    /* renamed from: l, reason: collision with root package name */
    public final B9.g f11509l;
    public final Jk.p m;
    public final i n;

    /* renamed from: o, reason: collision with root package name */
    public final C1169M f11510o;

    /* renamed from: p, reason: collision with root package name */
    public final V0 f11511p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1191j f11512q;

    /* renamed from: r, reason: collision with root package name */
    public final Pk.h f11513r;

    /* renamed from: s, reason: collision with root package name */
    public final Pk.i f11514s;

    /* renamed from: t, reason: collision with root package name */
    public final Pk.h f11515t;
    public final Pk.i u;

    /* renamed from: v, reason: collision with root package name */
    public final Pk.h f11516v;

    /* renamed from: w, reason: collision with root package name */
    public final Mk.t f11517w;

    /* renamed from: x, reason: collision with root package name */
    public final InterfaceC1536h f11518x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(B9.g outerContext, C4991j classProto, InterfaceC5126e nameResolver, AbstractC5122a abstractC5122a, InterfaceC1170N sourceElement) {
        super(((Mk.i) outerContext.f1728b).f10372a, jc.g.w(nameResolver, classProto.f56309e).i());
        int i10;
        Intrinsics.d(outerContext, "outerContext");
        Intrinsics.d(classProto, "classProto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(sourceElement, "sourceElement");
        this.f11502e = classProto;
        this.f11503f = abstractC5122a;
        this.f11504g = sourceElement;
        this.f11505h = jc.g.w(nameResolver, classProto.f56309e);
        this.f11506i = Mk.j.d((EnumC4980A) AbstractC5125d.f57107e.e(classProto.f56308d));
        this.f11507j = kc.d.u((f0) AbstractC5125d.f57106d.e(classProto.f56308d));
        EnumC4990i enumC4990i = (EnumC4990i) AbstractC5125d.f57108f.e(classProto.f56308d);
        int i11 = 2;
        int i12 = 4;
        int i13 = 5;
        int i14 = 3;
        int i15 = 1;
        switch (enumC4990i == null ? -1 : w.f10432b[enumC4990i.ordinal()]) {
            case 2:
                i10 = 2;
                break;
            case 3:
                i10 = 3;
                break;
            case 4:
                i10 = 4;
                break;
            case 5:
                i10 = 5;
                break;
            case 6:
            case 7:
                i10 = 6;
                break;
            default:
                i10 = 1;
                break;
        }
        this.f11508k = i10;
        List list = classProto.f56311g;
        Intrinsics.c(list, "classProto.typeParameterList");
        X x10 = classProto.f56301E;
        Intrinsics.c(x10, "classProto.typeTable");
        I3.k kVar = new I3.k(x10);
        C5127f c5127f = C5127f.f57126a;
        e0 e0Var = classProto.f56303G;
        Intrinsics.c(e0Var, "classProto.versionRequirementTable");
        B9.g b7 = outerContext.b(this, list, nameResolver, kVar, AbstractC4599j.h(e0Var), abstractC5122a);
        Mk.i iVar = (Mk.i) b7.f1728b;
        Pk.l storageManager = iVar.f10372a;
        this.f11509l = b7;
        this.m = i10 == 3 ? new Jk.s(storageManager, this) : Jk.n.f8587b;
        this.n = new i(this);
        C1171O c1171o = C1169M.f20009d;
        ((Rk.l) iVar.f10386q).getClass();
        Nk.b bVar = new Nk.b(i15, i14, this);
        c1171o.getClass();
        Intrinsics.d(storageManager, "storageManager");
        this.f11510o = new C1169M(this, storageManager, bVar);
        this.f11511p = i10 == 3 ? new V0(this) : null;
        InterfaceC1191j interfaceC1191j = (InterfaceC1191j) outerContext.f1730d;
        this.f11512q = interfaceC1191j;
        h hVar = new h(this, i12);
        storageManager.getClass();
        this.f11513r = new Pk.h(storageManager, hVar);
        this.f11514s = storageManager.b(new h(this, i14));
        h hVar2 = new h(this, i11);
        storageManager.getClass();
        this.f11515t = new Pk.h(storageManager, hVar2);
        this.u = storageManager.b(new h(this, i13));
        h hVar3 = new h(this, 6);
        storageManager.getClass();
        this.f11516v = new Pk.h(storageManager, hVar3);
        InterfaceC5126e interfaceC5126e = (InterfaceC5126e) b7.f1729c;
        I3.k kVar2 = (I3.k) b7.f1731e;
        j jVar = interfaceC1191j instanceof j ? (j) interfaceC1191j : null;
        this.f11517w = new Mk.t(classProto, interfaceC5126e, kVar2, sourceElement, jVar != null ? jVar.f11517w : null);
        this.f11518x = !AbstractC5125d.f57105c.e(classProto.f56308d).booleanValue() ? C1535g.f23178a : new v(storageManager, new h(this, i15));
    }

    @Override // ak.InterfaceC1186e
    public final InterfaceC1186e A1() {
        return (InterfaceC1186e) this.f11515t.invoke();
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        return (Collection) this.f11514s.invoke();
    }

    @Override // ak.InterfaceC1186e
    public final AbstractC1177V M0() {
        return (AbstractC1177V) this.f11516v.invoke();
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final int P1() {
        return this.f11508k;
    }

    @Override // dk.AbstractC3006b, ak.InterfaceC1186e
    public final List S0() {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        B9.g gVar = this.f11509l;
        I3.k typeTable = (I3.k) gVar.f1731e;
        C4991j c4991j = this.f11502e;
        Intrinsics.d(c4991j, "<this>");
        Intrinsics.d(typeTable, "typeTable");
        List list = c4991j.m;
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            List contextReceiverTypeIdList = c4991j.n;
            Intrinsics.c(contextReceiverTypeIdList, "contextReceiverTypeIdList");
            List<Integer> list2 = contextReceiverTypeIdList;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
            for (Integer it : list2) {
                Intrinsics.c(it, "it");
                arrayList.add(typeTable.b(it.intValue()));
            }
            list = arrayList;
        }
        List list3 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new dk.u(s2(), new Kk.a(this, ((C) gVar.f1735i).g((Q) it2.next()), (C5435f) null), C1535g.f23178a));
        }
        return arrayList2;
    }

    @Override // ak.InterfaceC1186e
    public final Collection T() {
        return (Collection) this.u.invoke();
    }

    @Override // ak.InterfaceC1186e
    public final boolean a1() {
        return AbstractC5125d.f57108f.e(this.f11502e.f56308d) == EnumC4990i.COMPANION_OBJECT;
    }

    @Override // ak.InterfaceC1192k
    public final InterfaceC1170N b() {
        return this.f11504g;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return AbstractC5125d.f57109g.e(this.f11502e.f56308d).booleanValue();
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return this.f11518x;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        return this.f11507j;
    }

    @Override // ak.InterfaceC1186e
    public final boolean h1() {
        return AbstractC5125d.f57114l.e(this.f11502e.f56308d).booleanValue();
    }

    @Override // ak.InterfaceC1186e
    public final C3013i i0() {
        return (C3013i) this.f11513r.invoke();
    }

    @Override // ak.InterfaceC1205x
    public final boolean isExternal() {
        return AbstractC5125d.f57111i.e(this.f11502e.f56308d).booleanValue();
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        if (!AbstractC5125d.f57113k.e(this.f11502e.f56308d).booleanValue()) {
            return false;
        }
        AbstractC5122a abstractC5122a = this.f11503f;
        int i10 = abstractC5122a.f57085b;
        if (i10 >= 1) {
            if (i10 > 1) {
                return false;
            }
            int i11 = abstractC5122a.f57086c;
            if (i11 >= 4 && (i11 > 4 || abstractC5122a.f57087d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        return this.f11512q;
    }

    @Override // dk.y
    public final Jk.o n(Rk.f fVar) {
        C1169M c1169m = this.f11510o;
        Gk.e.j(c1169m.f20011a);
        return (Jk.o) io.sentry.config.a.M(c1169m.f20013c, C1169M.f20010e[0]);
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        return ((C) this.f11509l.f1735i).b();
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        return this.f11506i;
    }

    @Override // ak.InterfaceC1186e
    public final boolean q() {
        return AbstractC5125d.f57113k.e(this.f11502e.f56308d).booleanValue() && this.f11503f.a(1, 4, 2);
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return AbstractC5125d.f57112j.e(this.f11502e.f56308d).booleanValue();
    }

    @Override // ak.InterfaceC1186e
    public final boolean r2() {
        return AbstractC5125d.f57110h.e(this.f11502e.f56308d).booleanValue();
    }

    public final B9.g t() {
        return this.f11509l;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(r1() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        return this.n;
    }

    public final C4991j w() {
        return this.f11502e;
    }

    public final g x() {
        ((Rk.l) ((Mk.i) this.f11509l.f1728b).f10386q).getClass();
        C1169M c1169m = this.f11510o;
        Gk.e.j(c1169m.f20011a);
        return (g) ((Jk.o) io.sentry.config.a.M(c1169m.f20013c, C1169M.f20010e[0]));
    }

    public final AbstractC5122a y() {
        return this.f11503f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002d, code lost:
    
        if (r1 == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Qk.F z(zk.C5435f r6) {
        /*
            r5 = this;
            Ok.g r0 = r5.x()
            ik.b r1 = ik.b.f47209g
            java.util.Collection r6 = r0.c(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
            r1 = 0
            r2 = r0
        L13:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r6.next()
            r4 = r3
            ak.L r4 = (ak.InterfaceC1168L) r4
            dk.u r4 = r4.A0()
            if (r4 != 0) goto L13
            if (r1 == 0) goto L2a
        L28:
            r2 = r0
            goto L30
        L2a:
            r1 = 1
            r2 = r3
            goto L13
        L2d:
            if (r1 != 0) goto L30
            goto L28
        L30:
            ak.L r2 = (ak.InterfaceC1168L) r2
            if (r2 == 0) goto L38
            Qk.z r0 = r2.getType()
        L38:
            Qk.F r0 = (Qk.F) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.j.z(zk.f):Qk.F");
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o z1() {
        return this.m;
    }
}
