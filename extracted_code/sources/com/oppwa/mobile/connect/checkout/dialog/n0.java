package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class n0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39205a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39206b;

    public /* synthetic */ n0(int i10, Object obj) {
        this.f39205a = i10;
        this.f39206b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39205a) {
            case 0:
                ((C2693c) this.f39206b).a(view);
                break;
            case 1:
                ((BaseFragment) this.f39206b).a(view);
                break;
            case 2:
                ((BillingAddressFragment) this.f39206b).a(view);
                break;
            case 3:
                ((GroupedCardsAdapter) this.f39206b).a(view);
                break;
            default:
                ((OrderSummaryFragment) this.f39206b).f(view);
                break;
        }
    }
}
