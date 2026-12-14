package com.google.android.gms.internal.measurement;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class C5 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C5 f29614a = new C5();

    @Override // java.util.concurrent.ThreadFactory
    public final /* synthetic */ Thread newThread(Runnable runnable) {
        Object obj = C2369z5.f30519j;
        return new Thread(runnable, "ProcessStablePhenotypeFlag");
    }
}
