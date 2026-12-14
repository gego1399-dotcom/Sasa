package W2;

import android.os.Handler;
import hd.l0;
import java.io.Closeable;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class A implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f17247g = StandardCharsets.UTF_8;

    /* renamed from: a, reason: collision with root package name */
    public final Ve.a f17248a;

    /* renamed from: b, reason: collision with root package name */
    public final g3.p f17249b = new g3.p("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* renamed from: c, reason: collision with root package name */
    public final Map f17250c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d, reason: collision with root package name */
    public Kl.m f17251d;

    /* renamed from: e, reason: collision with root package name */
    public Socket f17252e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f17253f;

    public A(Ve.a aVar) {
        this.f17248a = aVar;
    }

    public final void a(Socket socket) {
        this.f17252e = socket;
        this.f17251d = new Kl.m(this, socket.getOutputStream());
        this.f17249b.f(new z(this, socket.getInputStream()), new V2.f(7, this), 0);
    }

    public final void b(l0 l0Var) {
        this.f17251d.getClass();
        Kl.m mVar = this.f17251d;
        mVar.getClass();
        ((Handler) mVar.f9331d).post(new T2.p(mVar, new D2.a(B.f17261h, 9).p(l0Var).getBytes(f17247g), l0Var));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17253f) {
            return;
        }
        try {
            Kl.m mVar = this.f17251d;
            if (mVar != null) {
                mVar.close();
            }
            this.f17249b.e(null);
            Socket socket = this.f17252e;
            if (socket != null) {
                socket.close();
            }
            this.f17253f = true;
        } catch (Throwable th2) {
            this.f17253f = true;
            throw th2;
        }
    }
}
