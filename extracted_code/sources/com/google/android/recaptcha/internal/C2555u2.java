package com.google.android.recaptcha.internal;

import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.AbstractC1303f0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v;

/* renamed from: com.google.android.recaptcha.internal.u2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2555u2 extends AbstractC1303f0 {

    /* renamed from: b, reason: collision with root package name */
    public final C2446i0 f32675b;

    public C2555u2(C2446i0 c2446i0) {
        this.f32675b = c2446i0;
    }

    @Override // androidx.fragment.app.AbstractC1303f0
    public final void onFragmentResumed(androidx.fragment.app.k0 k0Var, androidx.fragment.app.I i10) {
        Dialog dialog;
        Window window;
        super.onFragmentResumed(k0Var, i10);
        DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v = i10 instanceof DialogInterfaceOnCancelListenerC1322v ? (DialogInterfaceOnCancelListenerC1322v) i10 : null;
        if (dialogInterfaceOnCancelListenerC1322v == null || (dialog = dialogInterfaceOnCancelListenerC1322v.getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setCallback(new WindowCallbackC2591y2(window.getCallback(), new V2.r(window, i10.getClass().getSimpleName(), this.f32675b, 22)));
    }
}
