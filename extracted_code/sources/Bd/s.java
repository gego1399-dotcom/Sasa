package Bd;

import java.security.SecureRandom;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final r f1980a = new r(0);

    public static byte[] a(int i10) {
        byte[] bArr = new byte[i10];
        ((SecureRandom) f1980a.get()).nextBytes(bArr);
        return bArr;
    }
}
