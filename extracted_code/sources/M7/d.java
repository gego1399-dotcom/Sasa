package M7;

import O7.g;
import aa.C1137c;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.checkout.components.interfaces.component.PaymentButtonAction;
import com.checkout.components.interfaces.component.PaymentStateWriter;
import dl.J;
import gl.C3434V;
import gl.InterfaceC3447i;
import gl.a0;
import gl.d0;
import gl.l0;
import h0.H0;
import h0.InterfaceC3475b0;
import hh.C3598b;
import j6.C3927b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final O8.a f10213A;

    /* renamed from: B, reason: collision with root package name */
    public final PaymentButtonAction f10214B;

    /* renamed from: C, reason: collision with root package name */
    public final C3927b f10215C;

    /* renamed from: D, reason: collision with root package name */
    public final Function1 f10216D;

    /* renamed from: E, reason: collision with root package name */
    public final PaymentStateWriter f10217E;

    /* renamed from: F, reason: collision with root package name */
    public final Function1 f10218F;

    /* renamed from: G, reason: collision with root package name */
    public final K8.a f10219G;

    /* renamed from: H, reason: collision with root package name */
    public final Y9.c f10220H;

    /* renamed from: I, reason: collision with root package name */
    public final C1137c f10221I;

    /* renamed from: J, reason: collision with root package name */
    public final InterfaceC3475b0 f10222J;

    /* renamed from: K, reason: collision with root package name */
    public final C3434V f10223K;

    /* renamed from: y, reason: collision with root package name */
    public final g f10224y;

    /* renamed from: z, reason: collision with root package name */
    public final B7.a f10225z;

    public d(Z9.a aVar, V9.b bVar, V9.a aVar2, g paymentStateManager, B7.a tokenRepository, O8.a resourceProvider, PaymentButtonAction paymentButtonAction, C3927b c3927b, Function1 function1, PaymentStateWriter paymentStateWriter, Function1 function12, K8.a logDetails) {
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(tokenRepository, "tokenRepository");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(paymentButtonAction, "paymentButtonAction");
        Intrinsics.d(paymentStateWriter, "paymentStateWriter");
        Intrinsics.d(logDetails, "logDetails");
        this.f10224y = paymentStateManager;
        this.f10225z = tokenRepository;
        this.f10213A = resourceProvider;
        this.f10214B = paymentButtonAction;
        this.f10215C = c3927b;
        this.f10216D = function1;
        this.f10217E = paymentStateWriter;
        this.f10218F = function12;
        this.f10219G = logDetails;
        Y9.c cVar = (Y9.c) aVar2.a(aVar);
        this.f10220H = cVar;
        this.f10221I = bVar.a(aVar);
        Boolean bool = Boolean.TRUE;
        this.f10222J = androidx.compose.runtime.d.j(bool);
        this.f10223K = a0.s((InterfaceC3447i) paymentStateManager.f11185A.getValue(), g0.e(this), d0.f45603a, Boolean.FALSE);
        ((H0) cVar.f18694a).setValue(bool);
        J.x(g0.e(this), null, null, new C3598b(this, null, 6), 3);
    }

    public final void b(boolean z5) {
        Object value;
        l0 l0Var = this.f10224y.f11203s;
        do {
            value = l0Var.getValue();
            ((Boolean) value).getClass();
        } while (!l0Var.h(value, Boolean.FALSE));
        if (z5) {
            ((H0) this.f10222J).setValue(Boolean.TRUE);
        }
    }
}
