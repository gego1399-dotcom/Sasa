package a9;

import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19853a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheckoutKMPRememberMe f19854b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f19855c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19857e;

    public /* synthetic */ a(CheckoutKMPRememberMe checkoutKMPRememberMe, InterfaceC4837r interfaceC4837r, int i10, int i11, int i12) {
        this.f19853a = i12;
        this.f19854b = checkoutKMPRememberMe;
        this.f19855c = interfaceC4837r;
        this.f19856d = i10;
        this.f19857e = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit SecuredTextView$lambda$5;
        Unit InfoTextView$lambda$8;
        switch (this.f19853a) {
            case 0:
                int intValue = ((Integer) obj2).intValue();
                SecuredTextView$lambda$5 = CheckoutKMPRememberMe.SecuredTextView$lambda$5(this.f19854b, this.f19855c, this.f19856d, this.f19857e, (InterfaceC3500o) obj, intValue);
                return SecuredTextView$lambda$5;
            default:
                int intValue2 = ((Integer) obj2).intValue();
                InfoTextView$lambda$8 = CheckoutKMPRememberMe.InfoTextView$lambda$8(this.f19854b, this.f19855c, this.f19856d, this.f19857e, (InterfaceC3500o) obj, intValue2);
                return InfoTextView$lambda$8;
        }
    }
}
