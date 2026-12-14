package f0;

import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class B extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44272c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f44273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(float f6, InterfaceC3475b0 interfaceC3475b0) {
        super(1);
        this.f44272c = f6;
        this.f44273d = interfaceC3475b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j10 = ((C5367e) obj).f58672a;
        float d7 = C5367e.d(j10);
        float f6 = this.f44272c;
        float f10 = d7 * f6;
        float b7 = C5367e.b(j10) * f6;
        InterfaceC3475b0 interfaceC3475b0 = this.f44273d;
        if (C5367e.d(((C5367e) interfaceC3475b0.getValue()).f58672a) != f10 || C5367e.b(((C5367e) interfaceC3475b0.getValue()).f58672a) != b7) {
            interfaceC3475b0.setValue(new C5367e(q1.s.a(f10, b7)));
        }
        return Unit.INSTANCE;
    }
}
