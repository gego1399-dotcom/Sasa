package dk;

import ak.InterfaceC1160D;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1206y;
import bk.C1535g;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: dk.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3003C extends AbstractC3018n implements InterfaceC1160D {

    /* renamed from: e, reason: collision with root package name */
    public final C5432c f42759e;

    /* renamed from: f, reason: collision with root package name */
    public final String f42760f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3003C(InterfaceC1206y module, C5432c fqName) {
        super(module, C1535g.f23178a, fqName.g(), InterfaceC1170N.f20014i0);
        Intrinsics.d(module, "module");
        Intrinsics.d(fqName, "fqName");
        this.f42759e = fqName;
        this.f42760f = "package " + fqName + " of " + module;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.y(this, obj);
    }

    @Override // dk.AbstractC3018n, ak.InterfaceC1192k
    public InterfaceC1170N b() {
        return InterfaceC1170N.f20014i0;
    }

    @Override // dk.AbstractC3018n, ak.InterfaceC1191j
    /* renamed from: d3, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1206y j() {
        InterfaceC1191j j10 = super.j();
        Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC1206y) j10;
    }

    @Override // dk.AbstractC3017m
    public String toString() {
        return this.f42760f;
    }
}
