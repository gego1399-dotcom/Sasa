package com.google.android.recaptcha.internal;

import android.app.Application;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class D3 {

    /* renamed from: a, reason: collision with root package name */
    public Object f31585a;

    /* renamed from: b, reason: collision with root package name */
    public Object f31586b;

    /* renamed from: c, reason: collision with root package name */
    public Object f31587c;

    /* renamed from: d, reason: collision with root package name */
    public Object f31588d;

    public D3(int i10) {
        switch (i10) {
            case 3:
                this.f31585a = new HashMap();
                this.f31586b = new HashMap();
                this.f31587c = new HashMap();
                this.f31588d = new HashMap();
                break;
            case 4:
                this.f31585a = null;
                this.f31586b = null;
                this.f31587c = null;
                this.f31588d = U5.f32081y;
                break;
            default:
                this.f31585a = "https://www.recaptcha.net/recaptcha/api3".concat("/mri");
                this.f31586b = "https://www.recaptcha.net/recaptcha/api3".concat("/mlg");
                this.f31587c = "https://www.recaptcha.net/recaptcha/api3".concat("/mrr");
                this.f31588d = "https://www.recaptcha.net/recaptcha/api3".concat("/mrs");
                break;
        }
    }

    public static Object a(D3 d32, String str, long j10, Cj.c cVar, int i10) {
        P p10 = P.f31902h;
        if ((i10 & 4) != 0) {
            p10 = P.f31901g;
        }
        P p11 = p10;
        if ((i10 & 2) != 0) {
            j10 = 10000;
        }
        return dl.J.C(((E3) ((B9.g) d32.f31586b).f1736j).f31632b.f47216a, new V3(d32, p11, str, j10, null), cVar);
    }

    public static final /* synthetic */ C2592y3 c(D3 d32, Exception exc) {
        C2446i0 c2446i0 = (C2446i0) d32.f31587c;
        C2583x3 c2583x3 = C2583x3.f32729C0;
        return exc instanceof dl.K0 ? c2446i0.f(exc, new C2592y3(c2583x3, C2583x3.f32762c, exc.getMessage(), 8)) : exc instanceof C2592y3 ? c2446i0.f(exc, (C2592y3) exc) : c2446i0.f(exc, new C2592y3(c2583x3, C2583x3.f32793t, exc.getMessage(), 8));
    }

    public static final /* synthetic */ void h(D3 d32, long j10, String str) {
        if (str.length() == 0) {
            throw new C2592y3(C2583x3.f32731D0, C2583x3.f32767f, (String) null, 12);
        }
        if (j10 < 5000) {
            throw new C2592y3(C2583x3.f32743J0, C2583x3.n, (String) null, 12);
        }
        if (F1.b.c((Application) d32.f31585a, "android.permission.INTERNET") != 0) {
            throw new C2592y3(C2583x3.f32729C0, C2583x3.f32804z, (String) null, 12);
        }
    }

    public void b(C2488m6 c2488m6) {
        R6 r6 = new R6(c2488m6.f32513a, L6.class);
        HashMap hashMap = (HashMap) this.f31585a;
        if (!hashMap.containsKey(r6)) {
            hashMap.put(r6, c2488m6);
            return;
        }
        C2488m6 c2488m62 = (C2488m6) hashMap.get(r6);
        if (!c2488m62.equals(c2488m6) || !c2488m6.equals(c2488m62)) {
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(r6.toString()));
        }
    }

    public void d(C2470k6 c2470k6) {
        c2470k6.getClass();
        Q6 q62 = new Q6(L6.class, c2470k6.f32477a);
        HashMap hashMap = (HashMap) this.f31586b;
        if (!hashMap.containsKey(q62)) {
            hashMap.put(q62, c2470k6);
            return;
        }
        C2470k6 c2470k62 = (C2470k6) hashMap.get(q62);
        if (!c2470k62.equals(c2470k6) || !c2470k6.equals(c2470k62)) {
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(q62.toString()));
        }
    }

    public void e(E6 e62) {
        R6 r6 = new R6(e62.f31640a, M6.class);
        HashMap hashMap = (HashMap) this.f31587c;
        if (!hashMap.containsKey(r6)) {
            hashMap.put(r6, e62);
            return;
        }
        E6 e63 = (E6) hashMap.get(r6);
        if (!e63.equals(e62) || !e62.equals(e63)) {
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(r6.toString()));
        }
    }

    public void f(D6 d62) {
        d62.getClass();
        Q6 q62 = new Q6(M6.class, d62.f31593a);
        HashMap hashMap = (HashMap) this.f31588d;
        if (!hashMap.containsKey(q62)) {
            hashMap.put(q62, d62);
            return;
        }
        D6 d63 = (D6) hashMap.get(q62);
        if (!d63.equals(d62) || !d62.equals(d63)) {
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(q62.toString()));
        }
    }

    public H7 g() {
        U5 u52 = U5.f32076s;
        U5 u53 = (U5) this.f31585a;
        if (u53 == null) {
            throw new GeneralSecurityException("signature encoding is not set");
        }
        F7 f72 = (F7) this.f31586b;
        if (f72 == null) {
            throw new GeneralSecurityException("EC curve type is not set");
        }
        U5 u54 = (U5) this.f31587c;
        if (u54 == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        U5 u55 = (U5) this.f31588d;
        if (f72 == F7.f31662c && u54 != U5.f32074q) {
            throw new GeneralSecurityException("NIST_P256 requires SHA256");
        }
        if (f72 == F7.f31663d && u54 != U5.f32075r && u54 != u52) {
            throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
        }
        if (f72 != F7.f31664e || u54 == u52) {
            return new H7(u53, f72, u54, u55);
        }
        throw new GeneralSecurityException("NIST_P521 requires SHA512");
    }

    public D3(S6 s6) {
        this.f31585a = new HashMap(s6.f32004a);
        this.f31586b = new HashMap(s6.f32005b);
        this.f31587c = new HashMap(s6.f32006c);
        this.f31588d = new HashMap(s6.f32007d);
    }
}
