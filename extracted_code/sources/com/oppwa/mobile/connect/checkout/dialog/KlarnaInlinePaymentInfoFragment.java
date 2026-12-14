package com.oppwa.mobile.connect.checkout.dialog;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.klarna.mobile.sdk.api.payments.KlarnaPaymentView;
import com.klarna.mobile.sdk.api.payments.KlarnaPaymentViewCallback;
import com.klarna.mobile.sdk.api.payments.KlarnaPaymentsSDKError;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.klarna.KlarnaInlinePaymentParams;
import com.oppwa.mobile.connect.provider.HttpUtils;
import com.oppwa.mobile.connect.provider.Transaction;
import java.util.Map;

/* loaded from: classes4.dex */
public class KlarnaInlinePaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: A, reason: collision with root package name */
    private View f38974A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f38975B;

    /* renamed from: C, reason: collision with root package name */
    private final KlarnaPaymentViewCallback f38976C = new a();

    /* renamed from: o, reason: collision with root package name */
    private CheckoutSettings f38977o;

    /* renamed from: p, reason: collision with root package name */
    private Transaction f38978p;

    /* renamed from: q, reason: collision with root package name */
    private String f38979q;

    /* renamed from: r, reason: collision with root package name */
    private String f38980r;

    /* renamed from: s, reason: collision with root package name */
    private String f38981s;

    /* renamed from: t, reason: collision with root package name */
    private String f38982t;
    private Button u;

    /* renamed from: v, reason: collision with root package name */
    private ScrollView f38983v;

    /* renamed from: w, reason: collision with root package name */
    private RelativeLayout f38984w;

    /* renamed from: x, reason: collision with root package name */
    private KlarnaPaymentView f38985x;

    /* renamed from: y, reason: collision with root package name */
    private RelativeLayout f38986y;

    /* renamed from: z, reason: collision with root package name */
    private View f38987z;

    public class a implements KlarnaPaymentViewCallback {
        public a() {
        }

        public void onAuthorized(KlarnaPaymentView klarnaPaymentView, boolean z5, String str, Boolean bool) {
            if (!z5 || str == null) {
                KlarnaInlinePaymentInfoFragment klarnaInlinePaymentInfoFragment = KlarnaInlinePaymentInfoFragment.this;
                klarnaInlinePaymentInfoFragment.a(klarnaInlinePaymentInfoFragment.f38981s, "Authorization error.");
            } else {
                KlarnaInlinePaymentInfoFragment.this.a(KlarnaInlinePaymentInfoFragment.this.f38980r.replace("{{authorization_token}}", str), (String) null);
            }
        }

        public void onErrorOccurred(KlarnaPaymentView klarnaPaymentView, KlarnaPaymentsSDKError klarnaPaymentsSDKError) {
            KlarnaInlinePaymentInfoFragment klarnaInlinePaymentInfoFragment = KlarnaInlinePaymentInfoFragment.this;
            klarnaInlinePaymentInfoFragment.a(klarnaInlinePaymentInfoFragment.f38981s, klarnaPaymentsSDKError.getMessage());
        }

        public void onFinalized(KlarnaPaymentView klarnaPaymentView, boolean z5, String str) {
        }

        public void onInitialized(KlarnaPaymentView klarnaPaymentView) {
            if (KlarnaInlinePaymentInfoFragment.this.f38975B) {
                klarnaPaymentView.load((String) null);
            }
        }

        public void onLoadPaymentReview(KlarnaPaymentView klarnaPaymentView, boolean z5) {
        }

        public void onLoaded(KlarnaPaymentView klarnaPaymentView) {
            if (KlarnaInlinePaymentInfoFragment.this.f38975B) {
                KlarnaInlinePaymentInfoFragment.this.f();
                KlarnaInlinePaymentInfoFragment.this.u.setVisibility(0);
            }
        }

        public void onReauthorized(KlarnaPaymentView klarnaPaymentView, boolean z5, String str) {
        }
    }

    public class b implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f38989a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f38990b;

        public b(boolean z5, int i10) {
            this.f38989a = z5;
            this.f38990b = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f38989a) {
                return;
            }
            KlarnaInlinePaymentInfoFragment.this.f38983v.setBackgroundColor(this.f38990b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f38989a) {
                KlarnaInlinePaymentInfoFragment.this.f38983v.setBackgroundColor(this.f38990b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.f38985x.authorize(true, (String) null);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f38985x.initialize(this.f38979q, CheckoutHelper.getShopperResultUrl());
    }

    public void continueWithPayment(Transaction transaction, PaymentError paymentError) {
        if (this.f38975B) {
            if (paymentError != null) {
                a(this.f38981s, paymentError.getErrorMessage());
            } else if (transaction == null) {
                a(this.f38981s, "Unexpected PA transaction failure");
            } else {
                b(transaction);
                e();
            }
        }
    }

    @Override // androidx.fragment.app.I
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f38975B = true;
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f38977o = (CheckoutSettings) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_SETTINGS");
            Transaction transaction = (Transaction) arguments.getParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_TRANSACTION");
            this.f38978p = transaction;
            if (transaction != null) {
                b(transaction);
            }
        }
        return layoutInflater.inflate(R.layout.opp_fragment_klarna_inline_info, viewGroup, false);
    }

    @Override // androidx.fragment.app.I
    public void onDetach() {
        super.onDetach();
        this.f38975B = false;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38983v = (ScrollView) view.findViewById(R.id.payment_info_scroll_view);
        this.f38986y = (RelativeLayout) view.findViewById(R.id.progress_view);
        this.f38984w = (RelativeLayout) view.findViewById(R.id.payment_info);
        this.u = (Button) view.findViewById(R.id.payment_button);
        this.f38987z = view.findViewById(R.id.overlap_view);
        this.f38974A = view.findViewById(R.id.progress_text);
        b(this.f39027g);
        this.u.setVisibility(8);
    }

    private void e() {
        getActivity().runOnUiThread(new f0(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f38986y.setVisibility(8);
        this.f38987z.setVisibility(8);
        KlarnaPaymentView klarnaPaymentView = this.f38985x;
        if (klarnaPaymentView == null || klarnaPaymentView.getAlpha() >= 1.0f) {
            return;
        }
        a(true);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        this.u.setVisibility(8);
        b(true);
        try {
            KlarnaInlinePaymentParams klarnaInlinePaymentParams = new KlarnaInlinePaymentParams(this.f38977o.getCheckoutId(), this.f39027g);
            klarnaInlinePaymentParams.setInitialTransactionId(this.f38982t);
            return klarnaInlinePaymentParams;
        } catch (PaymentException unused) {
            return null;
        }
    }

    public String a(String str) {
        str.getClass();
        switch (str) {
            case "KLARNA_PAYMENTS_PAYNOW":
                return "pay_now";
            case "KLARNA_PAYMENTS_PAYLATER":
                return "pay_later";
            case "KLARNA_PAYMENTS_ONE":
                return "klarna";
            case "KLARNA_PAYMENTS_SLICEIT":
                return "pay_over_time";
            default:
                return null;
        }
    }

    private void b(String str) {
        String a2 = a(str);
        if (a2 != null) {
            KlarnaPaymentView klarnaPaymentView = new KlarnaPaymentView(getContext(), a2, this.f38976C);
            this.f38985x = klarnaPaymentView;
            klarnaPaymentView.setAlpha(BitmapDescriptorFactory.HUE_RED);
            this.f38984w.addView(this.f38985x);
            requireActivity().runOnUiThread(new f0(this, 1));
        }
    }

    private void a(boolean z5) {
        float f6 = z5 ? 1.0f : BitmapDescriptorFactory.HUE_RED;
        KlarnaPaymentView klarnaPaymentView = this.f38985x;
        if (klarnaPaymentView == null || klarnaPaymentView.getAlpha() == f6) {
            return;
        }
        this.f38985x.animate().alpha(f6).setDuration(500L).setListener(new b(z5, z5 ? getResources().getColor(R.color.checkout_background_color_light) : 0));
    }

    private void b(Transaction transaction) {
        Map<String, String> brandSpecificInfo = transaction.getBrandSpecificInfo();
        this.f38979q = brandSpecificInfo.get("clientToken");
        this.f38980r = brandSpecificInfo.get("callbackUrl");
        this.f38982t = brandSpecificInfo.get(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID);
        String str = brandSpecificInfo.get("failureCallbackUrl");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f38981s = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        b(false);
        if (!this.f38975B || getContext() == null) {
            return;
        }
        new Thread(new j0(this, str, str2, 1)).start();
    }

    private void b(boolean z5) {
        this.f38986y.setVisibility(0);
        if (z5) {
            this.f38987z.setVisibility(0);
            this.f38974A.setVisibility(8);
        } else {
            this.f38974A.setVisibility(0);
            a(false);
        }
    }

    private void a(boolean z5, String str) {
        if (!z5) {
            a(this.f38978p, new PaymentError(ErrorCode.ERROR_CODE_KLARNA_INLINE, "Error sending request to callbackUrl/failureCallbackUrl."));
        } else if (str == null) {
            a(this.f38978p);
        } else {
            a(this.f38978p, new PaymentError(ErrorCode.ERROR_CODE_KLARNA_INLINE, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, String str2) {
        a(HttpUtils.sendCallbackRequestToPaypipe(str, CheckoutHelper.getShopperResultUrl()).booleanValue(), str2);
    }
}
