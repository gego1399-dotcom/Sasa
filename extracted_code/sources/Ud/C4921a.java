package ud;

import A.B;
import Bd.d;
import Bd.s;
import Bd.t;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;

/* renamed from: ud.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4921a {

    /* renamed from: a, reason: collision with root package name */
    public KeyStore f55475a;

    public C4921a() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f55475a = keyStore;
        } catch (IOException | GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void a(String str) {
        if (new C4921a().c(str)) {
            throw new IllegalArgumentException(B.m("cannot generate a new key ", str, " because it already exists; please delete it with deleteKey() and try again"));
        }
        String b7 = t.b(str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(b7, 3).setKeySize(256).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    public final synchronized d b(String str) {
        d dVar;
        dVar = new d(t.b(str), this.f55475a);
        byte[] a2 = s.a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(a2, dVar.b(dVar.a(a2, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return dVar;
    }

    public final synchronized boolean c(String str) {
        String b7;
        b7 = t.b(str);
        try {
        } catch (NullPointerException unused) {
            Log.w("a", "Keystore is temporarily unavailable, wait 20ms, reinitialize Keystore and try again.");
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f55475a = keyStore;
                keyStore.load(null);
            } catch (IOException e10) {
                throw new GeneralSecurityException(e10);
            } catch (InterruptedException unused2) {
            }
            return this.f55475a.containsAlias(b7);
        }
        return this.f55475a.containsAlias(b7);
    }
}
