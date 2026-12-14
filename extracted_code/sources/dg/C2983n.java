package dg;

import com.incognia.internal.Lsv;
import com.incognia.internal.Vpb;
import java.lang.Thread;

/* renamed from: dg.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2983n implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42586a;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        switch (this.f42586a) {
            case 0:
                Lsv.b(thread, th2);
                break;
            default:
                Vpb.b(thread, th2);
                break;
        }
    }
}
