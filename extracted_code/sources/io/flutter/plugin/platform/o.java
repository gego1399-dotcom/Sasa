package io.flutter.plugin.platform;

import android.view.View;
import com.google.android.material.textfield.TextInputLayout;
import com.oppwa.mobile.connect.checkout.dialog.fragment.PaymentDetailsFragment;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes4.dex */
public final /* synthetic */ class o implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47440b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47441c;

    public /* synthetic */ o(int i10, Object obj, Object obj2) {
        this.f47439a = i10;
        this.f47440b = obj;
        this.f47441c = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        switch (this.f47439a) {
            case 0:
                r rVar = (r) this.f47440b;
                int i10 = ((Rh.n) this.f47441c).f14511a;
                if (!z5) {
                    io.flutter.plugin.editing.k kVar = rVar.f47467g;
                    if (kVar != null) {
                        kVar.b(i10);
                        break;
                    }
                } else {
                    MethodChannel methodChannel = (MethodChannel) rVar.f47468h.f803a;
                    if (methodChannel != null) {
                        methodChannel.a("viewFocused", Integer.valueOf(i10), null);
                        break;
                    }
                }
                break;
            case 1:
                r rVar2 = (r) this.f47440b;
                Rh.n nVar = (Rh.n) this.f47441c;
                if (z5) {
                    Ae.d dVar = rVar2.f47468h;
                    int i11 = nVar.f14511a;
                    MethodChannel methodChannel2 = (MethodChannel) dVar.f803a;
                    if (methodChannel2 != null) {
                        methodChannel2.a("viewFocused", Integer.valueOf(i11), null);
                        break;
                    }
                }
                break;
            default:
                PaymentDetailsFragment.a((TextInputLayout) this.f47440b, (String) this.f47441c, view, z5);
                break;
        }
    }
}
