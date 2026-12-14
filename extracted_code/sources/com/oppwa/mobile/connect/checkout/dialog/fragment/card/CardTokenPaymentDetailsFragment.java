package com.oppwa.mobile.connect.checkout.dialog.fragment.card;

import Cg.j;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.SpinnerAdapter;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.dialog.fragment.PaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction;
import com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponent;
import com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentInteraction;
import com.oppwa.mobile.connect.databinding.OppwaCardTokenPaymentDetailsFragmentBinding;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.token.Card;
import j0.f;
import java.util.Optional;

/* loaded from: classes4.dex */
public class CardTokenPaymentDetailsFragment extends PaymentDetailsFragment<OppwaCardTokenPaymentDetailsFragmentBinding> implements CardTokenUiComponent {

    public class a implements AdapterView.OnItemSelectedListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CardTokenUiComponentInteraction f39134a;

        public a(CardTokenUiComponentInteraction cardTokenUiComponentInteraction) {
            this.f39134a = cardTokenUiComponentInteraction;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            this.f39134a.setNumberOfInstallments(((Integer) adapterView.getSelectedItem()).intValue());
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(CardTokenUiComponentInteraction cardTokenUiComponentInteraction) {
        Integer[] installmentOptions = cardTokenUiComponentInteraction.getInstallmentOptions();
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).numberOfInstallmentsLayout.getRoot().setVisibility(0);
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).numberOfInstallmentsLayout.numberOfInstallmentsSpinner.setAdapter((SpinnerAdapter) new ArrayAdapter(requireContext(), R.layout.opp_item_installments, installmentOptions));
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).numberOfInstallmentsLayout.numberOfInstallmentsSpinner.setSelection(0);
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).numberOfInstallmentsLayout.numberOfInstallmentsSpinner.setOnItemSelectedListener(new a(cardTokenUiComponentInteraction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void b(String str) {
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardHolderInputLayout.setVisibility(0);
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardHolderEditText.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(String str) {
        a(((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardSecurityCodeInputLayout, CheckoutConstants.PaymentBrands.AMEX.equals(str) ? getString(R.string.checkout_helper_security_code_amex) : getString(R.string.checkout_helper_security_code));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponent
    public EditText getCardSecurityCodeEditText() {
        return ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardSecurityCodeEditText;
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppwaCardTokenPaymentDetailsFragmentBinding inflate = OppwaCardTokenPaymentDetailsFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.f39126a = inflate;
        return inflate.getRoot();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupCardExpiryDateView(Card card, boolean z5) {
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardExpiryDateEditText.setText(f.i(card.getExpiryMonth(), " / ", card.getExpiryYear()));
        if (z5) {
            ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardExpiryDateInputLayout.setError(getString(R.string.checkout_error_expiration_date));
        }
    }

    public void setupCardHolderView(Card card) {
        Optional.ofNullable(card.getHolder()).ifPresent(new j(4, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupCardNumberView(Card card) {
        ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardNumberEditText.setText("•••• " + card.getLast4Digits());
    }

    public void setupCardTokenDetails(Card card, boolean z5) {
        setupCardNumberView(card);
        setupCardHolderView(card);
        setupCardExpiryDateView(card, z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponent
    public void onUiComponentCreated(CardTokenUiComponentInteraction cardTokenUiComponentInteraction) {
        a(cardTokenUiComponentInteraction, ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).header);
        a(((OppwaCardTokenPaymentDetailsFragmentBinding) b()).paymentInfoHeader, cardTokenUiComponentInteraction.getBrand());
        Card card = cardTokenUiComponentInteraction.getCard();
        boolean isCardExpired = CardPaymentParams.isCardExpired(card.getExpiryMonth(), card.getExpiryYear());
        setupCardTokenDetails(card, isCardExpired);
        c(cardTokenUiComponentInteraction.getBrand());
        if (cardTokenUiComponentInteraction.getCheckoutSettings().isInstallmentEnabled()) {
            a(cardTokenUiComponentInteraction);
        }
        if (!isCardExpired) {
            a((PaymentDetailsUiComponentInteraction) cardTokenUiComponentInteraction, ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).paymentButtonLayout.paymentButton);
        } else {
            ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).cardSecurityCodeInputLayout.setVisibility(8);
            ((OppwaCardTokenPaymentDetailsFragmentBinding) b()).paymentButtonLayout.getRoot().setVisibility(8);
        }
    }
}
