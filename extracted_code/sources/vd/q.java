package vd;

import java.security.GeneralSecurityException;

/* loaded from: classes3.dex */
public final class q extends RuntimeException {
    public q(String str) {
        super(str);
    }

    public q(GeneralSecurityException generalSecurityException) {
        super("Creating a LegacyProtoKey failed", generalSecurityException);
    }
}
