package Uj;

import Rj.InterfaceC0855k;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class K extends j0 implements InterfaceC0855k {

    /* renamed from: i, reason: collision with root package name */
    public final L f16261i;

    public K(L l10) {
        this.f16261i = l10;
    }

    @Override // Rj.p
    public final Rj.x d() {
        return this.f16261i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.f16261i.c(obj, obj2);
        return Unit.INSTANCE;
    }

    @Override // Uj.f0
    public final l0 x() {
        return this.f16261i;
    }
}
