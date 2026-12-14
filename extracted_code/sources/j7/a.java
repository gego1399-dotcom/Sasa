package J7;

import G7.d;
import I8.b;
import N8.c;
import O7.g;
import androidx.lifecycle.g0;
import com.checkout.components.ui.model.CardScheme;
import com.talabat.R;
import dl.J;
import gl.l0;
import h0.H0;
import hh.C3598b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import za.i;

/* loaded from: classes3.dex */
public final class a extends d {

    /* renamed from: H, reason: collision with root package name */
    public final D7.a f8274H;

    /* renamed from: I, reason: collision with root package name */
    public final g f8275I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(L8.a styleMapper, L8.a stateMapper, D7.a cardValidator, g paymentStateManager, Z9.d style, O8.a resourceProvider, Function0 onChangeInvocation) {
        super(styleMapper, stateMapper, paymentStateManager, resourceProvider, style, onChangeInvocation);
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(stateMapper, "stateMapper");
        Intrinsics.d(cardValidator, "cardValidator");
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(style, "style");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(onChangeInvocation, "onChangeInvocation");
        this.f8274H = cardValidator;
        this.f8275I = paymentStateManager;
        ((H0) this.f5587D).setValue(Boolean.TRUE);
        J.x(g0.e(this), null, null, new C3598b(this, null, 8), 3);
    }

    @Override // G7.d
    public final void C(b bVar) {
        b(false);
    }

    @Override // G7.d
    public final void D(String validInputText) {
        Object value;
        Intrinsics.d(validInputText, "validInputText");
        x().f18687a.f18689a.setValue(validInputText);
        l0 l0Var = this.f8275I.f11196j;
        do {
            value = l0Var.getValue();
        } while (!l0Var.h(value, validInputText));
    }

    @Override // G7.d
    public final c G(String inputText) {
        Object value;
        Intrinsics.d(inputText, "inputText");
        String cvv = (String) x().f18687a.f18689a.getValue();
        g gVar = this.f8275I;
        CardScheme cardScheme = (CardScheme) gVar.f11192f.getValue();
        D7.a aVar = this.f8274H;
        aVar.getClass();
        Intrinsics.d(cvv, "cvv");
        Intrinsics.d(cardScheme, "cardScheme");
        c bVar = i.a0(cvv, cardScheme.getCvvLength()) ? new N8.b(Unit.INSTANCE) : new N8.a(new X9.a("ValidationError:1003", ((O8.a) aVar.f3403b.f200b).a(R.string.cko_card_security_code_invalid)));
        l0 l0Var = gVar.f11200p;
        do {
            value = l0Var.getValue();
            ((Boolean) value).getClass();
        } while (!l0Var.h(value, Boolean.valueOf(bVar instanceof N8.b)));
        return bVar;
    }

    @Override // G7.d
    public final boolean z(char c2) {
        return Character.isDigit(c2);
    }
}
