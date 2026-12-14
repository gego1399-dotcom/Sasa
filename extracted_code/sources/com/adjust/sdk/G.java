package com.adjust.sdk;

/* loaded from: classes3.dex */
public final class G implements InstallReferrerReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnGooglePlayInstallReferrerReadListener f24147a;

    public G(OnGooglePlayInstallReferrerReadListener onGooglePlayInstallReferrerReadListener) {
        this.f24147a = onGooglePlayInstallReferrerReadListener;
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public final void onFail(String str) {
        this.f24147a.onFail(str);
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public final void onInstallReferrerRead(ReferrerDetails referrerDetails, String str) {
        this.f24147a.onInstallReferrerRead(new GooglePlayInstallReferrerDetails(referrerDetails));
    }
}
