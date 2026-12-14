package com.incognia.internal;

import android.security.keystore.KeyGenParameterSpec;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.spec.ECGenParameterSpec;
import javax.crypto.KeyGenerator;
import kotlin.text.a;

/* loaded from: classes.dex */
public final class MkB {

    /* renamed from: W, reason: collision with root package name */
    public static final String f35955W = (String) wGk.hyF.getValue();

    /* renamed from: b, reason: collision with root package name */
    public final KeyStore f35956b;

    public MkB() {
        KeyStore keyStore;
        try {
            keyStore = KeyStore.getInstance(f35955W);
        } catch (KeyStoreException unused) {
            keyStore = null;
        }
        this.f35956b = keyStore;
    }

    public static void b(MkB mkB, String str) {
        try {
            if (CnH.b(CnH.f35271b, 24, 0, 2)) {
                KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setUserAuthenticationRequired(true).setInvalidatedByBiometricEnrollment(true).build();
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", f35955W);
                keyGenerator.init(build);
                keyGenerator.generateKey();
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(String str, String str2) {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(str, 12).setAlgorithmParameterSpec(new ECGenParameterSpec((String) wGk.CD.getValue())).setDigests("SHA-256").setKeySize(256).setAttestationChallenge(str2.getBytes(a.f50919a)).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", f35955W);
            keyPairGenerator.initialize(build);
            keyPairGenerator.generateKeyPair();
        }
    }
}
