package H7;

import G7.d;
import N8.c;
import O7.g;
import com.talabat.R;
import gl.l0;
import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class b extends d {

    /* renamed from: H, reason: collision with root package name */
    public final g f6190H;

    /* renamed from: I, reason: collision with root package name */
    public final O8.a f6191I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(L8.a styleMapper, L8.a stateMapper, g paymentStateManager, O8.a resourceProvider, Z9.d inputStyle, Function0 onChangeInvocation) {
        super(styleMapper, stateMapper, paymentStateManager, resourceProvider, inputStyle, onChangeInvocation);
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(stateMapper, "stateMapper");
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(inputStyle, "inputStyle");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(onChangeInvocation, "onChangeInvocation");
        this.f6190H = paymentStateManager;
        this.f6191I = resourceProvider;
        ((H0) this.f5587D).setValue(Boolean.TRUE);
        Object value = paymentStateManager.f11197k.getValue();
        String str = (String) (StringsKt.G1((String) value) ? null : value);
        if (str != null) {
            x().f18687a.f18689a.setValue(str);
        }
    }

    @Override // G7.d
    public final void C(I8.b bVar) {
        b(false);
    }

    @Override // G7.d
    public final void D(String validInputText) {
        Object value;
        Intrinsics.d(validInputText, "validInputText");
        l0 l0Var = this.f6190H.f11197k;
        do {
            value = l0Var.getValue();
        } while (!l0Var.h(value, validInputText));
    }

    @Override // G7.d
    public final String E(String input) {
        Intrinsics.d(input, "input");
        return R7.b.c(input);
    }

    @Override // G7.d
    public final c G(String inputText) {
        Object value;
        Object value2;
        Intrinsics.d(inputText, "inputText");
        boolean G1 = StringsKt.G1(inputText);
        g gVar = this.f6190H;
        if (G1) {
            l0 l0Var = gVar.f11202r;
            do {
                value = l0Var.getValue();
                ((Boolean) value).getClass();
            } while (!l0Var.h(value, Boolean.FALSE));
            return new N8.a(new X9.a("ValidationError:1000", this.f6191I.a(R.string.cko_form_required)));
        }
        l0 l0Var2 = gVar.f11202r;
        do {
            value2 = l0Var2.getValue();
            ((Boolean) value2).getClass();
        } while (!l0Var2.h(value2, Boolean.TRUE));
        return new N8.b(Unit.INSTANCE);
    }

    @Override // G7.d
    public final boolean z(char c2) {
        Regex regex = R7.b.f13785a;
        return !Character.isDigit(c2);
    }
}
