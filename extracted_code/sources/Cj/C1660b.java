package cj;

import Wi.d;

/* renamed from: cj.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1660b extends AbstractC1659a {

    /* renamed from: a, reason: collision with root package name */
    public final d f24100a;

    /* renamed from: b, reason: collision with root package name */
    public Object f24101b;

    public C1660b(d dVar) {
        this.f24100a = dVar;
    }

    @Override // Xi.b
    public final boolean a() {
        return get() == 4;
    }

    @Override // gj.InterfaceC3400a
    public final int b() {
        lazySet(8);
        return 2;
    }

    @Override // gj.c
    public final void clear() {
        lazySet(32);
        this.f24101b = null;
    }

    @Override // Xi.b
    public final void dispose() {
        set(4);
        this.f24101b = null;
    }

    @Override // gj.c
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // gj.c
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.f24101b;
        this.f24101b = null;
        lazySet(32);
        return obj;
    }
}
