package com.adjust.sdk;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class T implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f24176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f24177b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object[] f24178c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InstallReferrer f24179d;

    public T(InstallReferrer installReferrer, Object obj, Method method, Object[] objArr) {
        this.f24179d = installReferrer;
        this.f24176a = obj;
        this.f24177b = method;
        this.f24178c = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InstallReferrerReadListener installReferrerReadListener;
        InstallReferrer installReferrer = this.f24179d;
        try {
            installReferrer.invokeI(this.f24176a, this.f24177b, this.f24178c);
        } catch (Throwable th2) {
            installReferrerReadListener = installReferrer.referrerCallback;
            installReferrerReadListener.onFail(Util.formatString("invoke error (%s) thrown by (%s)", th2.getMessage(), th2.getClass().getCanonicalName()));
        }
    }
}
