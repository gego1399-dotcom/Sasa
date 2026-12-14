package vd;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final g f56799b = new g();

    /* renamed from: c, reason: collision with root package name */
    public static final f f56800c = new f();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f56801a = new AtomicReference();

    public static g b() {
        return f56799b;
    }

    public final f a() {
        f fVar = (f) this.f56801a.get();
        return fVar == null ? f56800c : fVar;
    }
}
