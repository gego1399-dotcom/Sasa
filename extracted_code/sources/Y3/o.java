package Y3;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* loaded from: classes.dex */
public abstract class o extends h {

    /* renamed from: c, reason: collision with root package name */
    public final OnBackInvokedDispatcher f18628c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18629d;

    /* renamed from: e, reason: collision with root package name */
    public final OnBackInvokedCallback f18630e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f18631f;

    public o(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10) {
        this.f18628c = onBackInvokedDispatcher;
        this.f18629d = i10;
        this.f18630e = Build.VERSION.SDK_INT == 33 ? new OnBackInvokedCallback() { // from class: Y3.m
            public final void onBackInvoked() {
                o.this.a();
            }
        } : new n(this);
    }

    @Override // Y3.h
    public final void b(boolean z5) {
        if (z5 && !this.f18631f) {
            this.f18628c.registerOnBackInvokedCallback(this.f18629d, this.f18630e);
            this.f18631f = true;
        } else {
            if (z5 || !this.f18631f) {
                return;
            }
            this.f18628c.unregisterOnBackInvokedCallback(this.f18630e);
            this.f18631f = false;
        }
    }
}
