package dk;

import ak.InterfaceC1165I;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import bk.C1535g;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class w extends AbstractC3017m implements InterfaceC1165I {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f42910h;

    /* renamed from: c, reason: collision with root package name */
    public final C3001A f42911c;

    /* renamed from: d, reason: collision with root package name */
    public final C5432c f42912d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.i f42913e;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.i f42914f;

    /* renamed from: g, reason: collision with root package name */
    public final Jk.k f42915g;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f42910h = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(w.class), "fragments", "getFragments()Ljava/util/List;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(w.class), "empty", "getEmpty()Z"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(C3001A c3001a, C5432c fqName, Pk.l storageManager) {
        super(C1535g.f23178a, fqName.g());
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(storageManager, "storageManager");
        this.f42911c = c3001a;
        this.f42912d = fqName;
        this.f42913e = storageManager.b(new v(this, 1));
        this.f42914f = storageManager.b(new v(this, 0));
        this.f42915g = new Jk.k(storageManager, new v(this, 2));
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.t(this, obj);
    }

    public final boolean equals(Object obj) {
        InterfaceC1165I interfaceC1165I = obj instanceof InterfaceC1165I ? (InterfaceC1165I) obj : null;
        if (interfaceC1165I == null) {
            return false;
        }
        w wVar = (w) interfaceC1165I;
        return Intrinsics.areEqual(this.f42912d, wVar.f42912d) && Intrinsics.areEqual(this.f42911c, wVar.f42911c);
    }

    public final int hashCode() {
        return this.f42912d.hashCode() + (this.f42911c.hashCode() * 31);
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        C5432c c5432c = this.f42912d;
        if (c5432c.d()) {
            return null;
        }
        return this.f42911c.Q1(c5432c.e());
    }
}
