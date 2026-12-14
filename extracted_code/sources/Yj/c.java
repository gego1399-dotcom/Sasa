package Yj;

import Jk.o;
import Pk.l;
import Qk.Q;
import Xj.n;
import ak.AbstractC1177V;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1160D;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import bk.C1535g;
import bk.InterfaceC1536h;
import dk.AbstractC3006b;
import dk.C3013i;
import dk.P;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class c extends AbstractC3006b {

    /* renamed from: l, reason: collision with root package name */
    public static final C5431b f18948l = new C5431b(n.f18484j, C5435f.e("Function"));
    public static final C5431b m = new C5431b(n.f18482h, C5435f.e("KFunction"));

    /* renamed from: e, reason: collision with root package name */
    public final l f18949e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1160D f18950f;

    /* renamed from: g, reason: collision with root package name */
    public final e f18951g;

    /* renamed from: h, reason: collision with root package name */
    public final int f18952h;

    /* renamed from: i, reason: collision with root package name */
    public final b f18953i;

    /* renamed from: j, reason: collision with root package name */
    public final f f18954j;

    /* renamed from: k, reason: collision with root package name */
    public final List f18955k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar, Nk.d containingDeclaration, e eVar, int i10) {
        super(lVar, eVar.a(i10));
        int collectionSizeOrDefault;
        Intrinsics.d(containingDeclaration, "containingDeclaration");
        this.f18949e = lVar;
        this.f18950f = containingDeclaration;
        this.f18951g = eVar;
        this.f18952h = i10;
        this.f18953i = new b(this);
        this.f18954j = new f(lVar, this);
        ArrayList arrayList = new ArrayList();
        Qj.g gVar = new Qj.g(1, i10, 1);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(gVar, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = gVar.iterator();
        while (((Qj.f) it).f12962c) {
            arrayList.add(P.h3(this, 2, C5435f.e("P" + ((x) it).nextInt()), arrayList.size(), this.f18949e));
            arrayList2.add(Unit.INSTANCE);
        }
        arrayList.add(P.h3(this, 3, C5435f.e("R"), arrayList.size(), this.f18949e));
        this.f18955k = CollectionsKt.G0(arrayList);
    }

    @Override // ak.InterfaceC1186e
    public final /* bridge */ /* synthetic */ InterfaceC1186e A1() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        return CollectionsKt.emptyList();
    }

    @Override // ak.InterfaceC1186e
    public final AbstractC1177V M0() {
        return null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final int P1() {
        return 2;
    }

    @Override // ak.InterfaceC1186e
    public final Collection T() {
        return CollectionsKt.emptyList();
    }

    @Override // ak.InterfaceC1186e
    public final boolean a1() {
        return false;
    }

    @Override // ak.InterfaceC1192k
    public final InterfaceC1170N b() {
        return InterfaceC1170N.f20014i0;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return false;
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return C1535g.f23178a;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n PUBLIC = AbstractC1196o.f20042e;
        Intrinsics.c(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // ak.InterfaceC1186e
    public final boolean h1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final /* bridge */ /* synthetic */ C3013i i0() {
        return null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean isExternal() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        return false;
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        return this.f18950f;
    }

    @Override // dk.y
    public final o n(Rk.f fVar) {
        return this.f18954j;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        return this.f18955k;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        return 4;
    }

    @Override // ak.InterfaceC1186e
    public final boolean q() {
        return false;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final boolean r2() {
        return false;
    }

    public final String toString() {
        String b7 = getName().b();
        Intrinsics.c(b7, "name.asString()");
        return b7;
    }

    @Override // ak.InterfaceC1188g
    public final Q v() {
        return this.f18953i;
    }

    @Override // ak.InterfaceC1186e
    public final /* bridge */ /* synthetic */ o z1() {
        return Jk.n.f8587b;
    }
}
