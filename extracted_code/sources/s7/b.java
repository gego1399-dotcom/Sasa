package S7;

import B.F;
import D9.g;
import G8.l;
import T0.C0929t0;
import android.content.Context;
import android.view.View;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.CardCvvComponentConfig;
import com.checkout.components.interfaces.model.ComponentName;
import com.talabat.R;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p0.C4557b;
import za.i;

/* loaded from: classes3.dex */
public final class b implements TokenizableComponent {

    /* renamed from: a, reason: collision with root package name */
    public final CardCvvComponentConfig f15032a;

    /* renamed from: b, reason: collision with root package name */
    public final U7.a f15033b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName.CardCvv f15034c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f15035d = LazyKt.lazy(new a(this, 0));

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f15036e = LazyKt.lazy(new a(this, 1));

    /* renamed from: f, reason: collision with root package name */
    public final Lazy f15037f = LazyKt.lazy(new a(this, 2));

    public b(CardCvvComponentConfig cardCvvComponentConfig, U7.a aVar) {
        this.f15032a = cardCvvComponentConfig;
        this.f15033b = aVar;
        this.f15034c = cardCvvComponentConfig.getName();
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final void Render(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1710311552);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            ((d) this.f15037f.getValue()).a(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new g(i10, 2, this);
        }
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final ComponentName getName() {
        return this.f15034c;
    }

    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    public final Object isAvailable(Continuation continuation) {
        return Boolean.TRUE;
    }

    @Override // com.checkout.components.interfaces.api.Validatable
    public final Object isValid(Continuation continuation) {
        String cvv = ((e) this.f15036e.getValue()).b();
        Intrinsics.d(cvv, "cvv");
        return Boolean.valueOf(i.a0(cvv, this.f15033b.f16166a));
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, 1751993638, new F(13, this)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.Tokenizable
    public final Object tokenize(Continuation continuation) {
        Lazy lazy = this.f15036e;
        e eVar = (e) lazy.getValue();
        O8.a aVar = eVar.f15043a;
        U7.a aVar2 = eVar.f15044b;
        String cvv = eVar.b();
        Intrinsics.d(cvv, "cvv");
        boolean a02 = i.a0(cvv, aVar2.f16166a);
        if (!a02) {
            ((W9.e) eVar.f15047e.getState()).f17818a.f18688b.f18696a.setValue(StringsKt.G1(eVar.b()) ? aVar.a(R.string.cko_form_required) : aVar.a(R.string.cko_card_security_code_invalid));
            eVar.a(true);
        }
        return !a02 ? new l(new CheckoutError.Submit(((O8.a) this.f15035d.getValue()).a(R.string.cko_card_security_code_invalid), CheckoutErrorCode.COMPONENT_INVALID, new CheckoutErrorDetails.Submit("", "", this.f15034c))) : this.f15032a.getCardCvvTokenizeHandler().invoke(((e) lazy.getValue()).b(), continuation);
    }
}
