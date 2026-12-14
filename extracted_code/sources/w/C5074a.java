package w;

import android.os.Bundle;

/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5074a implements InterfaceC5075b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f56896a;

    /* renamed from: b, reason: collision with root package name */
    public final int f56897b;

    public C5074a(boolean z5, int i10) {
        this.f56896a = z5;
        this.f56897b = i10;
    }

    @Override // w.InterfaceC5075b
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 1);
        bundle.putBoolean("androidx.browser.trusted.displaymode.KEY_STICKY", this.f56896a);
        bundle.putInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE", this.f56897b);
        return bundle;
    }
}
