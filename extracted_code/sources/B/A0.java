package B;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class A0 implements h0.O0 {

    /* renamed from: a, reason: collision with root package name */
    public final E0 f961a;

    /* renamed from: b, reason: collision with root package name */
    public Function1 f962b;

    /* renamed from: c, reason: collision with root package name */
    public Lambda f963c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B0 f964d;

    /* JADX WARN: Multi-variable type inference failed */
    public A0(B0 b0, E0 e02, Function1 function1, Function1 function12) {
        this.f964d = b0;
        this.f961a = e02;
        this.f962b = function1;
        this.f963c = (Lambda) function12;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void c(C0 c0) {
        Object invoke = this.f963c.invoke(c0.a());
        boolean h6 = this.f964d.f967c.h();
        E0 e02 = this.f961a;
        if (h6) {
            e02.i(this.f963c.invoke(c0.b()), invoke, (A) this.f962b.invoke(c0));
        } else {
            e02.j(invoke, (A) this.f962b.invoke(c0));
        }
    }

    @Override // h0.O0
    public final Object getValue() {
        c(this.f964d.f967c.f());
        return ((h0.H0) this.f961a.f987j).getValue();
    }
}
