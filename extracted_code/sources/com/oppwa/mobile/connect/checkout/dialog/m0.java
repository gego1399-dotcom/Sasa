package com.oppwa.mobile.connect.checkout.dialog;

import android.graphics.Bitmap;
import android.view.View;
import com.oppwa.mobile.connect.checkout.dialog.C2705o;
import java.util.Map;

/* loaded from: classes4.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39204c;

    public /* synthetic */ m0(int i10, Object obj, Object obj2) {
        this.f39202a = i10;
        this.f39203b = obj;
        this.f39204c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39202a) {
            case 0:
                ((C2693c) this.f39203b).a((Bitmap) this.f39204c);
                break;
            case 1:
                ((C2705o) this.f39203b).b((C2705o.a) this.f39204c);
                break;
            case 2:
                ((CardPaymentInfoFragment) this.f39203b).f((View) this.f39204c);
                break;
            default:
                ((IdealPaymentInfoFragment) this.f39203b).a((Map) this.f39204c);
                break;
        }
    }
}
