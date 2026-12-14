package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JavaUrlRequest f53630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JavaUrlRequestUtils.CheckedRunnable f53631c;

    public /* synthetic */ h(JavaUrlRequest javaUrlRequest, JavaUrlRequestUtils.CheckedRunnable checkedRunnable, int i10) {
        this.f53629a = i10;
        this.f53630b = javaUrlRequest;
        this.f53631c = checkedRunnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53629a) {
            case 0:
                this.f53630b.lambda$errorSetting$8(this.f53631c);
                break;
            case 1:
                this.f53630b.lambda$uploadErrorSetting$10(this.f53631c);
                break;
            default:
                this.f53630b.lambda$userErrorSetting$9(this.f53631c);
                break;
        }
    }
}
