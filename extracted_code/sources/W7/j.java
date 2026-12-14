package W7;

import A.B;
import com.checkout.components.interfaces.model.PaymentState;
import dl.C3027D;
import dl.InterfaceC3028E;
import gl.l0;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class j extends Aj.a implements InterfaceC3028E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17646a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17647b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(C3027D.f42929a);
        this.f17647b = kVar;
    }

    @Override // dl.InterfaceC3028E
    public final void handleException(Aj.k kVar, Throwable th2) {
        switch (this.f17646a) {
            case 0:
                k kVar2 = (k) this.f17647b;
                l0 l0Var = kVar2.f17651D;
                Throwable cause = th2.getCause();
                String B10 = cause != null ? B.B(" | caused by ", cause.getClass().getName(), ": ", cause.getMessage()) : null;
                if (B10 == null) {
                    B10 = "";
                }
                String message = th2.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                C4910c c4910c = kVar2.f17675f;
                StringBuilder p10 = j0.f.p("[", th2.getClass().getSimpleName(), "] ", message, ". Cause info: ");
                p10.append(B10);
                K8.c.c(c4910c, "network_scope_uncaught_exception", "NetworkScopeUncaughtException", p10.toString(), kotlin.jvm.internal.k.X(th2), 16);
                if (!(l0Var.getValue() instanceof PaymentState.Declined) && !(l0Var.getValue() instanceof PaymentState.Completed)) {
                    kVar2.u(PaymentState.Default.INSTANCE, null);
                    break;
                }
                break;
            default:
                ((a5.g) this.f17647b).getClass();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a5.g gVar) {
        super(C3027D.f42929a);
        this.f17647b = gVar;
    }
}
