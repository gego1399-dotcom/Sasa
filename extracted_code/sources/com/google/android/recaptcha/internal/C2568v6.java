package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* renamed from: com.google.android.recaptcha.internal.v6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2568v6 {

    /* renamed from: b, reason: collision with root package name */
    public static final C2568v6 f32703b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f32704a = new HashMap();

    static {
        C2559u6 c2559u6 = C2559u6.f32681a;
        C2568v6 c2568v6 = new C2568v6();
        try {
            c2568v6.a(c2559u6, AbstractC2541s6.class);
            f32703b = c2568v6;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    public final synchronized void a(InterfaceC2443h6 interfaceC2443h6, Class cls) {
        try {
            HashMap hashMap = this.f32704a;
            InterfaceC2443h6 interfaceC2443h62 = (InterfaceC2443h6) hashMap.get(cls);
            if (interfaceC2443h62 != null && !interfaceC2443h62.equals(interfaceC2443h6)) {
                String obj = cls.toString();
                StringBuilder sb2 = new StringBuilder(obj.length() + 60);
                sb2.append("Different key creator for parameters class ");
                sb2.append(obj);
                sb2.append(" already inserted");
                throw new GeneralSecurityException(sb2.toString());
            }
            hashMap.put(cls, interfaceC2443h6);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
