package L7;

import G7.d;
import I8.b;
import N8.c;
import O7.g;
import androidx.lifecycle.g0;
import com.talabat.R;
import dl.J;
import gl.l0;
import hh.C3598b;
import java.util.Calendar;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class a extends d {

    /* renamed from: H, reason: collision with root package name */
    public final D7.a f9795H;

    /* renamed from: I, reason: collision with root package name */
    public final g f9796I;

    /* renamed from: J, reason: collision with root package name */
    public final O8.a f9797J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(L8.a styleMapper, L8.a stateMapper, D7.a cardValidator, g paymentStateManager, Z9.d inputStyle, O8.a resourceProvider, Function0 onChangeInvocation) {
        super(styleMapper, stateMapper, paymentStateManager, resourceProvider, inputStyle, onChangeInvocation);
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(stateMapper, "stateMapper");
        Intrinsics.d(cardValidator, "cardValidator");
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(inputStyle, "inputStyle");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(onChangeInvocation, "onChangeInvocation");
        this.f9795H = cardValidator;
        this.f9796I = paymentStateManager;
        this.f9797J = resourceProvider;
        J.x(g0.e(this), null, null, new C3598b(this, null, 4), 3);
    }

    @Override // G7.d
    public final void C(b bVar) {
        Object value;
        l0 l0Var = this.f9796I.f11199o;
        do {
            value = l0Var.getValue();
            ((Boolean) value).getClass();
        } while (!l0Var.h(value, Boolean.FALSE));
        if (Intrinsics.areEqual(bVar.f7609b, "ValidationError:1002")) {
            F(this.f9797J.a(R.string.cko_card_expiry_date_invalid));
            return;
        }
        String str = (String) x().f18687a.f18689a.getValue();
        x().f18687a.f18690b.setValue(Integer.valueOf((Ol.d.D(str) || Ol.d.A(str)) ? 3 : 4));
        b(false);
    }

    @Override // G7.d
    public final void D(String validInputText) {
        Intrinsics.d(validInputText, "validInputText");
        x().f18687a.f18690b.setValue(Integer.valueOf((Ol.d.D(validInputText) || Ol.d.A(validInputText)) ? 3 : 4));
        x().f18687a.f18689a.setValue(validInputText);
        this.f9796I.f11191e.i(x().f18687a.f18689a.getValue());
    }

    @Override // G7.d
    public final c G(String inputText) {
        c aVar;
        Object value;
        boolean z5;
        Integer o12;
        Intrinsics.d(inputText, "inputText");
        D7.a aVar2 = this.f9795H;
        aVar2.getClass();
        Pair pair = (Ol.d.D(inputText) || Ol.d.A(inputText)) ? new Pair("0".concat(StringsKt.d2(1, inputText)), Ol.d.q(1, inputText)) : new Pair(StringsKt.d2(2, inputText), Ol.d.q(2, inputText));
        String month = (String) pair.f50799a;
        String year = (String) pair.f50800b;
        Intrinsics.d(month, "month");
        Intrinsics.d(year, "year");
        D7.c cVar = aVar2.f3402a;
        D7.b bVar = new D7.b(month, year);
        cVar.getClass();
        Calendar calendar = cVar.f3410c;
        try {
            o12 = p.o1(bVar.f3405a);
        } catch (X9.a e10) {
            aVar = new N8.a(e10);
        }
        if (o12 == null || !D7.c.f3407d.f(o12.intValue())) {
            throw ((X9.a) cVar.f3409b.getValue());
        }
        int intValue = o12.intValue();
        int a2 = cVar.a(bVar.f3406b);
        int i10 = calendar.get(1);
        int i11 = calendar.get(2) + 1;
        if (a2 < i10 || (a2 == i10 && intValue < i11)) {
            throw new X9.a("ValidationError:1002", cVar.f3408a.a(R.string.cko_card_expiry_date_invalid));
        }
        aVar = new N8.b(Unit.INSTANCE);
        l0 l0Var = this.f9796I.f11199o;
        do {
            value = l0Var.getValue();
            ((Boolean) value).getClass();
            if (aVar instanceof N8.b) {
                int length = ((String) x().f18687a.f18689a.getValue()).length();
                Integer num = (Integer) x().f18687a.f18690b.getValue();
                z5 = num != null && length == num.intValue();
            }
        } while (!l0Var.h(value, Boolean.valueOf(z5)));
        return aVar;
    }

    @Override // G7.d
    public final boolean z(char c2) {
        return Character.isDigit(c2);
    }
}
