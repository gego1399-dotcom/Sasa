package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/u1;", "Lcom/fingerprintjs/android/fpjs_pro_internal/cj;", "d", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.u1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2007u1 implements cj {

    /* renamed from: a, reason: collision with root package name */
    public final C2003t1 f28454a;

    /* renamed from: b, reason: collision with root package name */
    public final cd f28455b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28456c;

    public C2007u1(C2003t1 c2003t1, C2003t1 c2003t12, boolean z5) {
        this.f28454a = c2003t1;
        this.f28455b = c2003t12;
        this.f28456c = z5;
    }

    public static byte a(byte b7, byte b8) {
        byte m77constructorimpl = UByte.m77constructorimpl(b7);
        byte m77constructorimpl2 = UByte.m77constructorimpl(b8);
        return UByte.m77constructorimpl((byte) UInt.m78constructorimpl(UInt.m78constructorimpl(m77constructorimpl2 & 255) + UInt.m78constructorimpl(m77constructorimpl & 255)));
    }

    public static int b(byte b7, byte b8) {
        return UByte.m77constructorimpl((byte) UInt.m78constructorimpl(UInt.m78constructorimpl(UByte.m77constructorimpl(b7) & 255) - UInt.m78constructorimpl(UByte.m77constructorimpl(b8) & 255))) & 255;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cj
    public final byte[] component5(byte[] bArr) {
        boolean z5 = this.f28456c;
        if (z5) {
            this.f28454a.getClass();
            try {
                Object[] objArr = {0L, new C1999s1(bArr), 1, null};
                Object e10 = am.e(853678683);
                if (e10 == null) {
                    e10 = am.c((char) (40618 - Process.getGidForName("")), 53 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 222, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
                }
                bArr = (byte[]) component13.a((N14263A23323) ((Method) e10).invoke(null, objArr));
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        if (bArr == null) {
            return new byte[0];
        }
        Oj.d dVar = Oj.e.f11472a;
        byte z6 = (byte) Rj.J.z();
        int z10 = ((byte) Rj.J.z()) % 128;
        int i10 = z10 + 4;
        byte[] bArr2 = new byte[z10 + 11 + bArr.length];
        bArr2[0] = z6;
        bArr2[1] = a(z6, (byte) 3);
        bArr2[2] = a(z6, z5 ? (byte) 10 : (byte) 7);
        bArr2[3] = a(z6, (byte) z10);
        Oj.a aVar = Oj.e.f11473b;
        aVar.getClass();
        byte[] bArr3 = new byte[z10];
        aVar.g().nextBytes(bArr3);
        for (int i11 = 0; i11 < z10; i11++) {
            bArr2[i11 + 4] = bArr3[i11];
        }
        Oj.d dVar2 = Oj.e.f11472a;
        Oj.a aVar2 = Oj.e.f11473b;
        aVar2.getClass();
        byte[] bArr4 = new byte[7];
        aVar2.g().nextBytes(bArr4);
        for (int i12 = 0; i12 < 7; i12++) {
            bArr2[i10 + i12] = bArr4[i12];
        }
        int i13 = z10 + 11;
        int length = bArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            bArr2[i14 + i13] = (byte) (bArr4[i14 % 7] ^ bArr[i14]);
        }
        return bArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
    
        if (r4 == 10) goto L14;
     */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] component9(byte[] r12) {
        /*
            r11 = this;
            r0 = 0
            r1 = r12[r0]
            r2 = 1
            r3 = r12[r2]
            int r3 = b(r3, r1)
            r4 = 2
            r4 = r12[r4]
            int r4 = b(r4, r1)
            r5 = 3
            if (r3 != r5) goto L5b
            r3 = 7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6 = 10
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r7}
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r3 = r3.contains(r7)
            if (r3 != 0) goto L32
            goto L5b
        L32:
            r3 = r12[r5]
            int r1 = b(r3, r1)
            int r3 = r1 + 4
            int r1 = r1 + 11
            byte[] r3 = kotlin.collections.ArraysKt.copyOfRange(r12, r3, r1)
            int r5 = r12.length
            int r5 = r5 - r1
            byte[] r1 = new byte[r5]
            int r7 = r12.length
            int r7 = r7 - r5
            r8 = r0
        L47:
            if (r8 >= r5) goto L58
            int r9 = r7 + r8
            r9 = r12[r9]
            int r10 = r8 % 7
            r10 = r3[r10]
            r9 = r9 ^ r10
            byte r9 = (byte) r9
            r1[r8] = r9
            int r8 = r8 + 1
            goto L47
        L58:
            if (r4 != r6) goto L5d
            goto L5e
        L5b:
            byte[] r1 = new byte[r0]
        L5d:
            r2 = r0
        L5e:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            byte[] r1 = (byte[]) r1
            boolean r12 = r12.booleanValue()
            int r2 = r1.length
            if (r2 != 0) goto L6c
            return r1
        L6c:
            if (r12 != 0) goto L6f
            return r1
        L6f:
            com.fingerprintjs.android.fpjs_pro_internal.cd r12 = r11.f28455b
            com.fingerprintjs.android.fpjs_pro_internal.N14263A23323 r12 = r12.component5(r1)
            byte[] r0 = new byte[r0]
            java.lang.Object r12 = com.fingerprintjs.android.fpjs_pro_internal.component13.vD14832N6715(r12, r0)
            byte[] r12 = (byte[]) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C2007u1.component9(byte[]):byte[]");
    }
}
