package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.Transaction;

/* loaded from: classes4.dex */
public class BaseFragment extends androidx.fragment.app.I {
    public static final String PAYMENT_ERROR_RESULT_KEY = "PAYMENT_ERROR_RESULT_KEY";
    public static final String TRANSACTION_RESULT_KEY = "TRANSACTION_RESULT_KEY";

    /* renamed from: a, reason: collision with root package name */
    protected TextView f38813a;

    /* renamed from: b, reason: collision with root package name */
    protected ImageButton f38814b;

    /* renamed from: c, reason: collision with root package name */
    protected ImageButton f38815c;

    public BaseFragment() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a();
    }

    @Override // androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        TextView textView = this.f38813a;
        if (textView != null) {
            textView.announceForAccessibility(textView.getText());
        }
    }

    @Override // androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38813a = (TextView) view.findViewById(R.id.title);
        this.f38814b = (ImageButton) view.findViewById(R.id.back_button);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.close_button);
        this.f38815c = imageButton;
        imageButton.setOnClickListener(new n0(1, this));
    }

    public BaseFragment(int i10) {
        super(i10);
    }

    public void a(int i10) {
        this.f38813a.setText(i10);
    }

    public void a(Transaction transaction) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(TRANSACTION_RESULT_KEY, transaction);
        a(bundle);
    }

    public void a(Transaction transaction, PaymentError paymentError) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(TRANSACTION_RESULT_KEY, transaction);
        bundle.putParcelable(PAYMENT_ERROR_RESULT_KEY, paymentError);
        a(bundle);
    }

    public void a() {
        a(new Bundle());
    }

    private void a(Bundle bundle) {
        getParentFragmentManager().a0(bundle, BaseFragment.class.getName());
    }
}
