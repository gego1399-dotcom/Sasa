package com.oppwa.mobile.connect.provider;

import A2.k;
import Em.X;
import Rj.InterfaceC0848d;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.I;
import androidx.lifecycle.K;
import androidx.lifecycle.m0;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.databinding.OppThreedsWebFragmentBinding;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.ThreeDSWebFragmentViewModel;
import e.y;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class ThreeDSWebFragment extends I {

    /* renamed from: a, reason: collision with root package name */
    protected OppThreedsWebFragmentBinding f39834a;

    /* renamed from: b, reason: collision with root package name */
    private y f39835b;

    public class a extends y {
        public a(boolean z5) {
            super(z5);
        }

        @Override // e.y
        public void handleOnBackPressed() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(AsyncPaymentActivity.EXTRA_PAYMENT_ERROR, PaymentError.getThreeDS2ChallengeCanceledError());
            ThreeDSWebFragment.this.a(bundle);
        }
    }

    public ThreeDSWebFragment() {
        super(R.layout.opp_threeds_web_fragment);
    }

    private void a(String str, String str2) {
        ThreeDSWebFragmentViewModel.Factory factory = new ThreeDSWebFragmentViewModel.Factory(requireActivity(), str, str2);
        m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        X x10 = new X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = k.D(ThreeDSWebFragmentViewModel.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ThreeDSWebFragmentViewModel threeDSWebFragmentViewModel = (ThreeDSWebFragmentViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        final int i10 = 0;
        threeDSWebFragmentViewModel.getResultLiveData().observe(getViewLifecycleOwner(), new K(this) { // from class: com.oppwa.mobile.connect.provider.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ThreeDSWebFragment f39859b;

            {
                this.f39859b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i10) {
                    case 0:
                        this.f39859b.a((Bundle) obj);
                        break;
                    default:
                        this.f39859b.a((WebView) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        threeDSWebFragmentViewModel.getMethodDataWebViewLiveData().observe(getViewLifecycleOwner(), new K(this) { // from class: com.oppwa.mobile.connect.provider.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ThreeDSWebFragment f39859b;

            {
                this.f39859b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i11) {
                    case 0:
                        this.f39859b.a((Bundle) obj);
                        break;
                    default:
                        this.f39859b.a((WebView) obj);
                        break;
                }
            }
        });
        final int i12 = 1;
        threeDSWebFragmentViewModel.getRedirectWebViewLiveData().observe(getViewLifecycleOwner(), new K(this) { // from class: com.oppwa.mobile.connect.provider.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ThreeDSWebFragment f39859b;

            {
                this.f39859b = this;
            }

            @Override // androidx.lifecycle.K
            public final void a(Object obj) {
                switch (i12) {
                    case 0:
                        this.f39859b.a((Bundle) obj);
                        break;
                    default:
                        this.f39859b.a((WebView) obj);
                        break;
                }
            }
        });
    }

    @Override // androidx.fragment.app.I
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f39835b = new a(true);
        requireActivity().getOnBackPressedDispatcher().a(this, this.f39835b);
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppThreedsWebFragmentBinding inflate = OppThreedsWebFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.f39834a = inflate;
        return inflate.getRoot();
    }

    @Override // androidx.fragment.app.I
    public void onDetach() {
        super.onDetach();
        this.f39835b.remove();
    }

    @Override // androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a(requireArguments().getString(AsyncPaymentActivity.EXTRA_THREEDS_METHOD_REDIRECT_URL), requireArguments().getString(AsyncPaymentActivity.EXTRA_REDIRECT_URL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WebView webView) {
        if (webView.getParent() == null) {
            this.f39834a.webViewContainer.addView(webView);
        }
    }

    public void a(Bundle bundle) {
        if (bundle != null) {
            getParentFragmentManager().a0(bundle, AsyncPaymentActivity.REQUEST_KEY_ASYNC_RESULT);
        }
    }
}
