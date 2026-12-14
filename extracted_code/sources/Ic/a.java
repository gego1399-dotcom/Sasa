package Ic;

import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import com.oppwa.mobile.connect.checkout.dialog.fragment.card.CardPaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.sepa.DirectDebitSepaUiComponentInteraction;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7803a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7804b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f7803a = i10;
        this.f7804b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        switch (this.f7803a) {
            case 0:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) this.f7804b).f31244i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z5);
                    break;
                }
                break;
            case 1:
                ((CardPaymentDetailsFragment) this.f7804b).a(compoundButton, z5);
                break;
            default:
                ((DirectDebitSepaUiComponentInteraction) this.f7804b).setTokenizationEnabled(z5);
                break;
        }
    }
}
