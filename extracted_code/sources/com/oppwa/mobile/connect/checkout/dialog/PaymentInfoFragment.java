package com.oppwa.mobile.connect.checkout.dialog;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.token.Token;
import java.util.Optional;

/* loaded from: classes4.dex */
public abstract class PaymentInfoFragment extends BaseFragment implements ImageLoader.Listener {

    /* renamed from: d, reason: collision with root package name */
    protected CheckoutSettings f39024d;

    /* renamed from: e, reason: collision with root package name */
    protected CheckoutInfo f39025e;

    /* renamed from: f, reason: collision with root package name */
    protected BrandsValidation f39026f;

    /* renamed from: g, reason: collision with root package name */
    protected String f39027g;

    /* renamed from: h, reason: collision with root package name */
    protected Token f39028h;

    /* renamed from: i, reason: collision with root package name */
    protected String f39029i;

    /* renamed from: j, reason: collision with root package name */
    protected TextView f39030j;

    /* renamed from: k, reason: collision with root package name */
    protected ImageView f39031k;

    /* renamed from: l, reason: collision with root package name */
    protected Button f39032l;
    protected ProgressBar m;
    protected boolean n;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        requireActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        PaymentParams b7 = b();
        if (b7 != null) {
            getParentFragmentManager().a0(a(b7, this.f39028h != null), PaymentInfoFragment.class.getName());
        }
    }

    private String d() {
        return (!this.f39024d.isTotalAmountRequired() || this.f39025e.getCurrencyCode() == null || this.f39025e == null) ? getString(R.string.checkout_layout_text_pay) : String.format(getString(R.string.checkout_layout_text_pay_amount), Utils.getFormattedAmount(this.f39025e.getAmount(), this.f39025e.getCurrencyCode()));
    }

    public abstract PaymentParams b();

    public void b(int i10) {
        TextView textView = this.f39030j;
        if (textView == null) {
            a(i10);
        } else {
            textView.setText(i10);
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f39024d = (CheckoutSettings) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_SETTINGS");
            this.f39025e = (CheckoutInfo) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_INFO");
            this.f39026f = (BrandsValidation) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_BRANDS_VALIDATION");
            this.f39027g = arguments.getString(CheckoutActivity.EXTRA_PAYMENT_BRAND);
            this.f39028h = (Token) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_TOKEN");
            this.f39029i = arguments.getString("com.oppwa.mobile.connect.checkout.dialog.EXTRA_PROVIDER_MODE");
            this.n = arguments.getBoolean("com.oppwa.mobile.connect.checkout.dialog.EXTRA_SKIP_PAYMENT_METHOD_SELECTION_SCREEN");
        }
    }

    public void onImageLoaded(String str) {
        if (this.f39027g.equals(str)) {
            this.f39031k.setImageBitmap(ImageCache.getInstance().a(str));
            this.m.setVisibility(8);
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        ImageLoader.getInstance(requireActivity()).addListener(this);
    }

    @Override // androidx.fragment.app.I
    public void onStop() {
        super.onStop();
        ImageLoader.getInstance(requireActivity()).removeListener(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        Bitmap image;
        super.onViewCreated(view, bundle);
        a(R.string.checkout_payment_details);
        b(view);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.loading_panel);
        this.m = progressBar;
        progressBar.setVisibility(0);
        this.f39030j = (TextView) view.findViewById(R.id.payment_info_title);
        ImageView imageView = (ImageView) view.findViewById(R.id.logo);
        this.f39031k = imageView;
        if (imageView != null && (image = ImageLoader.getInstance(requireActivity()).getImage(this.f39027g)) != null) {
            this.f39031k.setImageBitmap(image);
            this.m.setVisibility(8);
        }
        if (this.n) {
            return;
        }
        this.f38814b.setVisibility(0);
        this.f38814b.setOnClickListener(new h0(this, 0));
    }

    private Bundle a(PaymentParams paymentParams, boolean z5) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("PAYMENT_PARAMS_RESULT_KEY", paymentParams);
        bundle.putBoolean("TOKENIZED_RESULT_KEY", z5);
        return bundle;
    }

    private void b(View view) {
        this.f39032l = (Button) view.findViewById(R.id.payment_button);
        String d7 = d();
        this.f39032l.setText(d7);
        this.f39032l.setContentDescription(d7);
        this.f39032l.setOnClickListener(new h0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(androidx.fragment.app.N n, View view) {
        ((InputMethodManager) n.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        view.clearFocus();
    }

    public void c() {
        androidx.fragment.app.N activity = getActivity();
        Optional.ofNullable(activity).map(new A(23)).ifPresent(new D(2, activity));
    }
}
