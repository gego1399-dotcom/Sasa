package qd;

import Bd.r;
import Bd.t;
import j0.f;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import q1.w;

/* renamed from: qd.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4657b {

    /* renamed from: c, reason: collision with root package name */
    public static final r f54378c = new r(6);

    /* renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f54379a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54380b;

    public C4657b(byte[] bArr) {
        if (!f.b(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        t.a(bArr.length);
        this.f54379a = new SecretKeySpec(bArr, "AES");
        this.f54380b = true;
    }

    public static AlgorithmParameterSpec a(byte[] bArr) {
        int length = bArr.length;
        return (!"The Android Project".equals(System.getProperty("java.vendor")) || w.d().intValue() > 19) ? new GCMParameterSpec(128, bArr, 0, length) : new IvParameterSpec(bArr, 0, length);
    }
}
