package com.adjust.sdk;

/* renamed from: com.adjust.sdk.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1689s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24257b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24258c;

    public /* synthetic */ RunnableC1689s(int i10, Object obj, Object obj2) {
        this.f24256a = i10;
        this.f24257b = obj;
        this.f24258c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityState activityState;
        AdjustAttribution adjustAttribution;
        switch (this.f24256a) {
            case 0:
                OnAdidReadListener onAdidReadListener = (OnAdidReadListener) this.f24258c;
                activityState = ((ActivityHandler) this.f24257b).activityState;
                onAdidReadListener.onAdidRead(activityState.adid);
                break;
            case 1:
                OnAttributionReadListener onAttributionReadListener = (OnAttributionReadListener) this.f24258c;
                adjustAttribution = ((ActivityHandler) this.f24257b).attribution;
                onAttributionReadListener.onAttributionRead(adjustAttribution);
                break;
            default:
                ((PackageHandler) this.f24257b).addI((ActivityPackage) this.f24258c);
                break;
        }
    }
}
