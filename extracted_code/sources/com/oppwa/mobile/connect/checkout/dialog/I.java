package com.oppwa.mobile.connect.checkout.dialog;

import android.view.View;
import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import com.oppwa.mobile.connect.checkout.dialog.C2695e;
import com.oppwa.mobile.connect.payment.token.Token;

/* loaded from: classes4.dex */
public final /* synthetic */ class I implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38934b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38935c;

    public /* synthetic */ I(int i10, Object obj, Object obj2) {
        this.f38933a = i10;
        this.f38934b = obj;
        this.f38935c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f38933a) {
            case 0:
                ((BaseRecyclerViewAdapter.ViewHolder) this.f38934b).a((BaseRecyclerViewAdapter.ViewHolder.a) this.f38935c, view);
                break;
            case 1:
                ((a0) this.f38934b).a((Token) this.f38935c, view);
                break;
            case 2:
                ((C2695e) this.f38934b).a((C2695e.b) this.f38935c, view);
                break;
            default:
                ((C2712w) this.f38934b).a((String) this.f38935c, view);
                break;
        }
    }
}
