package xg;

import android.widget.EditText;
import com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.sepa.DirectDebitSepaUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;

/* renamed from: xg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5203a implements InputValidator.Watcher {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DirectDebitSepaUiComponentContainer f57537b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EditText f57538c;

    public /* synthetic */ C5203a(DirectDebitSepaUiComponentContainer directDebitSepaUiComponentContainer, EditText editText, int i10) {
        this.f57536a = i10;
        this.f57537b = directDebitSepaUiComponentContainer;
        this.f57538c = editText;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator.Watcher
    public final void onValidationResult(String str) {
        switch (this.f57536a) {
            case 0:
                this.f57537b.a(this.f57538c, str);
                break;
            default:
                this.f57537b.b(this.f57538c, str);
                break;
        }
    }
}
