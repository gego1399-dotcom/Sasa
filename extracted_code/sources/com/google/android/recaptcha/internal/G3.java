package com.google.android.recaptcha.internal;

import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class G3 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final G3 f31680a = new G3();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
