package com.adjust.sdk;

import com.adjust.sdk.scheduler.TimerOnce;
import java.util.ArrayList;

/* renamed from: com.adjust.sdk.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1695y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f24279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdjustAttribution f24280c;

    public /* synthetic */ RunnableC1695y(ArrayList arrayList, AdjustAttribution adjustAttribution, int i10) {
        this.f24278a = i10;
        this.f24279b = arrayList;
        this.f24280c = adjustAttribution;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24278a) {
            case 0:
                ArrayList arrayList = this.f24279b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    OnAttributionReadListener onAttributionReadListener = (OnAttributionReadListener) obj;
                    if (onAttributionReadListener != null) {
                        onAttributionReadListener.onAttributionRead(this.f24280c);
                    }
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f24279b;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    AdjustTimeoutCallback adjustTimeoutCallback = (AdjustTimeoutCallback) obj2;
                    if (adjustTimeoutCallback != null) {
                        TimerOnce timeoutTimer = adjustTimeoutCallback.getTimeoutTimer();
                        if (timeoutTimer != null) {
                            timeoutTimer.cancel();
                        }
                        OnAttributionReadListener onAttributionReadListener2 = adjustTimeoutCallback.getOnAttributionReadListener();
                        if (onAttributionReadListener2 != null) {
                            onAttributionReadListener2.onAttributionRead(this.f24280c);
                        }
                        adjustTimeoutCallback.setOnAttributionReadListener(null);
                    }
                }
                break;
            case 2:
                ArrayList arrayList3 = this.f24279b;
                int size3 = arrayList3.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj3 = arrayList3.get(i12);
                    i12++;
                    OnAttributionReadListener onAttributionReadListener3 = (OnAttributionReadListener) obj3;
                    if (onAttributionReadListener3 != null) {
                        onAttributionReadListener3.onAttributionRead(this.f24280c);
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f24279b;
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
                        OnAttributionReadListener onAttributionReadListener4 = adjustTimeoutCallback2.getOnAttributionReadListener();
                        if (onAttributionReadListener4 != null) {
                            onAttributionReadListener4.onAttributionRead(this.f24280c);
                        }
                        adjustTimeoutCallback2.setOnAttributionReadListener(null);
                    }
                }
                break;
        }
    }
}
