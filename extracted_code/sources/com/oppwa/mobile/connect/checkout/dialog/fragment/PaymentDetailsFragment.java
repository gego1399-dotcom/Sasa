package com.oppwa.mobile.connect.checkout.dialog.fragment;

import B4.a;
import Cg.j;
import Na.Q;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.N;
import com.google.android.material.textfield.TextInputLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.dialog.view.CheckoutButton;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction;
import com.oppwa.mobile.connect.databinding.OppLayoutActionbarBinding;
import com.oppwa.mobile.connect.databinding.OppLayoutPaymentInfoHeaderBinding;
import io.flutter.plugin.platform.o;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/* loaded from: classes4.dex */
public abstract class PaymentDetailsFragment<T extends B4.a> extends CheckoutFragment<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        requireActivity().onBackPressed();
    }

    private void c() {
        N requireActivity = requireActivity();
        View currentFocus = requireActivity.getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) requireActivity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            currentFocus.clearFocus();
        }
    }

    public void a(PaymentDetailsUiComponentInteraction paymentDetailsUiComponentInteraction, OppLayoutActionbarBinding oppLayoutActionbarBinding) {
        if (paymentDetailsUiComponentInteraction.shouldSkipPaymentMethodSelection()) {
            oppLayoutActionbarBinding.backButton.setVisibility(8);
        } else {
            oppLayoutActionbarBinding.backButton.setVisibility(0);
            oppLayoutActionbarBinding.backButton.setOnClickListener(new Q(7, this));
        }
        oppLayoutActionbarBinding.title.setText(R.string.checkout_payment_details);
        oppLayoutActionbarBinding.closeButton.setOnClickListener(new Q(8, paymentDetailsUiComponentInteraction));
    }

    public void onInputValidation(EditText editText, String str) {
        TextInputLayout a2 = a(editText);
        if (a2 != null) {
            a2.setError(str);
        } else {
            editText.setError(str);
        }
    }

    public void onViewVisibilityChange(View view, int i10) {
        TextInputLayout a2 = a(view);
        if (a2 != null) {
            a2.setVisibility(i10);
        } else {
            view.setVisibility(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(PaymentDetailsUiComponentInteraction paymentDetailsUiComponentInteraction, View view) {
        c();
        paymentDetailsUiComponentInteraction.submitPaymentDetails();
    }

    public void a(OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, String str) {
        Optional.ofNullable(a(str)).ifPresent(new j(2, oppLayoutPaymentInfoHeaderBinding));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(OppLayoutPaymentInfoHeaderBinding oppLayoutPaymentInfoHeaderBinding, Bitmap bitmap) {
        oppLayoutPaymentInfoHeaderBinding.getRoot().setVisibility(0);
        oppLayoutPaymentInfoHeaderBinding.loadingPanel.setVisibility(8);
        oppLayoutPaymentInfoHeaderBinding.logo.setImageBitmap(bitmap);
    }

    public void a(final PaymentDetailsUiComponentInteraction paymentDetailsUiComponentInteraction, CheckoutButton checkoutButton) {
        String string;
        if (paymentDetailsUiComponentInteraction.isRegistrationOnly()) {
            string = getString(R.string.checkout_layout_text_register);
        } else if (paymentDetailsUiComponentInteraction.getCheckoutSettings().isTotalAmountRequired()) {
            string = (String) Optional.ofNullable(paymentDetailsUiComponentInteraction.getCheckoutInfo().getCurrencyCode()).map(new Function() { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.a
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String a2;
                    a2 = PaymentDetailsFragment.this.a(paymentDetailsUiComponentInteraction, (String) obj);
                    return a2;
                }
            }).orElse(getString(R.string.checkout_layout_text_pay));
        } else {
            string = getString(R.string.checkout_layout_text_pay);
        }
        checkoutButton.setText(string);
        checkoutButton.setOnClickListener(new b(0, this, paymentDetailsUiComponentInteraction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String a(PaymentDetailsUiComponentInteraction paymentDetailsUiComponentInteraction, String str) {
        return a(paymentDetailsUiComponentInteraction.getCheckoutInfo().getAmount(), str);
    }

    private String a(double d7, String str) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
        currencyInstance.setCurrency(Currency.getInstance(str));
        currencyInstance.setMaximumFractionDigits(2);
        currencyInstance.format(d7);
        return String.format(getString(R.string.checkout_layout_text_pay_amount), currencyInstance.format(d7));
    }

    public void a(TextInputLayout textInputLayout, String str) {
        EditText editText = textInputLayout.getEditText();
        if (editText == null) {
            return;
        }
        editText.setOnFocusChangeListener(new o(2, textInputLayout, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(TextInputLayout textInputLayout, String str, View view, boolean z5) {
        if (textInputLayout.getError() == null) {
            if (z5) {
                textInputLayout.setHelperText(str);
            } else {
                textInputLayout.setHelperText(null);
            }
        }
    }

    private TextInputLayout a(View view) {
        ViewParent viewParent = (ViewParent) Optional.ofNullable(view.getParent()).map(new Ag.a(20)).orElse(null);
        if (viewParent instanceof TextInputLayout) {
            return (TextInputLayout) viewParent;
        }
        return null;
    }

    private Bitmap a(String str) {
        return ImageLoader.getInstance(requireContext()).getImage(str);
    }
}
