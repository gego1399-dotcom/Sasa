package xg;

import com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.sepa.DirectDebitSepaUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.token.BankAccountTokenUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentContainer;
import com.oppwa.mobile.connect.exception.PaymentException;
import java.util.function.Supplier;

/* renamed from: xg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5204b implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57539a;

    public /* synthetic */ C5204b(int i10) {
        this.f57539a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        PaymentException v10;
        IllegalStateException u;
        PaymentException E10;
        switch (this.f57539a) {
            case 0:
                v10 = DirectDebitSepaUiComponentContainer.v();
                return v10;
            case 1:
                u = BankAccountTokenUiComponentContainer.u();
                return u;
            default:
                E10 = CardUiComponentContainer.E();
                return E10;
        }
    }
}
