package C2;

import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f2280b = new ArrayList(50);

    /* renamed from: a, reason: collision with root package name */
    public final Handler f2281a;

    public K(Handler handler) {
        this.f2281a = handler;
    }

    public static J b() {
        J j10;
        ArrayList arrayList = f2280b;
        synchronized (arrayList) {
            try {
                j10 = arrayList.isEmpty() ? new J() : (J) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j10;
    }

    public final J a(int i10, Object obj) {
        J b7 = b();
        b7.f2279a = this.f2281a.obtainMessage(i10, obj);
        return b7;
    }

    public final boolean c(Runnable runnable) {
        return this.f2281a.post(runnable);
    }

    public final void d(int i10) {
        P4.y.k(i10 != 0);
        this.f2281a.removeMessages(i10);
    }

    public final boolean e(int i10) {
        return this.f2281a.sendEmptyMessage(i10);
    }
}
