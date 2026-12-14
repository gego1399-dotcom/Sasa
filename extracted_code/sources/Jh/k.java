package Jh;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public final class k implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f8530a = F1.a.c(Looper.getMainLooper());

    @Override // Jh.e
    public final void a(c cVar) {
        this.f8530a.post(cVar);
    }
}
