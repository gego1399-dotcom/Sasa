package dl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: dl.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3070w {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43042b = AtomicIntegerFieldUpdater.newUpdater(C3070w.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f43043a;

    public C3070w(Throwable th2, boolean z5) {
        this.f43043a = th2;
        this._handled$volatile = z5 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f43043a + ']';
    }
}
