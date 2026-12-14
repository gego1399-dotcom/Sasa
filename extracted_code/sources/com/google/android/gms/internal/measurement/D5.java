package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class D5 implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ D5 f29626a = new D5();

    @Override // gd.s
    public final Object get() {
        Object obj = C2369z5.f30519j;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(C5.f29614a);
        return newSingleThreadScheduledExecutor instanceof md.U ? (md.U) newSingleThreadScheduledExecutor : new md.X(newSingleThreadScheduledExecutor);
    }
}
