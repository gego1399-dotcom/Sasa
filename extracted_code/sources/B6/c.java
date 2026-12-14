package B6;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f1643b;

    /* renamed from: c, reason: collision with root package name */
    public b f1644c;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f1642a = new byte[256];

    /* renamed from: d, reason: collision with root package name */
    public int f1645d = 0;

    public final boolean a() {
        return this.f1644c.f1632b != 0;
    }

    public final b b() {
        byte[] bArr;
        if (this.f1643b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f1644c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f1644c.f1636f = this.f1643b.getShort();
            this.f1644c.f1637g = this.f1643b.getShort();
            int c2 = c();
            b bVar = this.f1644c;
            bVar.f1638h = (c2 & 128) != 0;
            bVar.f1639i = (int) Math.pow(2.0d, (c2 & 7) + 1);
            this.f1644c.f1640j = c();
            b bVar2 = this.f1644c;
            c();
            bVar2.getClass();
            if (this.f1644c.f1638h && !a()) {
                b bVar3 = this.f1644c;
                bVar3.f1631a = e(bVar3.f1639i);
                b bVar4 = this.f1644c;
                bVar4.f1641k = bVar4.f1631a[bVar4.f1640j];
            }
        } else {
            this.f1644c.f1632b = 1;
        }
        if (!a()) {
            boolean z5 = false;
            while (!z5 && !a() && this.f1644c.f1633c <= Integer.MAX_VALUE) {
                int c4 = c();
                if (c4 == 33) {
                    int c10 = c();
                    if (c10 == 1) {
                        f();
                    } else if (c10 == 249) {
                        this.f1644c.f1634d = new a();
                        c();
                        int c11 = c();
                        a aVar = this.f1644c.f1634d;
                        int i11 = (c11 & 28) >> 2;
                        aVar.f1626g = i11;
                        if (i11 == 0) {
                            aVar.f1626g = 1;
                        }
                        aVar.f1625f = (c11 & 1) != 0;
                        short s6 = this.f1643b.getShort();
                        if (s6 < 2) {
                            s6 = 10;
                        }
                        a aVar2 = this.f1644c.f1634d;
                        aVar2.f1628i = s6 * 10;
                        aVar2.f1627h = c();
                        c();
                    } else if (c10 == 254) {
                        f();
                    } else if (c10 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb3 = new StringBuilder();
                        int i12 = 0;
                        while (true) {
                            bArr = this.f1642a;
                            if (i12 >= 11) {
                                break;
                            }
                            sb3.append((char) bArr[i12]);
                            i12++;
                        }
                        if (sb3.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b7 = bArr[1];
                                    byte b8 = bArr[2];
                                    this.f1644c.getClass();
                                }
                                if (this.f1645d > 0) {
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (c4 == 44) {
                    b bVar5 = this.f1644c;
                    if (bVar5.f1634d == null) {
                        bVar5.f1634d = new a();
                    }
                    bVar5.f1634d.f1620a = this.f1643b.getShort();
                    this.f1644c.f1634d.f1621b = this.f1643b.getShort();
                    this.f1644c.f1634d.f1622c = this.f1643b.getShort();
                    this.f1644c.f1634d.f1623d = this.f1643b.getShort();
                    int c12 = c();
                    boolean z6 = (c12 & 128) != 0;
                    int pow = (int) Math.pow(2.0d, (c12 & 7) + 1);
                    a aVar3 = this.f1644c.f1634d;
                    aVar3.f1624e = (c12 & 64) != 0;
                    if (z6) {
                        aVar3.f1630k = e(pow);
                    } else {
                        aVar3.f1630k = null;
                    }
                    this.f1644c.f1634d.f1629j = this.f1643b.position();
                    c();
                    f();
                    if (!a()) {
                        b bVar6 = this.f1644c;
                        bVar6.f1633c++;
                        bVar6.f1635e.add(bVar6.f1634d);
                    }
                } else if (c4 != 59) {
                    this.f1644c.f1632b = 1;
                } else {
                    z5 = true;
                }
            }
            b bVar7 = this.f1644c;
            if (bVar7.f1633c < 0) {
                bVar7.f1632b = 1;
            }
        }
        return this.f1644c;
    }

    public final int c() {
        try {
            return this.f1643b.get() & 255;
        } catch (Exception unused) {
            this.f1644c.f1632b = 1;
            return 0;
        }
    }

    public final void d() {
        int c2 = c();
        this.f1645d = c2;
        if (c2 <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f1645d;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.f1643b.get(this.f1642a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.f1644c.f1632b = 1;
                return;
            }
        }
    }

    public final int[] e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f1643b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f1644c.f1632b = 1;
            return iArr;
        }
    }

    public final void f() {
        int c2;
        do {
            c2 = c();
            this.f1643b.position(Math.min(this.f1643b.position() + c2, this.f1643b.limit()));
        } while (c2 > 0);
    }
}
