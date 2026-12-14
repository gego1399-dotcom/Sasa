package com.oppwa.mobile.connect.checkout.dialog;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import com.google.android.gms.security.ProviderInstaller;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.dialog.ImageLoader;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSecurityPolicyMode;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.ImagesRequest;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.IPaymentProvider;
import com.oppwa.mobile.connect.provider.ITransactionListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import i.AbstractC3615b;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2693c implements ITransactionListener, ImageLoader.Listener {
    private static final String n = "com.oppwa.mobile.connect.checkout.dialog.c";

    /* renamed from: a, reason: collision with root package name */
    private final androidx.fragment.app.I f39090a;

    /* renamed from: b, reason: collision with root package name */
    protected Activity f39091b;

    /* renamed from: c, reason: collision with root package name */
    protected b0 f39092c;

    /* renamed from: d, reason: collision with root package name */
    protected IPaymentProvider f39093d;

    /* renamed from: e, reason: collision with root package name */
    private AbstractC3615b f39094e;

    /* renamed from: f, reason: collision with root package name */
    private String f39095f;

    /* renamed from: g, reason: collision with root package name */
    private ImageButton f39096g;

    /* renamed from: h, reason: collision with root package name */
    private ProgressBar f39097h;

    /* renamed from: i, reason: collision with root package name */
    private View f39098i;

    /* renamed from: j, reason: collision with root package name */
    private String f39099j;

    /* renamed from: k, reason: collision with root package name */
    private PaymentButtonIntegrationMode f39100k = PaymentButtonIntegrationMode.STANDALONE;

    /* renamed from: l, reason: collision with root package name */
    private CheckoutSettings f39101l;
    private ImageLoader m;

    public C2693c(androidx.fragment.app.I i10) {
        this.f39090a = i10;
    }

    private void c() {
        this.f39098i.setVisibility(0);
        this.f39096g.setVisibility(8);
        this.f39096g.setBackground(null);
        this.f39098i.setOnClickListener(new n0(0, this));
    }

    private Activity d() {
        return this.f39090a.getActivity();
    }

    private void l() {
        IPaymentProvider iPaymentProvider = this.f39093d;
        if (iPaymentProvider == null) {
            return;
        }
        try {
            iPaymentProvider.requestImages(new String[]{this.f39095f}, this);
        } catch (PaymentException e10) {
            Log.e(n, e10.getMessage());
        }
    }

    private void m() {
        Bitmap image = this.m.getImage(this.f39095f);
        if (image != null) {
            b(image);
            return;
        }
        this.f39096g.setClickable(false);
        if (this.m.d(this.f39095f)) {
            return;
        }
        l();
    }

    private void n() {
        this.f39090a.setRetainInstance(true);
    }

    private void o() throws PaymentException {
        Logger.info(this.f39095f + " Drop-in Button");
        String str = this.f39099j;
        if (str != null) {
            Logger.error(str);
        }
        if (this.f39094e == null) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_UNEXPECTED_EXCEPTION, "ActivityResultLauncher is null."));
        }
        String str2 = this.f39095f;
        if (str2 == null) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_PAYMENT_BRAND_INVALID, "The payment brand is null."));
        }
        if (CheckoutConstants.PaymentBrands.GOOGLEPAY.equals(str2)) {
            p();
        } else if (CheckoutConstants.PaymentBrands.SAMSUNGPAY.equals(this.f39095f)) {
            r();
        } else {
            s();
            if (CheckoutConstants.PaymentBrands.KLARNA_INSTALLMENTS.equals(this.f39095f) || CheckoutConstants.PaymentBrands.KLARNA_INVOICE.equals(this.f39095f)) {
                q();
            }
        }
        a(this.f39101l);
        this.f39101l.setPaymentButtonBrand(this.f39095f);
        this.f39094e.a(this.f39101l);
    }

    private void p() throws PaymentException {
        if (!LibraryHelper.isPlayServicesWalletAvailable) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, "The play-services-wallet library is not available."));
        }
    }

    private void q() throws PaymentException {
        String klarnaCountry = this.f39101l.getKlarnaCountry();
        if (klarnaCountry != null && !C2708s.a(klarnaCountry)) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, "Klarna country is not supported."));
        }
    }

    private void r() throws PaymentException {
        if (!LibraryHelper.isSamsungPayAvailable) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, "Samsung Pay SDK is not available."));
        }
    }

    private void s() throws PaymentException {
        CheckoutSecurityPolicyMode securityPolicyModeForBrand = this.f39101l.getSecurityPolicyModeForBrand(this.f39095f);
        if (this.f39092c == null) {
            this.f39092c = new b0(this.f39091b, this.f39101l);
        }
        if (securityPolicyModeForBrand == CheckoutSecurityPolicyMode.DEVICE_AUTH_REQUIRED && !this.f39092c.d()) {
            throw new PaymentException(PaymentError.getPaymentMethodNotAvailableError());
        }
    }

    public String e() {
        return this.f39095f;
    }

    public ImageButton f() {
        return this.f39096g;
    }

    public void g() {
        this.f39091b = d();
    }

    public void h() {
        n();
        a(d());
        this.m = ImageLoader.getInstance(this.f39091b);
    }

    public void i() {
        this.f39091b = null;
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void imagesRequestFailed() {
        a((ImagesRequest) null);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void imagesRequestSucceeded(ImagesRequest imagesRequest) {
        if (imagesRequest.containsPaymentBrand(this.f39095f)) {
            a(imagesRequest);
        }
    }

    public void j() {
        Activity activity = this.f39091b;
        if (activity != null) {
            ImageLoader.getInstance(activity).addListener(this);
            if (this.f39093d == null) {
                Connect.ProviderMode providerMode = Connect.ProviderMode.LIVE;
                CheckoutSettings checkoutSettings = this.f39101l;
                if (checkoutSettings != null) {
                    providerMode = checkoutSettings.getProviderMode();
                }
                this.f39093d = new OppPaymentProvider(this.f39091b, providerMode);
            }
            if (this.f39095f == null || a(this.f39096g)) {
                return;
            }
            m();
        }
    }

    public void k() {
        Activity activity = this.f39091b;
        if (activity != null) {
            ImageLoader.getInstance(activity).removeListener(this);
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.ImageLoader.Listener
    public void onImageLoaded(String str) {
        if (TextUtils.equals(this.f39095f, str)) {
            b(ImageCache.getInstance().a(str));
        }
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void transactionCompleted(Transaction transaction) {
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void transactionFailed(Transaction transaction, PaymentError paymentError) {
    }

    public void a(AbstractC3615b abstractC3615b) {
        this.f39094e = abstractC3615b;
    }

    public void b(View view) {
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.loading_panel);
        this.f39097h = progressBar;
        progressBar.setVisibility(8);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.payment_button);
        this.f39096g = imageButton;
        imageButton.setBackground(null);
        this.f39098i = view.findViewById(R.id.googlepay_layout);
    }

    private void a(Activity activity) {
        if (LibraryHelper.isPlayServicesBaseAvailable) {
            try {
                ProviderInstaller.a(activity);
            } catch (com.google.android.gms.common.b | com.google.android.gms.common.c e10) {
                this.f39099j = e10.getMessage();
            }
        }
    }

    public void c(CheckoutSettings checkoutSettings) throws PaymentException {
        b(checkoutSettings);
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.opp_fragment_payment_button, viewGroup, false);
    }

    private void a() {
        this.f39096g.setVisibility(0);
        this.f39098i.setVisibility(8);
        this.f39098i.setOnClickListener(null);
        this.f39096g.setBackgroundResource(R.drawable.opp_btn_background_payment);
    }

    public void b(String str) {
        this.f39095f = str;
        if (CheckoutConstants.PaymentBrands.GOOGLEPAY.equals(str)) {
            b();
            return;
        }
        m();
        a(str);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f39096g.callOnClick();
    }

    public void a(PaymentButtonIntegrationMode paymentButtonIntegrationMode) {
        this.f39100k = paymentButtonIntegrationMode;
    }

    private void a(CheckoutSettings checkoutSettings) {
        Set<String> paymentBrands = checkoutSettings.getPaymentBrands();
        if (paymentBrands == null || paymentBrands.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (!this.f39095f.equals("CARD")) {
                linkedHashSet.add(this.f39095f);
            }
            checkoutSettings.setPaymentBrands(linkedHashSet);
        }
    }

    private void b() {
        if (this.f39100k.equals(PaymentButtonIntegrationMode.STANDALONE)) {
            c();
        } else {
            a();
            this.f39096g.setBackground(null);
        }
    }

    private void b(CheckoutSettings checkoutSettings) throws PaymentException {
        this.f39101l = checkoutSettings;
        o();
    }

    private void a(ImagesRequest imagesRequest) {
        ImageLoader.getInstance(this.f39091b).a(imagesRequest);
        b(ImageLoader.getInstance(this.f39091b).getImage(this.f39095f));
    }

    private void b(Bitmap bitmap) {
        try {
            this.f39091b.runOnUiThread(new m0(0, this, bitmap));
        } catch (Exception e10) {
            Log.e(n, e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bitmap bitmap) {
        this.f39096g.setClickable(true);
        if (bitmap != null) {
            this.f39096g.setImageBitmap(bitmap);
            this.f39097h.setVisibility(8);
        }
    }

    private boolean a(ImageButton imageButton) {
        if (CheckoutConstants.PaymentBrands.GOOGLEPAY.equals(this.f39095f) && this.f39100k.equals(PaymentButtonIntegrationMode.STANDALONE)) {
            return true;
        }
        Drawable drawable = imageButton.getDrawable();
        boolean z5 = drawable != null;
        return (z5 && (drawable instanceof BitmapDrawable)) ? ((BitmapDrawable) drawable).getBitmap() != null : z5;
    }

    private void a(String str) {
        Activity d7 = d();
        if (d7 == null) {
            return;
        }
        String b7 = C2697g.b(d7, str);
        this.f39096g.setContentDescription(d().getString(R.string.checkout_layout_text_pay_with) + " " + b7);
    }
}
