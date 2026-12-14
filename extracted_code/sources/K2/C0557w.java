package K2;

import I2.C0486d;
import android.os.Handler;
import i3.RunnableC3658B;
import z2.c0;

/* renamed from: K2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0557w {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f9055a;

    /* renamed from: b, reason: collision with root package name */
    public final I2.C f9056b;

    public C0557w(Handler handler, I2.C c2, int i10) {
        switch (i10) {
            case 1:
                if (c2 != null) {
                    handler.getClass();
                } else {
                    handler = null;
                }
                this.f9055a = handler;
                this.f9056b = c2;
                break;
            default:
                this.f9055a = handler;
                this.f9056b = c2;
                break;
        }
    }

    public void a(C0486d c0486d) {
        synchronized (c0486d) {
        }
        Handler handler = this.f9055a;
        if (handler != null) {
            handler.post(new RunnableC0552q(this, c0486d, 0));
        }
    }

    public void b(c0 c0Var) {
        Handler handler = this.f9055a;
        if (handler != null) {
            handler.post(new RunnableC3658B(1, this, c0Var));
        }
    }
}
