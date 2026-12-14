package P2;

import F2.F;
import F2.InterfaceC0375h;
import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public final class a implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0375h f12027a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12028b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f12029c;

    /* renamed from: d, reason: collision with root package name */
    public CipherInputStream f12030d;

    public a(InterfaceC0375h interfaceC0375h, byte[] bArr, byte[] bArr2) {
        this.f12027a = interfaceC0375h;
        this.f12028b = bArr;
        this.f12029c = bArr2;
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        if (this.f12030d != null) {
            this.f12030d = null;
            this.f12027a.close();
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(F2.l lVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f12028b, "AES"), new IvParameterSpec(this.f12029c));
                F2.j jVar = new F2.j(this.f12027a, lVar);
                this.f12030d = new CipherInputStream(jVar, cipher);
                jVar.a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f12027a.getUri();
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        return this.f12027a.n();
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
        f6.getClass();
        this.f12027a.o(f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        this.f12030d.getClass();
        int read = this.f12030d.read(bArr, i10, i11);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
