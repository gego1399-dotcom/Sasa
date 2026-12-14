package J9;

import V3.AbstractC0990u;
import V3.L;
import com.checkout.address.ui.navigation.Screen;
import com.checkout.components.rememberme.model.SaveCardScreen$WebViewDialog;
import com.checkout.components.ui.model.CountryPickerType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8349a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f8350b;

    public /* synthetic */ n(L l10, int i10) {
        this.f8349a = i10;
        this.f8350b = l10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f8349a) {
            case 0:
                String url = (String) obj;
                Intrinsics.d(url, "url");
                AbstractC0990u.k(this.f8350b, new SaveCardScreen$WebViewDialog(url), null, 6);
                break;
            default:
                CountryPickerType type = (CountryPickerType) obj;
                Intrinsics.d(type, "type");
                AbstractC0990u.k(this.f8350b, new Screen.CountryPicker(type), null, 6);
                break;
        }
        return Unit.INSTANCE;
    }
}
