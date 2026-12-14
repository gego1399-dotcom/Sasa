package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/B1;", "", "c", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class B1 {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: collision with root package name */
    public static final B1 f26979d = new B1(CollectionsKt.emptyList(), CollectionsKt.emptyList());

    /* renamed from: e, reason: collision with root package name */
    public static int f26980e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f26981f = 1;

    /* renamed from: a, reason: collision with root package name */
    public final List f26982a;

    /* renamed from: b, reason: collision with root package name */
    public final List f26983b;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/B1$a;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.B1$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static int f26984a = 0;

        /* renamed from: b, reason: collision with root package name */
        public static int f26985b = 1;

        /* renamed from: c, reason: collision with root package name */
        public static int f26986c;

        /* renamed from: d, reason: collision with root package name */
        public static int f26987d;

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static B1 a() {
            f26984a = (f26985b + 125) % 128;
            int i10 = B1.f26980e;
            int i11 = (((i10 | 31) << 1) - (i10 ^ 31)) % 128;
            B1.f26981f = i11;
            B1 b12 = B1.f26979d;
            B1.f26980e = (((i11 | 89) << 1) - (i11 ^ 89)) % 128;
            f26985b = (f26984a + 71) % 128;
            return b12;
        }

        public static int b() {
            int i10 = f26986c;
            int i11 = i10 % 6030806;
            f26986c = i10 + 1;
            if (i11 != 0) {
                return f26987d;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f26987d = elapsedCpuTime;
            return elapsedCpuTime;
        }
    }

    public B1(List list, List list2) {
        this.f26982a = list;
        this.f26983b = list2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d9, code lost:
    
        if (r7 == r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ec, code lost:
    
        if ((r6 instanceof com.fingerprintjs.android.fpjs_pro_internal.B1) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ee, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.B1.f26981f = ((r11 ^ 53) + ((r11 & 53) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00fa, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fb, code lost:
    
        r6 = (com.fingerprintjs.android.fpjs_pro_internal.B1) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0105, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.f26982a, r6.f26982a) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0107, code lost:
    
        r6 = com.fingerprintjs.android.fpjs_pro_internal.B1.f26980e;
        r7 = (r6 ^ 115) + ((r6 & 115) << 1);
        com.fingerprintjs.android.fpjs_pro_internal.B1.f26981f = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0114, code lost:
    
        if ((r7 % 2) != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0118, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x011b, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0124, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.f26983b, r6.f26983b) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0128, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x012b, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00de, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.B1.f26981f = ((r11 & 23) + (r11 | 23)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e9, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00dc, code lost:
    
        if (r7 == r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object a(java.lang.Object[] r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.B1.a(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        int pivotYN16904 = C1969l0.setPivotYN16904();
        int pivotYN169042 = C1969l0.setPivotYN16904();
        return ((Boolean) a(new Object[]{this, obj}, C1969l0.setPivotYN16904(), pivotYN16904, -838499272, 838499273, C1969l0.setPivotYN16904(), pivotYN169042)).booleanValue();
    }

    public final int hashCode() {
        int i10;
        int i11 = f26980e;
        int i12 = ((i11 | 67) << 1) - (i11 ^ 67);
        f26981f = i12 % 128;
        int i13 = i12 % 2;
        List list = this.f26983b;
        List list2 = this.f26982a;
        if (i13 == 0) {
            i10 = (list2.hashCode() / 107) - list.hashCode();
        } else {
            int hashCode = list2.hashCode() * 31;
            int i14 = -(-list.hashCode());
            i10 = ((hashCode | i14) << 1) - (i14 ^ hashCode);
        }
        int i15 = f26981f;
        int i16 = ((i15 | 11) << 1) - (i15 ^ 11);
        f26980e = i16 % 128;
        if (i16 % 2 == 0) {
            return i10;
        }
        throw null;
    }

    public final String toString() {
        int i10 = f26981f + 49;
        f26980e = i10 % 128;
        int i11 = i10 % 2;
        List list = this.f26983b;
        List list2 = this.f26982a;
        if (i11 == 0) {
            return "CpuInfo(commonInfo=" + list2 + ", perProcessorInfo=" + list + ")";
        }
        StringBuilder sb2 = new StringBuilder("CpuInfo(commonInfo=");
        sb2.append(list2);
        sb2.append(", perProcessorInfo=");
        sb2.append(list);
        sb2.append(")");
        throw null;
    }
}
