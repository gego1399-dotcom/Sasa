package com.oppwa.mobile.connect.checkout.dialog;

import Rj.InterfaceC0848d;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.BlikPaymentInfoViewModel;
import com.oppwa.mobile.connect.databinding.OppFragmentBlikPaymentInfoBinding;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.blik.BlikPaymentParams;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import io.sentry.SentryEvent;
import java.util.Optional;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class BlikPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: t, reason: collision with root package name */
    private static Pattern f38840t;

    /* renamed from: o, reason: collision with root package name */
    private OppFragmentBlikPaymentInfoBinding f38841o;

    /* renamed from: p, reason: collision with root package name */
    private BlikPaymentInfoViewModel f38842p;

    /* renamed from: q, reason: collision with root package name */
    private Transaction f38843q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f38844r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f38845s;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bitmap bitmap) {
        m().blikLogo.setImageBitmap(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Transaction c(Bundle bundle) {
        this.f38843q = (Transaction) bundle.getParcelable(SentryEvent.JsonKeys.TRANSACTION);
        this.f38844r = bundle.getBoolean("isProcessing");
        this.f38845s = bundle.getBoolean("isBlikCodeValid");
        return this.f38843q;
    }

    private void e() {
        m().blikHelperTextView.setVisibility(4);
    }

    private String f() {
        return (String) Optional.ofNullable(m().blikCode.getText()).map(new A(10)).orElse(null);
    }

    private Pattern g() {
        if (f38840t == null) {
            f38840t = Pattern.compile("[0-9]{6}");
        }
        return f38840t;
    }

    private void h() {
        if (m().header.backButton.getVisibility() == 0) {
            m().header.backButton.setVisibility(8);
        }
    }

    private void i() {
        q();
        m().header.closeButton.setVisibility(0);
        m().overlapView.setVisibility(8);
        m().progressBar.setVisibility(8);
        m().progressText.setVisibility(8);
    }

    private void j() {
        Optional.ofNullable(this.f39024d.getLocale()).ifPresent(new M(this, 0));
        i();
        k();
        m().paymentInfoHeader.logo.setVisibility(8);
        m().blikHelperTextView.setVisibility(4);
        m().blikTermsAndConditionsTextView.setMovementMethod(LinkMovementMethod.getInstance());
        o();
        if (this.f38844r) {
            s();
        }
    }

    private void k() {
        Optional.ofNullable(ImageLoader.getInstance(requireActivity()).getImage(this.f39027g)).ifPresent(new M(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException l() {
        return new IllegalStateException("Binding is null");
    }

    private OppFragmentBlikPaymentInfoBinding m() {
        return (OppFragmentBlikPaymentInfoBinding) Optional.ofNullable(this.f38841o).orElseThrow(new G(9));
    }

    private void n() {
        m().progressText.setText(R.string.checkout_layout_text_blik_complete_payment);
        m().paymentInfoScrollView.setVisibility(8);
    }

    private void o() {
        int i10 = 0;
        m().blikCode.setOnFocusChangeListener(new O(i10, this));
        m().blikCode.setOnEditorActionListener(new P(this, i10));
    }

    private void p() {
        BlikPaymentInfoViewModel.Factory factory = new BlikPaymentInfoViewModel.Factory(requireContext());
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(BlikPaymentInfoViewModel.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        BlikPaymentInfoViewModel blikPaymentInfoViewModel = (BlikPaymentInfoViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.f38842p = blikPaymentInfoViewModel;
        blikPaymentInfoViewModel.a().observe(getViewLifecycleOwner(), new C(1, this));
    }

    private void q() {
        if (this.n) {
            return;
        }
        m().header.backButton.setVisibility(0);
    }

    private void r() {
        m().blikHelperTextView.setVisibility(0);
    }

    private void s() {
        this.f38844r = true;
        this.f39032l.setVisibility(8);
        h();
        m().header.closeButton.setVisibility(8);
        c();
        m().overlapView.setVisibility(0);
        m().progressBar.setVisibility(0);
        m().progressText.setVisibility(0);
        if (this.f38845s) {
            n();
        }
        m().progressText.setVisibility(0);
    }

    private boolean t() {
        return ((Boolean) Optional.ofNullable(f()).map(new L(this, 0)).map(new L(this, 1)).orElse(Boolean.FALSE)).booleanValue();
    }

    public void b(Bundle bundle) {
        if (bundle != null) {
            i();
            this.f38844r = false;
            Transaction transaction = this.f38843q;
            if (transaction == null) {
                a((Transaction) null, PaymentError.getPaymentProviderInternalError("Transaction is null."));
            } else {
                transaction.setTransactionType(TransactionType.SYNC);
                a(this.f38843q);
            }
        }
    }

    public void continueWithPayment(Transaction transaction) {
        this.f38843q = transaction;
        if (transaction.getTransactionType() == TransactionType.ASYNC && transaction.getRedirectUrl() != null) {
            c(transaction.getRedirectUrl());
            n();
            this.f38845s = true;
        } else {
            i();
            this.f39032l.setVisibility(0);
            this.f38844r = false;
            r();
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppFragmentBlikPaymentInfoBinding inflate = OppFragmentBlikPaymentInfoBinding.inflate(layoutInflater, viewGroup, false);
        this.f38841o = inflate;
        return inflate.getRoot();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.ImageLoader.Listener
    public void onImageLoaded(String str) {
        super.onImageLoaded(str);
        if (this.f39027g.equals(str)) {
            m().blikLogo.setImageBitmap(ImageCache.getInstance().a(str));
        }
    }

    @Override // androidx.fragment.app.I
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(SentryEvent.JsonKeys.TRANSACTION, this.f38843q);
        bundle.putBoolean("isProcessing", this.f38844r);
        bundle.putBoolean("isBlikCodeValid", this.f38845s);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        p();
        Optional.ofNullable(bundle).map(new L(this, 2)).map(new A(11)).ifPresent(new M(this, 1));
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        CheckoutHelper.setLocale(requireActivity(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        m().paymentButtonLayout.paymentButton.callOnClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, boolean z5) {
        if (!z5) {
            t();
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        Optional.ofNullable(this.f38842p).ifPresent(new N(str, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a(Boolean bool) {
        if (bool.booleanValue()) {
            e();
            return bool;
        }
        r();
        return bool;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        if (!t()) {
            return null;
        }
        s();
        try {
            return new BlikPaymentParams(this.f39024d.getCheckoutId(), f());
        } catch (PaymentException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean b(String str) {
        return Boolean.valueOf(g().matcher(str).matches());
    }
}
