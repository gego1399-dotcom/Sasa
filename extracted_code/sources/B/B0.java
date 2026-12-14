package B;

import h0.InterfaceC3475b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class B0 {

    /* renamed from: a, reason: collision with root package name */
    public final Q0 f965a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f966b = androidx.compose.runtime.d.j(null);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f967c;

    public B0(I0 i02, Q0 q02, String str) {
        this.f967c = i02;
        this.f965a = q02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final A0 a(Function1 function1, Function1 function12) {
        InterfaceC3475b0 interfaceC3475b0 = this.f966b;
        A0 a02 = (A0) ((h0.H0) interfaceC3475b0).getValue();
        I0 i02 = this.f967c;
        if (a02 == null) {
            Object invoke = function12.invoke(i02.f1015a.C2());
            Object invoke2 = function12.invoke(i02.f1015a.C2());
            Q0 q02 = this.f965a;
            AbstractC0159s abstractC0159s = (AbstractC0159s) q02.f1066a.invoke(invoke2);
            abstractC0159s.d();
            E0 e02 = new E0(i02, invoke, abstractC0159s, q02);
            a02 = new A0(this, e02, function1, function12);
            ((h0.H0) interfaceC3475b0).setValue(a02);
            i02.f1023i.add(e02);
        }
        a02.f963c = (Lambda) function12;
        a02.f962b = function1;
        a02.c(i02.f());
        return a02;
    }
}
