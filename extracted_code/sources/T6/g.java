package t6;

import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.checkout.components.interfaces.model.PaymentState;
import e0.t1;
import e0.u1;
import gl.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ul.h;
import wl.AbstractC5155i0;
import z9.C5408e;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55129a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f55130b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f55129a = i10;
        this.f55130b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String closeInAppMessageView$lambda$25;
        Object value;
        switch (this.f55129a) {
            case 0:
                closeInAppMessageView$lambda$25 = DefaultInAppMessageViewWrapper.closeInAppMessageView$lambda$25((DefaultInAppMessageViewWrapper) this.f55130b);
                return closeInAppMessageView$lambda$25;
            case 1:
                l0 l0Var = ((t7.d) this.f55130b).f55136a.f11203s;
                do {
                    value = l0Var.getValue();
                    ((Boolean) value).getClass();
                } while (!l0Var.h(value, Boolean.FALSE));
                return Unit.INSTANCE;
            case 2:
                h hVar = (h) this.f55130b;
                return Integer.valueOf(AbstractC5155i0.e(hVar, hVar.f56469k));
            case 3:
                ((l0) ((C5408e) ((R9.b) this.f55130b).f13820g).f59075a).i(PaymentState.Default.INSTANCE);
                return Unit.INSTANCE;
            default:
                return (u1) ((t1) this.f55130b).f43756b.f44365h.getValue();
        }
    }
}
