package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.util.Clock;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class G3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f29682a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29683b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29684c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ M3 f29685d;

    public G3(M3 m32, boolean z5) {
        Objects.requireNonNull(m32);
        this.f29685d = m32;
        Clock clock = m32.f29823a;
        this.f29682a = clock.currentTimeMillis();
        this.f29683b = clock.elapsedRealtime();
        this.f29684c = z5;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        M3 m32 = this.f29685d;
        if (m32.f29828f) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e10) {
            m32.d(e10, false, this.f29684c);
            b();
        }
    }
}
