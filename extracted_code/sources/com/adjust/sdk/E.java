package com.adjust.sdk;

import android.content.Context;
import f4.AbstractC3274d;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class E implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24143a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f24144b;

    public /* synthetic */ E(Context context, int i10) {
        this.f24143a = i10;
        this.f24144b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24143a) {
            case 0:
                AdjustInstance.lambda$setSendingReferrersAsNotSent$2(this.f24144b);
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new E(this.f24144b, 2));
                break;
            default:
                AbstractC3274d.b(this.f24144b, new V2.w(0), AbstractC3274d.f44558a, false);
                break;
        }
    }
}
