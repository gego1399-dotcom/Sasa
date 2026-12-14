package dc;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes3.dex */
public final class S extends Thread implements Q {

    /* renamed from: f, reason: collision with root package name */
    public static S f41986f;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue f41987a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f41988b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C2897a0 f41989c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f41990d;

    /* renamed from: e, reason: collision with root package name */
    public final Clock f41991e;

    public S(Context context) {
        super("GAThread");
        this.f41987a = new LinkedBlockingQueue();
        this.f41988b = false;
        this.f41991e = DefaultClock.getInstance();
        if (context != null) {
            this.f41990d = context.getApplicationContext();
        } else {
            this.f41990d = context;
        }
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                try {
                    Runnable runnable = (Runnable) this.f41987a.take();
                    if (!this.f41988b) {
                        runnable.run();
                    }
                } catch (InterruptedException e10) {
                    e10.toString();
                    AbstractC2931r0.c(4);
                }
            } catch (Exception e11) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                PrintStream printStream = new PrintStream(byteArrayOutputStream);
                u1.f42273a.n(e11, printStream);
                printStream.flush();
                String str = new String(byteArrayOutputStream.toByteArray());
                AbstractC2931r0.t(str.length() != 0 ? "Error on Google TagManager Thread: ".concat(str) : new String("Error on Google TagManager Thread: "));
                AbstractC2931r0.t("Google TagManager is shutting down.");
                this.f41988b = true;
            }
        }
    }
}
