package com.google.android.gms.internal.identity;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class O implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final O f29510a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ O[] f29511b;

    static {
        O o3 = new O("INSTANCE", 0);
        f29510a = o3;
        f29511b = new O[]{o3};
    }

    public static O[] values() {
        return (O[]) f29511b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
