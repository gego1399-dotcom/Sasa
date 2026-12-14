package com.adjust.sdk;

import com.adjust.sdk.scheduler.TimerOnce;
import java.util.ArrayList;

/* renamed from: com.adjust.sdk.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1691u implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24268a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24269b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24270c;

    public /* synthetic */ RunnableC1691u(int i10, String str, ArrayList arrayList) {
        this.f24268a = i10;
        this.f24269b = arrayList;
        this.f24270c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24268a) {
            case 0:
                ArrayList arrayList = this.f24269b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    OnAdidReadListener onAdidReadListener = (OnAdidReadListener) obj;
                    if (onAdidReadListener != null) {
                        onAdidReadListener.onAdidRead(this.f24270c);
                    }
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f24269b;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    OnAdidReadListener onAdidReadListener2 = (OnAdidReadListener) obj2;
                    if (onAdidReadListener2 != null) {
                        onAdidReadListener2.onAdidRead(this.f24270c);
                    }
                }
                break;
            case 2:
                ArrayList arrayList3 = this.f24269b;
                int size3 = arrayList3.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj3 = arrayList3.get(i12);
                    i12++;
                    AdjustTimeoutCallback adjustTimeoutCallback = (AdjustTimeoutCallback) obj3;
                    if (adjustTimeoutCallback != null) {
                        TimerOnce timeoutTimer = adjustTimeoutCallback.getTimeoutTimer();
                        if (timeoutTimer != null) {
                            timeoutTimer.cancel();
                        }
                        OnAdidReadListener onAdidReadListener3 = adjustTimeoutCallback.getOnAdidReadListener();
                        if (onAdidReadListener3 != null) {
                            onAdidReadListener3.onAdidRead(this.f24270c);
                        }
                        adjustTimeoutCallback.setOnAdidReadListener(null);
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f24269b;
                int size4 = arrayList4.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj4 = arrayList4.get(i13);
                    i13++;
                    AdjustTimeoutCallback adjustTimeoutCallback2 = (AdjustTimeoutCallback) obj4;
                    if (adjustTimeoutCallback2 != null) {
                        TimerOnce timeoutTimer2 = adjustTimeoutCallback2.getTimeoutTimer();
                        if (timeoutTimer2 != null) {
                            timeoutTimer2.cancel();
                        }
                        OnAdidReadListener onAdidReadListener4 = adjustTimeoutCallback2.getOnAdidReadListener();
                        if (onAdidReadListener4 != null) {
                            onAdidReadListener4.onAdidRead(this.f24270c);
                        }
                        adjustTimeoutCallback2.setOnAdidReadListener(null);
                    }
                }
                break;
        }
    }
}
