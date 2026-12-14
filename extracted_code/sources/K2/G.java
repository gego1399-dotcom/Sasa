package K2;

import android.os.Handler;
import i1.ExecutorC3638A;

/* loaded from: classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f8812a;

    /* renamed from: b, reason: collision with root package name */
    public final F f8813b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H f8814c;

    public G(H h6) {
        this.f8814c = h6;
        Handler q5 = C2.P.q(null);
        this.f8812a = q5;
        F f6 = new F(this);
        this.f8813b = f6;
        h6.f8818a.registerStreamEventCallback(new ExecutorC3638A(1, q5), f6);
    }

    public static void a(G g8) {
        g8.f8814c.f8818a.unregisterStreamEventCallback(g8.f8813b);
        g8.f8812a.removeCallbacksAndMessages(null);
    }
}
