package Ok;

import Qk.AbstractC0722c;
import Qk.F;
import Qk.Q;
import Qk.a0;
import Qk.c0;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1193l;
import bk.InterfaceC1536h;
import com.shakebugs.shake.internal.D;
import dk.AbstractC3018n;
import dk.C3008d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uk.T;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class t extends AbstractC3018n implements l, InterfaceC1189h {

    /* renamed from: e, reason: collision with root package name */
    public final C1195n f11552e;

    /* renamed from: f, reason: collision with root package name */
    public List f11553f;

    /* renamed from: g, reason: collision with root package name */
    public final C3008d f11554g;

    /* renamed from: h, reason: collision with root package name */
    public final Pk.o f11555h;

    /* renamed from: i, reason: collision with root package name */
    public final T f11556i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC5126e f11557j;

    /* renamed from: k, reason: collision with root package name */
    public final I3.k f11558k;

    /* renamed from: l, reason: collision with root package name */
    public final C5127f f11559l;
    public final k m;
    public F n;

    /* renamed from: o, reason: collision with root package name */
    public F f11560o;

    /* renamed from: p, reason: collision with root package name */
    public List f11561p;

    /* renamed from: q, reason: collision with root package name */
    public F f11562q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Pk.o storageManager, InterfaceC1191j containingDeclaration, InterfaceC1536h interfaceC1536h, C5435f c5435f, C1195n visibility, T proto, InterfaceC5126e nameResolver, I3.k typeTable, C5127f versionRequirementTable, k kVar) {
        super(containingDeclaration, interfaceC1536h, c5435f, InterfaceC1170N.f20014i0);
        Intrinsics.d(storageManager, "storageManager");
        Intrinsics.d(containingDeclaration, "containingDeclaration");
        Intrinsics.d(visibility, "visibility");
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        Intrinsics.d(versionRequirementTable, "versionRequirementTable");
        this.f11552e = visibility;
        this.f11554g = new C3008d(this);
        this.f11555h = storageManager;
        this.f11556i = proto;
        this.f11557j = nameResolver;
        this.f11558k = typeTable;
        this.f11559l = versionRequirementTable;
        this.m = kVar;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.o(this, obj);
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // dk.AbstractC3018n, dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1188g c3() {
        return this;
    }

    @Override // ak.InterfaceC1172P
    public final InterfaceC1192k c(a0 substitutor) {
        Intrinsics.d(substitutor, "substitutor");
        if (substitutor.f13018a.e()) {
            return this;
        }
        InterfaceC1191j containingDeclaration = j();
        Intrinsics.c(containingDeclaration, "containingDeclaration");
        InterfaceC1536h annotations = getAnnotations();
        Intrinsics.c(annotations, "annotations");
        C5435f name = getName();
        Intrinsics.c(name, "name");
        t tVar = new t(this.f11555h, containingDeclaration, annotations, name, this.f11552e, this.f11556i, this.f11557j, this.f11558k, this.f11559l, this.m);
        tVar.g3(o(), AbstractC0722c.b(substitutor.g(1, f3())), AbstractC0722c.b(substitutor.g(1, e3())));
        return tVar;
    }

    @Override // dk.AbstractC3018n
    public final InterfaceC1192k c3() {
        return this;
    }

    public final InterfaceC1186e d3() {
        if (AbstractC0722c.j(e3())) {
            return null;
        }
        InterfaceC1188g j10 = e3().x().j();
        if (j10 instanceof InterfaceC1186e) {
            return (InterfaceC1186e) j10;
        }
        return null;
    }

    public final F e3() {
        F f6 = this.f11560o;
        if (f6 != null) {
            return f6;
        }
        Intrinsics.k("expandedType");
        throw null;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return c0.d(f3(), new D(16, this), null);
    }

    public final F f3() {
        F f6 = this.n;
        if (f6 != null) {
            return f6;
        }
        Intrinsics.k("underlyingType");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3(java.util.List r25, Qk.F r26, Qk.F r27) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.t.g3(java.util.List, Qk.F, Qk.F):void");
    }

    @Override // ak.InterfaceC1205x
    public final C1195n getVisibility() {
        return this.f11552e;
    }

    @Override // ak.InterfaceC1205x
    public final boolean isExternal() {
        return false;
    }

    @Override // Ok.l
    public final I3.k j0() {
        throw null;
    }

    @Override // ak.InterfaceC1188g
    public final F m() {
        F f6 = this.f11562q;
        if (f6 != null) {
            return f6;
        }
        Intrinsics.k("defaultTypeImpl");
        throw null;
    }

    @Override // ak.InterfaceC1189h
    public final List o() {
        List list = this.f11553f;
        if (list != null) {
            return list;
        }
        Intrinsics.k("declaredTypeParametersImpl");
        throw null;
    }

    @Override // Ok.l
    public final InterfaceC5126e p0() {
        throw null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return false;
    }

    @Override // Ok.l
    public final k t0() {
        return this.m;
    }

    @Override // dk.AbstractC3017m
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // ak.InterfaceC1188g
    public final Q v() {
        return this.f11554g;
    }

    @Override // dk.AbstractC3018n, dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1191j c3() {
        return this;
    }
}
