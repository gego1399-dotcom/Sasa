package O1;

import android.os.Process;

/* loaded from: classes3.dex */
public final class l extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final int f11043a;

    public l(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f11043a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f11043a);
        super.run();
    }
}
