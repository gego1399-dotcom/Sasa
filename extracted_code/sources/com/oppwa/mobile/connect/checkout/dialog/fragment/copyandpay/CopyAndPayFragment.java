package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import A2.k;
import Em.X;
import Rj.InterfaceC0848d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.lifecycle.K;
import androidx.lifecycle.m0;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.BaseFragment;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutHelper;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.databinding.OppFragmentCopyAndPayBinding;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class CopyAndPayFragment extends BaseFragment {
    public static final String BRANDS_VALIDATION_KEY = "brandsValidation";
    public static final String BRAND_KEY = "brand";
    public static final String CARD_BRANDS_KEY = "cardBrands";
    public static final String CHECKOUT_SETTINGS_KEY = "checkoutSettings";
    public static final String IS_PAYMENT_SELECTION_SKIPPED_KEY = "isPaymentSelectionSkipped";
    public static final String IS_TOKEN_KEY = "isToken";

    /* renamed from: d, reason: collision with root package name */
    protected OppFragmentCopyAndPayBinding f39145d;

    /* renamed from: e, reason: collision with root package name */
    private CheckoutSettings f39146e;

    public CopyAndPayFragment() {
        super(R.layout.opp_fragment_copy_and_pay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WebView webView) {
        if (webView.getParent() == null) {
            this.f39145d.webViewContainer.addView(webView);
        }
    }

    private void c() {
        if (requireArguments().getBoolean(IS_PAYMENT_SELECTION_SKIPPED_KEY)) {
            this.f39145d.header.backButton.setVisibility(8);
        } else {
            this.f39145d.header.backButton.setVisibility(0);
            this.f39145d.header.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CopyAndPayFragment.this.b(view);
                }
            });
        }
    }

    private void d() {
        b bVar = new b(requireActivity(), requireArguments());
        m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        X x10 = new X(store, bVar, defaultCreationExtras);
        InterfaceC0848d D10 = k.D(CopyAndPayViewModel.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        CopyAndPayViewModel copyAndPayViewModel = (CopyAndPayViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        final int i10 = 0;
        copyAndPayViewModel.getWebViewLiveData().observe(getViewLifecycleOwner(), new K(this) { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CopyAndPayFragment f39167b;

            {
                this.f39167b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i10) {
                    case 0:
                        this.f39167b.a((WebView) obj);
                        break;
                    default:
                        this.f39167b.b((Bundle) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        copyAndPayViewModel.getResultLiveData().observe(getViewLifecycleOwner(), new K(this) { // from class: com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CopyAndPayFragment f39167b;

            {
                this.f39167b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i11) {
                    case 0:
                        this.f39167b.a((WebView) obj);
                        break;
                    default:
                        this.f39167b.b((Bundle) obj);
                        break;
                }
            }
        });
    }

    public void b(Bundle bundle) {
        if (bundle != null) {
            getParentFragmentManager().a0(bundle, BaseFragment.class.getName());
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppFragmentCopyAndPayBinding inflate = OppFragmentCopyAndPayBinding.inflate(layoutInflater, viewGroup, false);
        this.f39145d = inflate;
        return inflate.getRoot();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39146e = (CheckoutSettings) requireArguments().getParcelable("checkoutSettings");
        d();
        b();
        a(R.string.checkout_payment_details);
        c();
    }

    private void b() {
        if (this.f39146e.getLocale() != null) {
            CheckoutHelper.setLocale(requireActivity(), this.f39146e.getLocale());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        requireActivity().onBackPressed();
    }
}
