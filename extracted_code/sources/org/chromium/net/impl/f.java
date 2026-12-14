package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements JavaUrlRequestUtils.CheckedRunnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53625a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JavaUploadDataSinkBase f53626b;

    public /* synthetic */ f(JavaUploadDataSinkBase javaUploadDataSinkBase, int i10) {
        this.f53625a = i10;
        this.f53626b = javaUploadDataSinkBase;
    }

    @Override // org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
    /* renamed from: run */
    public final void mo79run() {
        switch (this.f53625a) {
            case 0:
                this.f53626b.lambda$readFromProvider$3();
                break;
            default:
                this.f53626b.lambda$startRead$1();
                break;
        }
    }
}
