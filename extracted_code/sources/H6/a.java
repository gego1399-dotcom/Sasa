package H6;

import android.os.Process;

/* loaded from: classes3.dex */
public final class a extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6177a = 0;

    public /* synthetic */ a(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f6177a) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                break;
            default:
                super.run();
                break;
        }
    }

    public /* synthetic */ a(Runnable runnable, String str) {
        super(runnable, str);
    }
}
