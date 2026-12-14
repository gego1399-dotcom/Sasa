package io.flutter.plugin.editing;

import Rh.z;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final InputMethodManager f47375a;

    /* renamed from: b, reason: collision with root package name */
    public final View f47376b;

    public g(View view, InputMethodManager inputMethodManager, z zVar) {
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f47376b = view;
        this.f47375a = inputMethodManager;
        zVar.f14552a = this;
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 34 && this.f47375a.isStylusHandwritingAvailable();
    }

    public final boolean b() {
        return this.f47375a.isStylusHandwritingAvailable();
    }

    public final void c() {
        this.f47375a.startStylusHandwriting(this.f47376b);
    }
}
