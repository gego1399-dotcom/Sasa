package io.sentry;

import java.io.File;

/* renamed from: io.sentry.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3877p {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f49211a;

    /* renamed from: b, reason: collision with root package name */
    public final ILogger f49212b;

    /* renamed from: c, reason: collision with root package name */
    public final long f49213c;

    /* renamed from: d, reason: collision with root package name */
    public final C1 f49214d;

    public AbstractC3877p(IScopes iScopes, ILogger iLogger, long j10, int i10) {
        this.f49211a = iScopes;
        this.f49212b = iLogger;
        this.f49213c = j10;
        this.f49214d = new C1(new C3851e(i10));
    }

    public abstract boolean a(String str);

    public abstract void b(File file, Hint hint);
}
