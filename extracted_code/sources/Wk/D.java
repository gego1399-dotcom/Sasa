package Wk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class D implements InterfaceC1044e {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f18038a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18039b;

    public D(String str, Function1 function1) {
        this.f18038a = function1;
        this.f18039b = "must return ".concat(str);
    }

    @Override // Wk.InterfaceC1044e
    public final String a(lk.e eVar) {
        return im.c.B(this, eVar);
    }

    @Override // Wk.InterfaceC1044e
    public final boolean b(lk.e eVar) {
        return Intrinsics.areEqual(eVar.f42888g, this.f18038a.invoke(Gk.e.e(eVar)));
    }

    @Override // Wk.InterfaceC1044e
    public final String getDescription() {
        return this.f18039b;
    }
}
