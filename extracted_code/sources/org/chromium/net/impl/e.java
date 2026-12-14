package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements JavaUrlRequestUtils.CheckedRunnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JavaUploadDataSinkBase f53623b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f53624c;

    public /* synthetic */ e(JavaUploadDataSinkBase javaUploadDataSinkBase, boolean z5, int i10) {
        this.f53622a = i10;
        this.f53623b = javaUploadDataSinkBase;
        this.f53624c = z5;
    }

    @Override // org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
    /* renamed from: run */
    public final void mo79run() {
        switch (this.f53622a) {
            case 0:
                this.f53623b.lambda$start$6(this.f53624c);
                break;
            default:
                this.f53623b.lambda$onReadSucceeded$0(this.f53624c);
                break;
        }
    }
}
