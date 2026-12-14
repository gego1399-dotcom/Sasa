package androidx.fragment.app;

import android.os.Handler;

/* loaded from: classes.dex */
public abstract class T extends Q {

    /* renamed from: a, reason: collision with root package name */
    public final N f21462a;

    /* renamed from: b, reason: collision with root package name */
    public final N f21463b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f21464c;

    /* renamed from: d, reason: collision with root package name */
    public final l0 f21465d;

    public T(N n) {
        Handler handler = new Handler();
        this.f21462a = n;
        this.f21463b = n;
        this.f21464c = handler;
        this.f21465d = new l0();
    }
}
