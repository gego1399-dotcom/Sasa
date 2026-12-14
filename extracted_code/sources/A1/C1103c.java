package a1;

import S0.D0;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

/* renamed from: a1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1103c extends AbstractC4836q implements D0 {

    /* renamed from: o, reason: collision with root package name */
    public boolean f19618o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f19619p;

    /* renamed from: q, reason: collision with root package name */
    public Function1 f19620q;

    public C1103c(boolean z5, boolean z6, Function1 function1) {
        this.f19618o = z5;
        this.f19619p = z6;
        this.f19620q = function1;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        this.f19620q.invoke(interfaceC1098A);
    }

    @Override // S0.D0
    public final boolean q() {
        return this.f19619p;
    }

    @Override // S0.D0
    public final boolean u0() {
        return this.f19618o;
    }
}
