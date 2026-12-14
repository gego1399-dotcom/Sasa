package W2;

import C2.P;
import android.net.Uri;
import java.net.DatagramSocket;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class K implements InterfaceC1028e {

    /* renamed from: a, reason: collision with root package name */
    public final F2.H f17305a = new F2.H(androidx.room.I.R(8000));

    /* renamed from: b, reason: collision with root package name */
    public K f17306b;

    @Override // W2.InterfaceC1028e
    public final String c() {
        int f6 = f();
        P4.y.x(f6 != -1);
        String str = P.f2293a;
        Locale locale = Locale.US;
        return j0.f.g(f6, "RTP/AVP;unicast;client_port=", f6 + 1, "-");
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f17305a.close();
        K k10 = this.f17306b;
        if (k10 != null) {
            k10.close();
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(F2.l lVar) {
        this.f17305a.d(lVar);
        return -1L;
    }

    @Override // W2.InterfaceC1028e
    public final int f() {
        DatagramSocket datagramSocket = this.f17305a.f4803i;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f17305a.f4802h;
    }

    @Override // F2.InterfaceC0375h
    public final void o(F2.F f6) {
        this.f17305a.o(f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f17305a.read(bArr, i10, i11);
        } catch (F2.G e10) {
            if (e10.f4826a == 2002) {
                return -1;
            }
            throw e10;
        }
    }

    @Override // W2.InterfaceC1028e
    public final boolean t() {
        return true;
    }

    @Override // W2.InterfaceC1028e
    public final I v() {
        return null;
    }
}
