package com.adjust.sdk;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* renamed from: com.adjust.sdk.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1693w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24273a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustTimeoutCallback f24274b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24275c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f24276d;

    public /* synthetic */ RunnableC1693w(AdjustTimeoutCallback adjustTimeoutCallback, ArrayList arrayList, Context context, int i10) {
        this.f24273a = i10;
        this.f24274b = adjustTimeoutCallback;
        this.f24275c = arrayList;
        this.f24276d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24273a) {
            case 0:
                if (this.f24274b.getOnAdidReadListener() != null) {
                    synchronized (this.f24275c) {
                        this.f24275c.remove(this.f24274b);
                    }
                    new Handler(this.f24276d.getMainLooper()).post(new RunnableC1692v(0, this));
                    return;
                }
                return;
            default:
                if (this.f24274b.getOnAttributionReadListener() != null) {
                    synchronized (this.f24275c) {
                        this.f24275c.remove(this.f24274b);
                    }
                    new Handler(this.f24276d.getMainLooper()).post(new RunnableC1692v(1, this));
                    return;
                }
                return;
        }
    }
}
