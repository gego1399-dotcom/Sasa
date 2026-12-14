package Ak;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ak.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0107d extends OutputStream {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f903f = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    public int f906c;

    /* renamed from: e, reason: collision with root package name */
    public int f908e;

    /* renamed from: a, reason: collision with root package name */
    public final int f904a = 128;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f905b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public byte[] f907d = new byte[128];

    public final void a(int i10) {
        this.f905b.add(new x(this.f907d));
        int length = this.f906c + this.f907d.length;
        this.f906c = length;
        this.f907d = new byte[Math.max(this.f904a, Math.max(i10, length >>> 1))];
        this.f908e = 0;
    }

    public final void b() {
        int i10 = this.f908e;
        byte[] bArr = this.f907d;
        int length = bArr.length;
        ArrayList arrayList = this.f905b;
        if (i10 >= length) {
            arrayList.add(new x(this.f907d));
            this.f907d = f903f;
        } else if (i10 > 0) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            arrayList.add(new x(bArr2));
        }
        this.f906c += this.f908e;
        this.f908e = 0;
    }

    public final synchronized AbstractC0108e c() {
        ArrayList arrayList;
        b();
        arrayList = this.f905b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((AbstractC0108e) it.next());
            }
            arrayList = arrayList2;
        }
        return arrayList.isEmpty() ? AbstractC0108e.f909a : AbstractC0108e.f(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i10;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i10 = this.f906c + this.f908e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i10));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i10) {
        try {
            if (this.f908e == this.f907d.length) {
                a(1);
            }
            byte[] bArr = this.f907d;
            int i11 = this.f908e;
            this.f908e = i11 + 1;
            bArr[i11] = (byte) i10;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i10, int i11) {
        try {
            byte[] bArr2 = this.f907d;
            int length = bArr2.length;
            int i12 = this.f908e;
            if (i11 <= length - i12) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f908e += i11;
            } else {
                int length2 = bArr2.length - i12;
                System.arraycopy(bArr, i10, bArr2, i12, length2);
                int i13 = i11 - length2;
                a(i13);
                System.arraycopy(bArr, i10 + length2, this.f907d, 0, i13);
                this.f908e = i13;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
