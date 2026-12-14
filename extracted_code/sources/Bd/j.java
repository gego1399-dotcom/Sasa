package Bd;

import Fi.AbstractC0388m;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import od.InterfaceC4496a;
import qd.C4659d;

/* loaded from: classes3.dex */
public final class j implements InterfaceC4496a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1960a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0388m f1961b;

    public j(int i10, byte[] bArr) {
        this.f1960a = i10;
        switch (i10) {
            case 1:
                this.f1961b = new C4659d(1, bArr);
                break;
            default:
                this.f1961b = new C4659d(0, bArr);
                break;
        }
    }

    @Override // od.InterfaceC4496a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        switch (this.f1960a) {
            case 0:
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] a2 = s.a(12);
                allocate.put(a2);
                ((C4659d) this.f1961b).g(allocate, a2, bArr, bArr2);
                return allocate.array();
            default:
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] a10 = s.a(24);
                allocate2.put(a10);
                ((C4659d) this.f1961b).g(allocate2, a10, bArr, bArr2);
                return allocate2.array();
        }
    }

    @Override // od.InterfaceC4496a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        switch (this.f1960a) {
            case 0:
                if (bArr.length < 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                byte[] copyOf = Arrays.copyOf(bArr, 12);
                return ((C4659d) this.f1961b).e(ByteBuffer.wrap(bArr, 12, bArr.length - 12), copyOf, bArr2);
            default:
                if (bArr.length < 40) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                byte[] copyOf2 = Arrays.copyOf(bArr, 24);
                return ((C4659d) this.f1961b).e(ByteBuffer.wrap(bArr, 24, bArr.length - 24), copyOf2, bArr2);
        }
    }
}
