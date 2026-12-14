package Bd;

import Rh.C;
import android.util.Log;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.ProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import od.InterfaceC4496a;
import qd.C4657b;

/* loaded from: classes.dex */
public final class d implements InterfaceC4496a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1945a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1946b;

    public d(byte[] bArr) {
        if (!j0.f.b(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f1946b = new C4657b(bArr);
    }

    @Override // od.InterfaceC4496a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        switch (this.f1945a) {
            case 0:
                byte[] a2 = s.a(12);
                C4657b c4657b = (C4657b) this.f1946b;
                boolean z5 = c4657b.f54380b;
                if (a2.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length > 2147483619) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                byte[] bArr3 = new byte[z5 ? bArr.length + 28 : bArr.length + 16];
                if (z5) {
                    System.arraycopy(a2, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec a10 = C4657b.a(a2);
                r rVar = C4657b.f54378c;
                ((Cipher) rVar.get()).init(1, c4657b.f54379a, a10);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) rVar.get()).updateAAD(bArr2);
                }
                int doFinal = ((Cipher) rVar.get()).doFinal(bArr, 0, bArr.length, bArr3, z5 ? 12 : 0);
                if (doFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(C.j(doFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
            default:
                try {
                    return d(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e10) {
                    Log.w("d", "encountered a potentially transient KeyStore error, will wait and retry", e10);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                    } catch (InterruptedException unused) {
                    }
                    return d(bArr, bArr2);
                }
        }
    }

    @Override // od.InterfaceC4496a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        switch (this.f1945a) {
            case 0:
                byte[] copyOf = Arrays.copyOf(bArr, 12);
                C4657b c4657b = (C4657b) this.f1946b;
                boolean z5 = c4657b.f54380b;
                if (copyOf.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length < (z5 ? 28 : 16)) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (z5 && !ByteBuffer.wrap(copyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec a2 = C4657b.a(copyOf);
                r rVar = C4657b.f54378c;
                ((Cipher) rVar.get()).init(2, c4657b.f54379a, a2);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) rVar.get()).updateAAD(bArr2);
                }
                int i10 = z5 ? 12 : 0;
                int length = bArr.length;
                if (z5) {
                    length -= 12;
                }
                return ((Cipher) rVar.get()).doFinal(bArr, i10, length);
            default:
                try {
                    return c(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e10) {
                    Log.w("d", "encountered a potentially transient KeyStore error, will wait and retry", e10);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                    } catch (InterruptedException unused) {
                    }
                    return c(bArr, bArr2);
                }
        }
    }

    public byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKey) this.f1946b, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    public byte[] d(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (SecretKey) this.f1946b);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }

    public d(String str, KeyStore keyStore) {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f1946b = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException(C.p("Keystore cannot load the key with ID: ", str));
        }
    }
}
