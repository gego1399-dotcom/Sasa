package I9;

import V3.AbstractC0990u;
import V3.L;
import com.checkout.address.ui.navigation.Screen;
import com.checkout.components.rememberme.model.SaveCardScreen$WebViewDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f7612b;

    public /* synthetic */ a(L l10, int i10) {
        this.f7611a = i10;
        this.f7612b = l10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f7611a) {
            case 0:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.c.INSTANCE, null, 6);
                break;
            case 1:
                this.f7612b.l();
                break;
            case 2:
                AbstractC0990u.k(this.f7612b, new SaveCardScreen$WebViewDialog("https://www.checkout.com/for-consumers/legal?tab=terms-of-service"), null, 6);
                break;
            case 3:
                AbstractC0990u.k(this.f7612b, new SaveCardScreen$WebViewDialog("https://www.checkout.com/for-consumers/legal?tab=privacy-policy"), null, 6);
                break;
            case 4:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.h.INSTANCE, null, 6);
                break;
            case 5:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.h.INSTANCE, null, 6);
                break;
            case 6:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.h.INSTANCE, null, 6);
                break;
            case 7:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.g.INSTANCE, null, 6);
                break;
            case 8:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.h.INSTANCE, null, 6);
                break;
            case 9:
                AbstractC0990u.k(this.f7612b, Screen.StatePicker.INSTANCE, null, 6);
                break;
            default:
                AbstractC0990u.k(this.f7612b, com.checkout.components.rememberme.model.h.INSTANCE, null, 6);
                break;
        }
        return Unit.INSTANCE;
    }
}
