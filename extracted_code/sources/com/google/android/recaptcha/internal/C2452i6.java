package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.recaptcha.internal.i6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2452i6 {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f32407c = Logger.getLogger(C2452i6.class.getName());

    /* renamed from: d, reason: collision with root package name */
    public static final C2452i6 f32408d = new C2452i6();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f32409a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f32410b = new ConcurrentHashMap();

    public final synchronized void a(C2515p6 c2515p6, int i10, boolean z5) {
        if (!AbstractC2550t6.l(i10)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        b(c2515p6, z5);
    }

    public final synchronized void b(C2515p6 c2515p6, boolean z5) {
        try {
            String str = c2515p6.f32592a;
            if (z5) {
                ConcurrentHashMap concurrentHashMap = this.f32410b;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = this.f32409a;
            C2515p6 c2515p62 = (C2515p6) concurrentHashMap2.get(str);
            if (c2515p62 != null && !c2515p62.getClass().equals(c2515p6.getClass())) {
                f32407c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + c2515p62.getClass().getName() + ", cannot be re-registered with " + c2515p6.getClass().getName());
            }
            concurrentHashMap2.putIfAbsent(str, c2515p6);
            this.f32410b.put(str, Boolean.valueOf(z5));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
