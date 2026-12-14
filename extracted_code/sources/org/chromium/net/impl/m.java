package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequest;

/* loaded from: classes4.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53646a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f53647b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f53648c;

    public /* synthetic */ m(String str, Runnable runnable, int i10) {
        this.f53646a = i10;
        this.f53647b = str;
        this.f53648c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53646a) {
            case 0:
                JavaUrlRequest.lambda$executeOnExecutor$15(this.f53647b, this.f53648c);
                break;
            case 1:
                JavaUrlRequest.AsyncUrlRequestCallback.lambda$executeOnFallbackExecutor$9(this.f53647b, this.f53648c);
                break;
            case 2:
                JavaUrlRequest.AsyncUrlRequestCallback.lambda$executeOnUserExecutor$8(this.f53647b, this.f53648c);
                break;
            default:
                JavaUploadDataSinkBase.lambda$executeOnExecutor$4(this.f53647b, this.f53648c);
                break;
        }
    }
}
