package io.flutter.plugin.platform;

import android.view.View;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47436a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f47437b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f47438c;

    public /* synthetic */ n(m mVar, int i10, int i11) {
        this.f47436a = i11;
        this.f47438c = mVar;
        this.f47437b = i10;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        switch (this.f47436a) {
            case 0:
                r rVar = (r) this.f47438c;
                int i10 = this.f47437b;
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
            default:
                q qVar = (q) this.f47438c;
                int i11 = this.f47437b;
                if (!z5) {
                    io.flutter.plugin.editing.k kVar2 = qVar.f47451f;
                    if (kVar2 != null) {
                        kVar2.b(i11);
                        break;
                    }
                } else {
                    MethodChannel methodChannel2 = (MethodChannel) qVar.f47452g.f803a;
                    if (methodChannel2 != null) {
                        methodChannel2.a("viewFocused", Integer.valueOf(i11), null);
                        break;
                    }
                }
                break;
        }
    }
}
