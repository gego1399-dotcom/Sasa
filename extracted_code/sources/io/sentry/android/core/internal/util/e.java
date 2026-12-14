package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import io.sentry.transport.ICurrentDateProvider;

/* loaded from: classes.dex */
public final class e implements ICurrentDateProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final e f48520a = new e();

    @Override // io.sentry.transport.ICurrentDateProvider
    public long b() {
        return SystemClock.uptimeMillis();
    }
}
