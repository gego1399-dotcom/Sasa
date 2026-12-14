package E6;

import android.os.Process;
import java.util.logging.Level;
import uj.C4979a;

/* renamed from: E6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC0287a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4000a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f4001b;

    public /* synthetic */ RunnableC0287a(Runnable runnable, int i10) {
        this.f4000a = i10;
        this.f4001b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4000a) {
            case 0:
                Process.setThreadPriority(10);
                this.f4001b.run();
                return;
            case 1:
                this.f4001b.run();
                return;
            default:
                try {
                    this.f4001b.run();
                    synchronized (C4979a.class) {
                        try {
                            int i10 = C4979a.f55953e - 1;
                            C4979a.f55953e = i10;
                            if (i10 == 0) {
                                C4979a.f55952d.shutdown();
                                C4979a.f55952d = null;
                                C4979a.f55951c = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    try {
                        C4979a.f55949a.log(Level.SEVERE, "Task threw exception", th2);
                        throw th2;
                    } catch (Throwable th3) {
                        synchronized (C4979a.class) {
                            try {
                                int i11 = C4979a.f55953e - 1;
                                C4979a.f55953e = i11;
                                if (i11 == 0) {
                                    C4979a.f55952d.shutdown();
                                    C4979a.f55952d = null;
                                    C4979a.f55951c = null;
                                }
                                throw th3;
                            } finally {
                            }
                        }
                    }
                }
        }
    }

    public String toString() {
        switch (this.f4000a) {
            case 1:
                return this.f4001b.toString();
            default:
                return super.toString();
        }
    }
}
