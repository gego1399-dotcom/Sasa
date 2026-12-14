package io.sentry;

import java.time.Instant;

/* renamed from: io.sentry.b1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3844b1 extends N0 {

    /* renamed from: a, reason: collision with root package name */
    public final Instant f48999a = Instant.now();

    @Override // io.sentry.N0
    public final long d() {
        return (this.f48999a.getEpochSecond() * 1000000000) + r0.getNano();
    }
}
