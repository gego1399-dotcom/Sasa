package y0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* renamed from: y0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5285c extends AbstractC4836q implements InterfaceC5287e {

    /* renamed from: o, reason: collision with root package name */
    public Function1 f57981o;

    /* renamed from: p, reason: collision with root package name */
    public u f57982p;

    @Override // y0.InterfaceC5287e
    public final void U(u uVar) {
        if (Intrinsics.areEqual(this.f57982p, uVar)) {
            return;
        }
        this.f57982p = uVar;
        this.f57981o.invoke(uVar);
    }
}
