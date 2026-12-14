package androidx.media3.exoplayer.rtsp;

import Je.c;
import W2.J;
import W2.x;
import c3.AbstractC1557a;
import c3.InterfaceC1549B;
import javax.net.SocketFactory;
import z2.C5395v;
import z2.C5398y;
import za.f;

/* loaded from: classes3.dex */
public final class RtspMediaSource$Factory implements InterfaceC1549B {

    /* renamed from: a, reason: collision with root package name */
    public final SocketFactory f21857a = SocketFactory.getDefault();

    @Override // c3.InterfaceC1549B
    public final AbstractC1557a c(C5398y c5398y) {
        c5398y.f58972b.getClass();
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        String scheme = c5395v.f58964a.getScheme();
        return new x(c5398y, (scheme == null || !f.O("rtspt", scheme)) ? new V2.f(8) : new J(), this.f21857a);
    }

    @Override // c3.InterfaceC1549B
    public final InterfaceC1549B e(c cVar) {
        return this;
    }
}
