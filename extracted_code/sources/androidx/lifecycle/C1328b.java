package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1328b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f21704a;

    public C1328b() {
        this.f21704a = new AtomicReference(null);
    }

    public C1328b(ProcessLifecycleOwner processLifecycleOwner) {
        this.f21704a = processLifecycleOwner;
    }
}
