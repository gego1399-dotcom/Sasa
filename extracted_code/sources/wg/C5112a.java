package wg;

import android.widget.EditText;
import com.oppwa.mobile.connect.checkout.uicomponent.aciinstantpay.AciInstantPayUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;

/* renamed from: wg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5112a implements InputValidator.Watcher {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57048a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AciInstantPayUiComponentContainer f57049b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditText f57050c;

    public /* synthetic */ C5112a(AciInstantPayUiComponentContainer aciInstantPayUiComponentContainer, EditText editText, int i10) {
        this.f57048a = i10;
        this.f57049b = aciInstantPayUiComponentContainer;
        this.f57050c = editText;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator.Watcher
    public final void onValidationResult(String str) {
        switch (this.f57048a) {
            case 0:
                this.f57049b.c(this.f57050c, str);
                break;
            case 1:
                this.f57049b.a(this.f57050c, str);
                break;
            default:
                this.f57049b.b(this.f57050c, str);
                break;
        }
    }
}
