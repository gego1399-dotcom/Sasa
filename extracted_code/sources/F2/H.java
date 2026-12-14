package F2;

import android.net.Uri;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes3.dex */
public final class H extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public final int f4799e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f4800f;

    /* renamed from: g, reason: collision with root package name */
    public final DatagramPacket f4801g;

    /* renamed from: h, reason: collision with root package name */
    public Uri f4802h;

    /* renamed from: i, reason: collision with root package name */
    public DatagramSocket f4803i;

    /* renamed from: j, reason: collision with root package name */
    public MulticastSocket f4804j;

    /* renamed from: k, reason: collision with root package name */
    public InetAddress f4805k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4806l;
    public int m;

    public H() {
        this(JosStatusCodes.RTN_CODE_COMMON_ERROR);
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f4802h = null;
        MulticastSocket multicastSocket = this.f4804j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f4805k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f4804j = null;
        }
        DatagramSocket datagramSocket = this.f4803i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f4803i = null;
        }
        this.f4805k = null;
        this.m = 0;
        if (this.f4806l) {
            this.f4806l = false;
            e();
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        Uri uri = lVar.f4842a;
        this.f4802h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f4802h.getPort();
        g();
        try {
            this.f4805k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f4805k, port);
            if (this.f4805k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f4804j = multicastSocket;
                multicastSocket.joinGroup(this.f4805k);
                this.f4803i = this.f4804j;
            } else {
                this.f4803i = new DatagramSocket(inetSocketAddress);
            }
            this.f4803i.setSoTimeout(this.f4799e);
            this.f4806l = true;
            h(lVar);
            return -1L;
        } catch (IOException e10) {
            throw new G(2001, e10);
        } catch (SecurityException e11) {
            throw new G(2006, e11);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f4802h;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.m;
        DatagramPacket datagramPacket = this.f4801g;
        if (i12 == 0) {
            try {
                DatagramSocket datagramSocket = this.f4803i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.m = length;
                a(length);
            } catch (SocketTimeoutException e10) {
                throw new G(2002, e10);
            } catch (IOException e11) {
                throw new G(2001, e11);
            }
        }
        int length2 = datagramPacket.getLength();
        int i13 = this.m;
        int min = Math.min(i13, i11);
        System.arraycopy(this.f4800f, length2 - i13, bArr, i10, min);
        this.m -= min;
        return min;
    }

    public H(int i10) {
        super(true);
        this.f4799e = i10;
        byte[] bArr = new byte[2000];
        this.f4800f = bArr;
        this.f4801g = new DatagramPacket(bArr, 0, 2000);
    }
}
