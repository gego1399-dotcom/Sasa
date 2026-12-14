package me;

import Ig.J;
import Rh.C;
import V2.r;
import be.x;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import md.K;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public DataInputStream f51883a;

    /* renamed from: b, reason: collision with root package name */
    public C4252c f51884b;

    /* renamed from: c, reason: collision with root package name */
    public r f51885c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f51886d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC4250a f51887e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f51888f;

    public static long b(byte[] bArr) {
        return (bArr[2] << 56) + ((bArr[3] & 255) << 48) + ((bArr[4] & 255) << 40) + ((bArr[5] & 255) << 32) + ((bArr[6] & 255) << 24) + ((bArr[7] & 255) << 16) + ((bArr[8] & 255) << 8) + (bArr[9] & 255);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z5, byte b7, byte[] bArr) {
        C4251b c4251b;
        if (b7 == 9) {
            if (!z5) {
                throw new C4253d("PING must not fragment across frames");
            }
            if (bArr.length > 125) {
                throw new C4253d("PING frame too long");
            }
            C4252c c4252c = this.f51884b;
            synchronized (c4252c) {
                c4252c.e((byte) 10, bArr);
            }
            return;
        }
        InterfaceC4250a interfaceC4250a = this.f51887e;
        if (interfaceC4250a != null && b7 != 0) {
            throw new C4253d("Failed to continue outstanding frame");
        }
        if (interfaceC4250a == null && b7 == 0) {
            throw new C4253d("Received continuing frame, but there's nothing to continue");
        }
        if (interfaceC4250a == null) {
            if (b7 == 2) {
                J j10 = new J();
                j10.f7986b = 0;
                j10.f7985a = new ArrayList();
                c4251b = j10;
            } else {
                C4251b c4251b2 = new C4251b();
                c4251b2.f51869a = new StringBuilder();
                c4251b = c4251b2;
            }
            this.f51887e = c4251b;
        }
        if (!this.f51887e.a(bArr)) {
            throw new C4253d("Failed to decode frame");
        }
        if (z5) {
            D2.a b8 = this.f51887e.b();
            this.f51887e = null;
            r rVar = this.f51885c;
            rVar.getClass();
            String str = b8.f3158b;
            x xVar = (x) rVar.f16521c;
            if (xVar.f23093j.p()) {
                xVar.f23093j.i(C.p("ws message: ", str), null, new Object[0]);
            }
            xVar.f23092i.execute(new K(18, rVar, str, false));
        }
    }

    public final void c() {
        byte[] bArr;
        byte b7;
        boolean z5;
        long j10;
        this.f51885c = this.f51884b.f51874c;
        while (!this.f51888f) {
            try {
                this.f51883a.readFully(this.f51886d, 0, 1);
                bArr = this.f51886d;
                b7 = bArr[0];
                z5 = (b7 & 128) != 0;
            } catch (SocketTimeoutException unused) {
            } catch (IOException e10) {
                C4253d c4253d = new C4253d("IO Error", e10);
                this.f51888f = true;
                C4252c c4252c = this.f51884b;
                c4252c.f51874c.p(c4253d);
                if (c4252c.f51872a == 3) {
                    c4252c.a();
                }
                c4252c.b();
            } catch (C4253d e11) {
                this.f51888f = true;
                C4252c c4252c2 = this.f51884b;
                c4252c2.f51874c.p(e11);
                if (c4252c2.f51872a == 3) {
                    c4252c2.a();
                }
                c4252c2.b();
            }
            if ((b7 & 112) != 0) {
                throw new C4253d("Invalid frame received");
            }
            byte b8 = (byte) (b7 & 15);
            this.f51883a.readFully(bArr, 1, 1);
            byte[] bArr2 = this.f51886d;
            byte b10 = bArr2[1];
            if (b10 < 126) {
                j10 = b10;
            } else if (b10 == 126) {
                this.f51883a.readFully(bArr2, 2, 2);
                byte[] bArr3 = this.f51886d;
                j10 = ((bArr3[2] & 255) << 8) | (bArr3[3] & 255);
            } else if (b10 == Byte.MAX_VALUE) {
                this.f51883a.readFully(bArr2, 2, 8);
                j10 = b(this.f51886d);
            } else {
                j10 = 0;
            }
            int i10 = (int) j10;
            byte[] bArr4 = new byte[i10];
            this.f51883a.readFully(bArr4, 0, i10);
            if (b8 == 8) {
                this.f51884b.b();
            } else if (b8 != 10) {
                if (b8 != 1 && b8 != 2 && b8 != 9 && b8 != 0) {
                    throw new C4253d("Unsupported opcode: " + ((int) b8));
                }
                a(z5, b8, bArr4);
            }
        }
    }
}
