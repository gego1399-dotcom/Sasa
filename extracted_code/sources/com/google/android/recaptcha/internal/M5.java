package com.google.android.recaptcha.internal;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public final class M5 extends M6 implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final MessageDigest f31850d;

    /* renamed from: e, reason: collision with root package name */
    public final int f31851e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f31852f;

    /* renamed from: g, reason: collision with root package name */
    public final String f31853g;

    public M5() {
        boolean z5;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.f31850d = messageDigest;
            this.f31851e = messageDigest.getDigestLength();
            this.f31853g = "Hashing.sha256()";
            try {
                messageDigest.clone();
                z5 = true;
            } catch (CloneNotSupportedException unused) {
                z5 = false;
            }
            this.f31852f = z5;
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public final String toString() {
        return this.f31853g;
    }
}
