package ak;

import Qk.C0732m;
import bk.C1535g;
import bk.InterfaceC1536h;
import dk.AbstractC3014j;
import dk.C3013i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: ak.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1158B extends AbstractC3014j {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f20000g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f20001h;

    /* renamed from: i, reason: collision with root package name */
    public final C0732m f20002i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1158B(Pk.l lVar, InterfaceC1187f container, C5435f c5435f, boolean z5, int i10) {
        super(lVar, container, c5435f, InterfaceC1170N.f20014i0);
        int collectionSizeOrDefault;
        Intrinsics.d(container, "container");
        this.f20000g = z5;
        Qj.g U12 = androidx.room.I.U1(0, i10);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(U12, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = U12.iterator();
        while (((Qj.f) it).f12962c) {
            int nextInt = ((kotlin.collections.x) it).nextInt();
            arrayList.add(dk.P.h3(this, 1, C5435f.e("T" + nextInt), nextInt, lVar));
        }
        this.f20001h = arrayList;
        this.f20002i = new C0732m(this, AbstractC1204w.c(this), kotlin.collections.o.i(Gk.e.j(this).i().e()), lVar);
    }

    @Override // ak.InterfaceC1186e
    public final InterfaceC1186e A1() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        return kotlin.collections.u.f50854a;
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
        return 1;
    }

    @Override // ak.InterfaceC1186e
    public final Collection T() {
        return CollectionsKt.emptyList();
    }

    @Override // ak.InterfaceC1186e
    public final boolean a1() {
        return false;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return this.f20000g;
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
    public final C3013i i0() {
        return null;
    }

    @Override // dk.AbstractC3014j, ak.InterfaceC1205x
    public final boolean isExternal() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        return false;
    }

    @Override // dk.y
    public final Jk.o n(Rk.f fVar) {
        return Jk.n.f8587b;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        return this.f20001h;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        return 1;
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
        return "class " + getName() + " (not found)";
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        return this.f20002i;
    }

    @Override // ak.InterfaceC1186e
    public final /* bridge */ /* synthetic */ Jk.o z1() {
        return Jk.n.f8587b;
    }
}
