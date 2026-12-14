package nc;

import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;

/* renamed from: nc.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4375d0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final String f52598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4384g0 f52599b;

    public C4375d0(C4384g0 c4384g0, String str) {
        this.f52599b = c4384g0;
        Preconditions.checkNotNull(str);
        this.f52598a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        S s6 = ((C4390i0) this.f52599b.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52428g.c(th2, this.f52598a);
    }
}
