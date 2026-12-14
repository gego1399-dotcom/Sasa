package Ok;

import Ak.AbstractC0105b;
import ak.C1195n;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import bk.InterfaceC1536h;
import dk.I;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;
import uk.G;
import wk.AbstractC5125d;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class r extends I implements b {

    /* renamed from: A, reason: collision with root package name */
    public final G f11542A;

    /* renamed from: B, reason: collision with root package name */
    public final InterfaceC5126e f11543B;

    /* renamed from: C, reason: collision with root package name */
    public final I3.k f11544C;

    /* renamed from: D, reason: collision with root package name */
    public final C5127f f11545D;

    /* renamed from: E, reason: collision with root package name */
    public final k f11546E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(InterfaceC1191j containingDeclaration, InterfaceC1168L interfaceC1168L, InterfaceC1536h annotations, int i10, C1195n visibility, boolean z5, C5435f name, int i11, boolean z6, boolean z10, boolean z11, boolean z12, boolean z13, G proto, InterfaceC5126e nameResolver, I3.k typeTable, C5127f versionRequirementTable, k kVar) {
        super(containingDeclaration, interfaceC1168L, annotations, i10, visibility, z5, name, i11, InterfaceC1170N.f20014i0, z6, z10, z13, z11, z12);
        Intrinsics.d(containingDeclaration, "containingDeclaration");
        Intrinsics.d(annotations, "annotations");
        AbstractC3533l.p(i10, "modality");
        Intrinsics.d(visibility, "visibility");
        Intrinsics.d(name, "name");
        AbstractC3533l.p(i11, "kind");
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        Intrinsics.d(versionRequirementTable, "versionRequirementTable");
        this.f11542A = proto;
        this.f11543B = nameResolver;
        this.f11544C = typeTable;
        this.f11545D = versionRequirementTable;
        this.f11546E = kVar;
    }

    @Override // dk.I
    public final I f3(InterfaceC1191j newOwner, int i10, C1195n newVisibility, InterfaceC1168L interfaceC1168L, int i11, C5435f newName) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "newModality");
        Intrinsics.d(newVisibility, "newVisibility");
        AbstractC3533l.p(i11, "kind");
        Intrinsics.d(newName, "newName");
        return new r(newOwner, interfaceC1168L, getAnnotations(), i10, newVisibility, this.f42784f, newName, i11, this.n, this.f42791o, isExternal(), this.f42794r, this.f42792p, this.f11542A, this.f11543B, this.f11544C, this.f11545D, this.f11546E);
    }

    @Override // dk.I, ak.InterfaceC1205x
    public final boolean isExternal() {
        return AbstractC5125d.f57093D.e(this.f11542A.f56004d).booleanValue();
    }

    @Override // Ok.l
    public final I3.k j0() {
        return this.f11544C;
    }

    @Override // Ok.l
    public final AbstractC0105b j1() {
        return this.f11542A;
    }

    public final G l3() {
        return this.f11542A;
    }

    @Override // Ok.l
    public final InterfaceC5126e p0() {
        return this.f11543B;
    }

    @Override // Ok.l
    public final k t0() {
        return this.f11546E;
    }
}
