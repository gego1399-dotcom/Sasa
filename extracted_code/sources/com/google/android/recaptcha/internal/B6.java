package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class B6 {

    /* renamed from: b, reason: collision with root package name */
    public static final B6 f31554b;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f31555a = new AtomicReference(new S6(new D3(3)));

    static {
        try {
            B6 b62 = new B6();
            b62.a(new C2488m6(C2532r6.class, C2604z6.f32857b));
            f31554b = b62;
        } catch (Exception e10) {
            throw new T6(e10);
        }
    }

    public final synchronized void a(C2488m6 c2488m6) {
        AtomicReference atomicReference = this.f31555a;
        D3 d32 = new D3((S6) atomicReference.get());
        d32.b(c2488m6);
        atomicReference.set(new S6(d32));
    }

    public final synchronized void b(C2470k6 c2470k6) {
        AtomicReference atomicReference = this.f31555a;
        D3 d32 = new D3((S6) atomicReference.get());
        d32.d(c2470k6);
        atomicReference.set(new S6(d32));
    }

    public final synchronized void c(E6 e62) {
        AtomicReference atomicReference = this.f31555a;
        D3 d32 = new D3((S6) atomicReference.get());
        d32.e(e62);
        atomicReference.set(new S6(d32));
    }

    public final synchronized void d(D6 d62) {
        AtomicReference atomicReference = this.f31555a;
        D3 d32 = new D3((S6) atomicReference.get());
        d32.f(d62);
        atomicReference.set(new S6(d32));
    }

    public final M6 e(L6 l62) {
        S6 s6 = (S6) this.f31555a.get();
        s6.getClass();
        Q6 q62 = new Q6(L6.class, (C2534s) l62.f31830b);
        HashMap hashMap = s6.f32005b;
        if (hashMap.containsKey(q62)) {
            return ((C2470k6) hashMap.get(q62)).f32478b.f(l62);
        }
        String q63 = q62.toString();
        throw new GeneralSecurityException(Rh.C.u(new StringBuilder(q63.length() + 47), "No Key Parser for requested key type ", q63, " available"));
    }

    public final O6 f(M6 m6) {
        S6 s6 = (S6) this.f31555a.get();
        s6.getClass();
        R6 r6 = new R6(m6.getClass(), L6.class);
        HashMap hashMap = s6.f32004a;
        if (hashMap.containsKey(r6)) {
            return ((C2488m6) hashMap.get(r6)).f32514b.h(m6);
        }
        String r62 = r6.toString();
        throw new GeneralSecurityException(Rh.C.u(new StringBuilder(r62.length() + 32), "No Key serializer for ", r62, " available"));
    }
}
