package dk;

import ak.AbstractC1204w;
import ak.C1203v;
import ak.InterfaceC1164H;
import ak.InterfaceC1165I;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1206y;
import bk.C1535g;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;
import zk.C5435f;

/* renamed from: dk.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3001A extends AbstractC3017m implements InterfaceC1206y {

    /* renamed from: c, reason: collision with root package name */
    public final Pk.l f42744c;

    /* renamed from: d, reason: collision with root package name */
    public final Xj.h f42745d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f42746e;

    /* renamed from: f, reason: collision with root package name */
    public final F f42747f;

    /* renamed from: g, reason: collision with root package name */
    public z f42748g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1164H f42749h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f42750i;

    /* renamed from: j, reason: collision with root package name */
    public final Pk.e f42751j;

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f42752k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3001A(C5435f moduleName, Pk.l lVar, Xj.h hVar, int i10) {
        super(C1535g.f23178a, moduleName);
        Intrinsics.d(moduleName, "moduleName");
        this.f42744c = lVar;
        this.f42745d = hVar;
        if (!moduleName.f59216b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f42746e = kotlin.collections.t.f50853a;
        F.f42764a.getClass();
        F f6 = (F) e2(C3004D.f42762b);
        this.f42747f = f6 == null ? E.f42763b : f6;
        this.f42750i = true;
        this.f42751j = lVar.c(new com.shakebugs.shake.internal.D(17, this));
        this.f42752k = LazyKt.lazy(new Xj.k(this, 2));
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.w(this, obj);
    }

    @Override // ak.InterfaceC1206y
    public final InterfaceC1165I Q1(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        c3();
        return (InterfaceC1165I) this.f42751j.invoke(fqName);
    }

    @Override // ak.InterfaceC1206y
    public final List X1() {
        z zVar = this.f42748g;
        if (zVar != null) {
            return zVar.f42923b;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f59215a;
        Intrinsics.c(str, "name.toString()");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }

    public final void c3() {
        if (this.f42750i) {
            return;
        }
        if (e2(AbstractC1204w.f20056a) != null) {
            throw new ClassCastException();
        }
        String message = "Accessing invalid module descriptor " + this;
        Intrinsics.d(message, "message");
        throw new C1203v(message);
    }

    @Override // ak.InterfaceC1206y
    public final Collection e(C5432c fqName, Function1 nameFilter) {
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameFilter, "nameFilter");
        c3();
        c3();
        return ((C3016l) this.f42752k.getValue()).e(fqName, nameFilter);
    }

    @Override // ak.InterfaceC1206y
    public final Object e2(D2.a capability) {
        Intrinsics.d(capability, "capability");
        Object obj = this.f42746e.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // ak.InterfaceC1206y
    public final Xj.h i() {
        return this.f42745d;
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        return null;
    }

    @Override // ak.InterfaceC1206y
    public final boolean s1(InterfaceC1206y targetModule) {
        Intrinsics.d(targetModule, "targetModule");
        if (Intrinsics.areEqual(this, targetModule)) {
            return true;
        }
        z zVar = this.f42748g;
        Intrinsics.checkNotNull(zVar);
        zVar.getClass();
        return CollectionsKt.D(kotlin.collections.u.f50854a, targetModule) || X1().contains(targetModule) || targetModule.X1().contains(this);
    }

    @Override // dk.AbstractC3017m
    public final String toString() {
        String b32 = AbstractC3017m.b3(this);
        return this.f42750i ? b32 : b32.concat(" !isValid");
    }
}
