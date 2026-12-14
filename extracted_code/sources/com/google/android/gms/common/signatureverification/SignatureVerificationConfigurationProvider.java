package com.google.android.gms.common.signatureverification;

import L6.E;
import Qb.a;

/* loaded from: classes3.dex */
public class SignatureVerificationConfigurationProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final SignatureVerificationConfiguration f29218a;

    static {
        E e10;
        synchronized (a.class) {
            try {
                if (a.f12809a == null) {
                    E e11 = new E(15);
                    synchronized (a.class) {
                        if (a.f12809a != null) {
                            throw new IllegalStateException("Redundantly setting SignatureVerificationConfiguration");
                        }
                        a.f12809a = e11;
                    }
                }
                e10 = a.f12809a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f29218a = e10;
    }

    private SignatureVerificationConfigurationProvider() {
    }
}
