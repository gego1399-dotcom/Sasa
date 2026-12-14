package zg;

import android.widget.EditText;
import com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;

/* renamed from: zg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5422a implements InputValidator.Watcher {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59185a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardUiComponentContainer f59186b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditText f59187c;

    public /* synthetic */ C5422a(CardUiComponentContainer cardUiComponentContainer, EditText editText, int i10) {
        this.f59185a = i10;
        this.f59186b = cardUiComponentContainer;
        this.f59187c = editText;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator.Watcher
    public final void onValidationResult(String str) {
        switch (this.f59185a) {
            case 0:
                this.f59186b.e(this.f59187c, str);
                break;
            case 1:
                this.f59186b.b(this.f59187c, str);
                break;
            case 2:
                this.f59186b.d(this.f59187c, str);
                break;
            case 3:
                this.f59186b.a(this.f59187c, str);
                break;
            case 4:
                this.f59186b.c(this.f59187c, str);
                break;
            default:
                this.f59186b.f(this.f59187c, str);
                break;
        }
    }
}
