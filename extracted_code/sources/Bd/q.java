package Bd;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import od.InterfaceC4504i;
import zd.InterfaceC5418a;

/* loaded from: classes3.dex */
public final class q implements InterfaceC4504i {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC5418a f1977a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1978b;

    public q(InterfaceC5418a interfaceC5418a, int i10) {
        this.f1977a = interfaceC5418a;
        this.f1978b = i10;
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC5418a.c(i10, new byte[0]);
    }

    @Override // od.InterfaceC4504i
    public final void a(byte[] bArr, byte[] bArr2) {
        if (!Vb.c.t(b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // od.InterfaceC4504i
    public final byte[] b(byte[] bArr) {
        return this.f1977a.c(this.f1978b, bArr);
    }
}
