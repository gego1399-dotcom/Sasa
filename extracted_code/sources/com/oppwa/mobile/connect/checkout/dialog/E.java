package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import com.oppwa.mobile.connect.checkout.dialog.b0;
import com.oppwa.mobile.connect.payment.processor.ProcessorActivityResult;
import i.InterfaceC3614a;

/* loaded from: classes4.dex */
public final /* synthetic */ class E implements b0.a, InterfaceC3614a, androidx.fragment.app.p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38899a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f38900b;

    public /* synthetic */ E(BaseActivity baseActivity, int i10) {
        this.f38899a = i10;
        this.f38900b = baseActivity;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.b0.a
    public void a(boolean z5) {
        this.f38900b.a(z5);
    }

    @Override // androidx.fragment.app.p0
    public void g(Bundle bundle, String str) {
        switch (this.f38899a) {
            case 4:
                this.f38900b.h(str, bundle);
                break;
            case 5:
                this.f38900b.g(str, bundle);
                break;
            case 6:
                this.f38900b.d(str, bundle);
                break;
            case 7:
                this.f38900b.b(str, bundle);
                break;
            case 8:
                this.f38900b.f(str, bundle);
                break;
            case 9:
                this.f38900b.c(str, bundle);
                break;
            default:
                this.f38900b.e(str, bundle);
                break;
        }
    }

    @Override // i.InterfaceC3614a
    public void a(Object obj) {
        switch (this.f38899a) {
            case 1:
                this.f38900b.a(((Integer) obj).intValue());
                break;
            case 2:
                this.f38900b.b((ProcessorActivityResult) obj);
                break;
            default:
                this.f38900b.a((ProcessorActivityResult) obj);
                break;
        }
    }
}
