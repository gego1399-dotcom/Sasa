package jj;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: jj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3958a extends AtomicBoolean implements Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f50145a;

    /* renamed from: b, reason: collision with root package name */
    public final b f50146b;

    public C3958a(Wi.d dVar, b bVar) {
        this.f50145a = dVar;
        this.f50146b = bVar;
    }

    @Override // Xi.b
    public final boolean a() {
        return get();
    }

    @Override // Xi.b
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.f50146b.d(this);
        }
    }
}
