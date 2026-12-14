package io.sentry.android.replay;

import android.util.Log;
import java.io.Closeable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48854a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Closeable f48855b;

    public /* synthetic */ n(Closeable closeable, int i10) {
        this.f48854a = i10;
        this.f48855b = closeable;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.lang.Runnable
    public final void run() {
        Field field;
        int i10 = this.f48854a;
        Closeable closeable = this.f48855b;
        switch (i10) {
            case 0:
                ReplayIntegration.finalizePreviousReplay$lambda$0((ReplayIntegration) closeable);
                break;
            default:
                RootViewsSpy rootViewsSpy = (RootViewsSpy) closeable;
                if (!rootViewsSpy.f48748a.get()) {
                    Object obj = A.f48715a;
                    com.shakebugs.shake.internal.D d7 = new com.shakebugs.shake.internal.D(24, rootViewsSpy);
                    try {
                        Object value = A.f48716b.getValue();
                        if (value != null && (field = (Field) A.f48717c.getValue()) != null) {
                            Object obj2 = field.get(value);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>");
                            field.set(value, d7.invoke((ArrayList) obj2));
                            break;
                        }
                    } catch (Throwable th2) {
                        Log.w("WindowManagerSpy", th2);
                    }
                }
                break;
        }
    }
}
