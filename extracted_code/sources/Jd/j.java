package Jd;

import Rd.A0;
import android.os.Process;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8472a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f8473b;

    public /* synthetic */ j(Runnable runnable, int i10) {
        this.f8472a = i10;
        this.f8473b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8472a) {
            case 0:
                this.f8473b.run();
                break;
            case 1:
                Process.setThreadPriority(0);
                this.f8473b.run();
                break;
            default:
                try {
                    this.f8473b.run();
                    break;
                } catch (Exception e10) {
                    A0.s("Executor", "Background execution failure.", e10);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f8472a) {
            case 0:
                return this.f8473b.toString();
            default:
                return super.toString();
        }
    }
}
