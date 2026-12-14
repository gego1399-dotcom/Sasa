package Bd;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import od.InterfaceC4496a;
import od.InterfaceC4504i;

/* loaded from: classes3.dex */
public final class k implements InterfaceC4496a {

    /* renamed from: a, reason: collision with root package name */
    public final n f1962a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4504i f1963b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1964c;

    public k(n nVar, InterfaceC4504i interfaceC4504i, int i10) {
        this.f1962a = nVar;
        this.f1963b = interfaceC4504i;
        this.f1964c = i10;
    }

    @Override // od.InterfaceC4496a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        b bVar = (b) this.f1962a;
        bVar.getClass();
        int length = bArr.length;
        int i10 = bVar.f1937b;
        int i11 = Integer.MAX_VALUE - i10;
        if (length > i11) {
            throw new GeneralSecurityException(j0.f.f(i11, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[bArr.length + i10];
        byte[] a2 = s.a(i10);
        System.arraycopy(a2, 0, bArr3, 0, i10);
        bVar.a(bArr, 0, bArr.length, bArr3, bVar.f1937b, a2, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return Vb.c.n(bArr3, this.f1963b.b(Vb.c.n(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // od.InterfaceC4496a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f1964c;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i10);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i10, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f1963b.a(copyOfRange2, Vb.c.n(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        b bVar = (b) this.f1962a;
        bVar.getClass();
        int length2 = copyOfRange.length;
        int i11 = bVar.f1937b;
        if (length2 < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(copyOfRange, 0, bArr3, 0, i11);
        int length3 = copyOfRange.length;
        int i12 = bVar.f1937b;
        byte[] bArr4 = new byte[length3 - i12];
        bVar.a(copyOfRange, i12, copyOfRange.length - i12, bArr4, 0, bArr3, false);
        return bArr4;
    }
}
