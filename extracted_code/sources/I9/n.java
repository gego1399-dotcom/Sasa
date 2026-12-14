package I9;

import L.s;
import L.v;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.rememberme.model.CustomerInfo;
import d9.C2876h;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7695a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7696b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7697c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f7700f;

    public /* synthetic */ n(r rVar, CustomerInfo customerInfo, Function0 function0, int i10, int i11) {
        this.f7698d = rVar;
        this.f7699e = customerInfo;
        this.f7700f = function0;
        this.f7696b = i10;
        this.f7697c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit InfoDialogView$lambda$9;
        switch (this.f7695a) {
            case 0:
                ((Integer) obj2).intValue();
                ((r) this.f7698d).ImplicitConsentFieldsView((CustomerInfo) this.f7699e, (Function0) this.f7700f, (InterfaceC3500o) obj, C3474b.t(this.f7696b | 1), this.f7697c);
                return Unit.INSTANCE;
            case 1:
                ((Integer) obj2).getClass();
                s.b(this.f7698d, this.f7696b, (v) this.f7699e, (C4557b) this.f7700f, (InterfaceC3500o) obj, C3474b.t(this.f7697c | 1));
                return Unit.INSTANCE;
            case 2:
                int intValue = ((Integer) obj2).intValue();
                InfoDialogView$lambda$9 = CheckoutKMPRememberMe.InfoDialogView$lambda$9((CheckoutKMPRememberMe) this.f7698d, (Function0) this.f7700f, (InterfaceC4837r) this.f7699e, this.f7696b, this.f7697c, (InterfaceC3500o) obj, intValue);
                return InfoDialogView$lambda$9;
            default:
                ((Integer) obj2).getClass();
                io.sentry.config.a.h((C2876h) this.f7698d, (c9.c) this.f7699e, this.f7696b, (Function0) this.f7700f, (InterfaceC3500o) obj, C3474b.t(this.f7697c | 1));
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ n(CheckoutKMPRememberMe checkoutKMPRememberMe, Function0 function0, InterfaceC4837r interfaceC4837r, int i10, int i11) {
        this.f7698d = checkoutKMPRememberMe;
        this.f7700f = function0;
        this.f7699e = interfaceC4837r;
        this.f7696b = i10;
        this.f7697c = i11;
    }

    public /* synthetic */ n(C2876h c2876h, c9.c cVar, int i10, Function0 function0, int i11) {
        this.f7698d = c2876h;
        this.f7699e = cVar;
        this.f7696b = i10;
        this.f7700f = function0;
        this.f7697c = i11;
    }

    public /* synthetic */ n(Object obj, int i10, v vVar, C4557b c4557b, int i11) {
        this.f7698d = obj;
        this.f7696b = i10;
        this.f7699e = vVar;
        this.f7700f = c4557b;
        this.f7697c = i11;
    }
}
