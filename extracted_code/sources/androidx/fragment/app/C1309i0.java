package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1309i0 implements InterfaceC1307h0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f21507a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21508b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f21509c;

    public C1309i0(k0 k0Var, int i10, int i11) {
        this.f21509c = k0Var;
        this.f21507a = i10;
        this.f21508b = i11;
    }

    @Override // androidx.fragment.app.InterfaceC1307h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        k0 k0Var = this.f21509c;
        I i10 = k0Var.f21515A;
        if (i10 == null || this.f21507a >= 0 || !i10.getChildFragmentManager().R()) {
            return k0Var.T(arrayList, arrayList2, null, this.f21507a, this.f21508b);
        }
        return false;
    }
}
