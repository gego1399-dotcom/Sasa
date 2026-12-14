package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.interfaces.ECPublicKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class m8 implements Y5 {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f32515g = new byte[0];

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f32516h = {0};

    /* renamed from: i, reason: collision with root package name */
    public static final Ve.a f32517i;

    /* renamed from: j, reason: collision with root package name */
    public static final Ve.a f32518j;

    /* renamed from: k, reason: collision with root package name */
    public static final Ve.a f32519k;

    /* renamed from: a, reason: collision with root package name */
    public final ECPublicKey f32520a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32521b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC2463k f32522c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f32523d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f32524e;

    /* renamed from: f, reason: collision with root package name */
    public final Provider f32525f;

    static {
        boolean z5 = false;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        U5 u52 = U5.f32074q;
        EnumC2499o enumC2499o = EnumC2499o.f32556a;
        hashMap.put(enumC2499o, u52);
        hashMap2.put(u52, enumC2499o);
        U5 u53 = U5.f32075r;
        EnumC2499o enumC2499o2 = EnumC2499o.f32557b;
        hashMap.put(enumC2499o2, u53);
        hashMap2.put(u53, enumC2499o2);
        U5 u54 = U5.f32076s;
        EnumC2499o enumC2499o3 = EnumC2499o.f32558c;
        hashMap.put(enumC2499o3, u54);
        hashMap2.put(u54, enumC2499o3);
        int i10 = 29;
        f32517i = new Ve.a(i10, Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2), z5);
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        U5 u55 = U5.f32077t;
        EnumC2463k enumC2463k = EnumC2463k.f32457a;
        hashMap3.put(enumC2463k, u55);
        hashMap4.put(u55, enumC2463k);
        U5 u56 = U5.u;
        EnumC2463k enumC2463k2 = EnumC2463k.f32458b;
        hashMap3.put(enumC2463k2, u56);
        hashMap4.put(u56, enumC2463k2);
        f32518j = new Ve.a(i10, Collections.unmodifiableMap(hashMap3), Collections.unmodifiableMap(hashMap4), z5);
        HashMap hashMap5 = new HashMap();
        HashMap hashMap6 = new HashMap();
        F7 f72 = F7.f31662c;
        EnumC2445i enumC2445i = EnumC2445i.f32372a;
        hashMap5.put(enumC2445i, f72);
        hashMap6.put(f72, enumC2445i);
        F7 f73 = F7.f31663d;
        EnumC2445i enumC2445i2 = EnumC2445i.f32373b;
        hashMap5.put(enumC2445i2, f73);
        hashMap6.put(f73, enumC2445i2);
        F7 f74 = F7.f31664e;
        EnumC2445i enumC2445i3 = EnumC2445i.f32374c;
        hashMap5.put(enumC2445i3, f74);
        hashMap6.put(f74, enumC2445i3);
        f32519k = new Ve.a(i10, Collections.unmodifiableMap(hashMap5), Collections.unmodifiableMap(hashMap6), z5);
    }

    public m8(ECPublicKey eCPublicKey, EnumC2499o enumC2499o, EnumC2463k enumC2463k, byte[] bArr, byte[] bArr2, Provider provider) {
        if (!AbstractC2550t6.l(2)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        M6.e(enumC2499o);
        this.f32521b = enumC2499o.toString().concat("withECDSA");
        this.f32520a = eCPublicKey;
        this.f32522c = enumC2463k;
        this.f32523d = bArr;
        this.f32524e = bArr2;
        this.f32525f = provider;
    }

    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f32523d;
        int length = bArr3.length;
        if (length == 0) {
            b(bArr, bArr2);
        } else {
            if (!U6.b(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            b(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(byte[] r18, byte[] r19) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.m8.b(byte[], byte[]):void");
    }
}
