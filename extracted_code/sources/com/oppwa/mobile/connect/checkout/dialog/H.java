package com.oppwa.mobile.connect.checkout.dialog;

import com.google.android.gms.tasks.Task;
import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import com.oppwa.mobile.connect.checkout.dialog.C2695e;
import com.oppwa.mobile.connect.checkout.meta.OnBeforeSubmitCallback;
import com.oppwa.mobile.connect.checkout.meta.PaymentDetails;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.listener.BinInfoListener;
import com.oppwa.mobile.connect.provider.model.BinInfo;
import tc.InterfaceC4870f;

/* loaded from: classes4.dex */
public final /* synthetic */ class H implements BaseRecyclerViewAdapter.ViewHolder.a, C2695e.a, BinInfoListener, InterfaceC4870f, OnBeforeSubmitCallback.Listener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f38932a;

    public /* synthetic */ H(Object obj) {
        this.f38932a = obj;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter.ViewHolder.a
    public void a(int i10) {
        ((BaseRecyclerViewAdapter) this.f38932a).a(i10);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.C2695e.a
    public void onCardBrandSelected(String str) {
        ((CardBrandSelectionLayout) this.f38932a).a(str);
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        ((BaseServiceActivity) this.f38932a).a(task);
    }

    @Override // com.oppwa.mobile.connect.provider.listener.BinInfoListener
    public void onResult(BinInfo binInfo, PaymentError paymentError) {
        ((C2694d) this.f38932a).a(binInfo, paymentError);
    }

    @Override // com.oppwa.mobile.connect.checkout.meta.OnBeforeSubmitCallback.Listener
    public void onComplete(PaymentDetails paymentDetails) {
        ((CheckoutViewModel) this.f38932a).a(paymentDetails);
    }
}
