package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes3.dex */
public abstract class h8 {
    static {
        int i10 = C2542s7.zza;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() {
        C2595y6 c2595y6 = C2595y6.f32839b;
        c2595y6.b(T7.f32035b);
        c2595y6.a(T7.f32036c);
        c2595y6.b(T7.f32037d);
        c2595y6.a(T7.f32038e);
        int i10 = L7.f31840f;
        if (!AbstractC2550t6.l(i10)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        E6 e62 = l8.f32493a;
        B6 b62 = B6.f31554b;
        b62.c(l8.f32493a);
        b62.d(l8.f32494b);
        b62.a(l8.f32495c);
        b62.b(l8.f32496d);
        b62.a(l8.f32497e);
        b62.b(l8.f32498f);
        C2586x6 c2586x6 = C2586x6.f32814b;
        HashMap hashMap = new HashMap();
        hashMap.put("ECDSA_P256", S7.f32008a);
        hashMap.put("ECDSA_P256_IEEE_P1363", S7.f32011d);
        D3 d32 = new D3(4);
        d32.f31587c = U5.f32074q;
        d32.f31586b = F7.f31662c;
        d32.f31585a = U5.f32077t;
        d32.f31588d = U5.f32081y;
        hashMap.put("ECDSA_P256_RAW", d32.g());
        hashMap.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", S7.f32013f);
        hashMap.put("ECDSA_P384", S7.f32009b);
        hashMap.put("ECDSA_P384_IEEE_P1363", S7.f32012e);
        D3 d33 = new D3(4);
        d33.f31587c = U5.f32076s;
        F7 f72 = F7.f31663d;
        d33.f31586b = f72;
        U5 u52 = U5.u;
        d33.f31585a = u52;
        U5 u53 = U5.f32078v;
        d33.f31588d = u53;
        hashMap.put("ECDSA_P384_SHA512", d33.g());
        D3 d34 = new D3(4);
        d34.f31587c = U5.f32075r;
        d34.f31586b = f72;
        d34.f31585a = u52;
        d34.f31588d = u53;
        hashMap.put("ECDSA_P384_SHA384", d34.g());
        hashMap.put("ECDSA_P521", S7.f32010c);
        hashMap.put("ECDSA_P521_IEEE_P1363", S7.f32014g);
        c2586x6.b(Collections.unmodifiableMap(hashMap));
        c2595y6.a(L7.f31835a);
        c2595y6.a(L7.f31836b);
        C2568v6 c2568v6 = C2568v6.f32703b;
        c2568v6.a(L7.f31839e, H7.class);
        C2452i6 c2452i6 = C2452i6.f32408d;
        c2452i6.a(L7.f31837c, i10, true);
        c2452i6.a(L7.f31838d, i10, false);
        int i11 = a8.f32180f;
        if (!AbstractC2550t6.l(i11)) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        b62.c(AbstractC2382b.f32181a);
        b62.d(AbstractC2382b.f32182b);
        b62.a(AbstractC2382b.f32183c);
        b62.b(AbstractC2382b.f32184d);
        b62.a(AbstractC2382b.f32185e);
        b62.b(AbstractC2382b.f32186f);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("RSA_SSA_PKCS1_3072_SHA256_F4", S7.f32015h);
        BigInteger bigInteger = W7.f32119e;
        U7 u72 = new U7();
        u72.f32090c = V7.f32108b;
        u72.a(3072);
        BigInteger bigInteger2 = W7.f32119e;
        u72.f32089b = bigInteger2;
        U5 u54 = U5.f32057G;
        u72.f32091d = u54;
        hashMap2.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", u72.b());
        hashMap2.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", S7.f32016i);
        hashMap2.put("RSA_SSA_PKCS1_4096_SHA512_F4", S7.f32017j);
        U7 u73 = new U7();
        u73.f32090c = V7.f32110d;
        u73.a(4096);
        u73.f32089b = bigInteger2;
        u73.f32091d = u54;
        hashMap2.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", u73.b());
        c2586x6.b(hashMap2);
        c2595y6.a(a8.f32175a);
        c2595y6.a(a8.f32176b);
        c2568v6.a(a8.f32179e, W7.class);
        c2452i6.a(a8.f32177c, i11, true);
        c2452i6.a(a8.f32178d, i11, false);
        int i12 = g8.f32356f;
        if (!AbstractC2550t6.l(i12)) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        b62.c(AbstractC2400d.f32234a);
        b62.d(AbstractC2400d.f32235b);
        b62.a(AbstractC2400d.f32236c);
        b62.b(AbstractC2400d.f32237d);
        b62.a(AbstractC2400d.f32238e);
        b62.b(AbstractC2400d.f32239f);
        HashMap hashMap3 = new HashMap();
        BigInteger bigInteger3 = d8.f32255g;
        b8 b8Var = new b8();
        c8 c8Var = c8.f32230b;
        b8Var.f32205c = c8Var;
        b8Var.f32206d = c8Var;
        b8Var.b(32);
        b8Var.a(3072);
        BigInteger bigInteger4 = d8.f32255g;
        b8Var.f32204b = bigInteger4;
        U5 u55 = U5.f32058H;
        b8Var.f32208f = u55;
        hashMap3.put("RSA_SSA_PSS_3072_SHA256_F4", b8Var.c());
        b8 b8Var2 = new b8();
        b8Var2.f32205c = c8Var;
        b8Var2.f32206d = c8Var;
        b8Var2.b(32);
        b8Var2.a(3072);
        b8Var2.f32204b = bigInteger4;
        U5 u56 = U5.f32061K;
        b8Var2.f32208f = u56;
        hashMap3.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", b8Var2.c());
        hashMap3.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", S7.f32018k);
        b8 b8Var3 = new b8();
        c8 c8Var2 = c8.f32232d;
        b8Var3.f32205c = c8Var2;
        b8Var3.f32206d = c8Var2;
        b8Var3.b(64);
        b8Var3.a(4096);
        b8Var3.f32204b = bigInteger4;
        b8Var3.f32208f = u55;
        hashMap3.put("RSA_SSA_PSS_4096_SHA512_F4", b8Var3.c());
        b8 b8Var4 = new b8();
        b8Var4.f32205c = c8Var2;
        b8Var4.f32206d = c8Var2;
        b8Var4.b(64);
        b8Var4.a(4096);
        b8Var4.f32204b = bigInteger4;
        b8Var4.f32208f = u56;
        hashMap3.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", b8Var4.c());
        hashMap3.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", S7.f32019l);
        c2586x6.b(Collections.unmodifiableMap(hashMap3));
        c2595y6.a(g8.f32351a);
        c2595y6.a(g8.f32352b);
        c2568v6.a(g8.f32355e, d8.class);
        c2452i6.a(g8.f32353c, i12, true);
        c2452i6.a(g8.f32354d, i12, false);
        if (AbstractC2389b6.a()) {
            return;
        }
        H6 h6 = P7.f31918a;
        if (!AbstractC2550t6.l(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        b62.c(n8.f32550a);
        b62.d(n8.f32551b);
        b62.a(n8.f32552c);
        b62.b(n8.f32553d);
        b62.a(n8.f32554e);
        b62.b(n8.f32555f);
        HashMap hashMap4 = new HashMap();
        hashMap4.put("ED25519", new M7(U5.f32082z));
        U5 u57 = U5.f32053C;
        hashMap4.put("ED25519_RAW", new M7(u57));
        hashMap4.put("ED25519WithRawOutput", new M7(u57));
        c2586x6.b(Collections.unmodifiableMap(hashMap4));
        c2568v6.a(P7.f31923f, M7.class);
        C2577w6 c2577w6 = C2577w6.f32722b;
        O7 o72 = P7.f31922e;
        O7 o73 = (O7) c2577w6.f32723a.putIfAbsent(M7.class, o72);
        if (o73 != null && !o73.equals(o72)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
        c2595y6.a(P7.f31918a);
        c2595y6.a(P7.f31919b);
        C2506o6 c2506o6 = P7.f31920c;
        synchronized (c2452i6) {
            c2452i6.a(c2506o6, 1, true);
        }
        C2515p6 c2515p6 = P7.f31921d;
        synchronized (c2452i6) {
            c2452i6.a(c2515p6, 1, false);
        }
    }
}
