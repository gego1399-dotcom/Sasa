package D9;

import Ol.l;
import W9.p;
import a.AbstractC1046a;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.google.android.gms.internal.auth.AbstractC2093y;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3453a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3454b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3455c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f3456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DesignTokens f3457e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3458f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3459g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3460h;

    public /* synthetic */ j(p pVar, boolean z5, Function0 function0, Function0 function02, DesignTokens designTokens, InterfaceC4837r interfaceC4837r, int i10) {
        this.f3454b = pVar;
        this.f3455c = z5;
        this.f3456d = function0;
        this.f3460h = function02;
        this.f3457e = designTokens;
        this.f3458f = interfaceC4837r;
        this.f3459g = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3453a) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC1046a.e(this.f3455c, (CheckoutKMPRememberMe) this.f3460h, this.f3457e, (p) this.f3454b, this.f3456d, (InterfaceC4837r) this.f3458f, (InterfaceC3500o) obj, C3474b.t(this.f3459g | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                l.b((p) this.f3454b, this.f3455c, this.f3456d, (Function0) this.f3460h, this.f3457e, (InterfaceC4837r) this.f3458f, (InterfaceC3500o) obj, C3474b.t(this.f3459g | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC2093y.a((String) this.f3460h, this.f3455c, this.f3456d, this.f3457e, (PaymentState) this.f3454b, (String) this.f3458f, (InterfaceC3500o) obj, C3474b.t(this.f3459g | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ j(String str, boolean z5, Function0 function0, DesignTokens designTokens, PaymentState paymentState, String str2, int i10) {
        this.f3460h = str;
        this.f3455c = z5;
        this.f3456d = function0;
        this.f3457e = designTokens;
        this.f3454b = paymentState;
        this.f3458f = str2;
        this.f3459g = i10;
    }

    public /* synthetic */ j(boolean z5, CheckoutKMPRememberMe checkoutKMPRememberMe, DesignTokens designTokens, p pVar, Function0 function0, InterfaceC4837r interfaceC4837r, int i10) {
        this.f3455c = z5;
        this.f3460h = checkoutKMPRememberMe;
        this.f3457e = designTokens;
        this.f3454b = pVar;
        this.f3456d = function0;
        this.f3458f = interfaceC4837r;
        this.f3459g = i10;
    }
}
