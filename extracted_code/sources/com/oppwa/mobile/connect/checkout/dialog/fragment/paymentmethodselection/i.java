package com.oppwa.mobile.connect.checkout.dialog.fragment.paymentmethodselection;

import android.graphics.Bitmap;
import com.oppwa.mobile.connect.checkout.dialog.BaseRecyclerViewAdapter;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39173a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseRecyclerViewAdapter.ViewHolder f39174b;

    public /* synthetic */ i(BaseRecyclerViewAdapter.ViewHolder viewHolder, int i10) {
        this.f39173a = i10;
        this.f39174b = viewHolder;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f39173a) {
            case 0:
                b.a(this.f39174b, (Bitmap) obj);
                break;
            case 1:
                c.a(this.f39174b, (Bitmap) obj);
                break;
            default:
                d.a(this.f39174b, (Bitmap) obj);
                break;
        }
    }
}
