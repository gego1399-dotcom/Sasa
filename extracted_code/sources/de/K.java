package de;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class K extends io.sentry.config.a {

    /* renamed from: a, reason: collision with root package name */
    public final F f42357a;

    /* renamed from: b, reason: collision with root package name */
    public final C2957h f42358b;

    public K(F f6, C2957h c2957h) {
        this.f42357a = f6;
        this.f42358b = c2957h;
    }

    @Override // io.sentry.config.a
    public final io.sentry.config.a I(le.c cVar) {
        return new K(this.f42357a, this.f42358b.r(cVar));
    }

    @Override // io.sentry.config.a
    public final le.r Q() {
        return this.f42357a.i(this.f42358b, new ArrayList());
    }
}
