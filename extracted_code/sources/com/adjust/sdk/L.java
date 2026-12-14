package com.adjust.sdk;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class L implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f24159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24160c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdjustInstance f24161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24162e;

    public /* synthetic */ L(AdjustInstance adjustInstance, Context context, Object obj, long j10, int i10) {
        this.f24158a = i10;
        this.f24161d = adjustInstance;
        this.f24159b = context;
        this.f24162e = obj;
        this.f24160c = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.f24158a) {
            case 0:
                Context context = this.f24159b;
                String adidFromActivityStateFile = Util.getAdidFromActivityStateFile(context);
                if (adidFromActivityStateFile == null) {
                    OnAdidReadListener onAdidReadListener = (OnAdidReadListener) this.f24162e;
                    arrayList = this.f24161d.cachedAdidReadTimeoutCallbacks;
                    ActivityHandler.queueGetAdidWithTimeout(this.f24160c, onAdidReadListener, arrayList, context);
                    break;
                } else {
                    new Handler(context.getMainLooper()).post(new RunnableC1690t(11, this, adidFromActivityStateFile));
                    break;
                }
            default:
                Context context2 = this.f24159b;
                AdjustAttribution attributionFromAttributionFile = Util.getAttributionFromAttributionFile(context2);
                if (attributionFromAttributionFile == null) {
                    OnAttributionReadListener onAttributionReadListener = (OnAttributionReadListener) this.f24162e;
                    arrayList2 = this.f24161d.cachedAttributionReadTimeoutCallbacks;
                    ActivityHandler.queueGetAttributionWithTimeout(this.f24160c, onAttributionReadListener, arrayList2, context2);
                    break;
                } else {
                    new Handler(context2.getMainLooper()).post(new RunnableC1690t(12, this, attributionFromAttributionFile));
                    break;
                }
        }
    }
}
