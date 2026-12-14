package Va;

import android.content.ComponentName;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c extends v.l {

    /* renamed from: a, reason: collision with root package name */
    public static v.k f16925a;

    /* renamed from: b, reason: collision with root package name */
    public static v.o f16926b;

    /* renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f16927c = new ReentrantLock();

    @Override // v.l
    public final void onCustomTabsServiceConnected(ComponentName name, v.h hVar) {
        v.k kVar;
        Intrinsics.d(name, "name");
        hVar.g();
        f16925a = (v.k) hVar;
        ReentrantLock reentrantLock = f16927c;
        reentrantLock.lock();
        if (f16926b == null && (kVar = f16925a) != null) {
            f16926b = kVar.f(null);
        }
        reentrantLock.unlock();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.d(componentName, "componentName");
    }
}
