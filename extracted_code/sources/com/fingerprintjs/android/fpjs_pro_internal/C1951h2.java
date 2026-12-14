package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bÁ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/h2;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.h2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1951h2 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1951h2 f28186a = new C1951h2();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28187b = P28427.C1875v.f27708e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f28188c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28189d = 1;

    static {
        if (99 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r5 >= r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d = (com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c + 87) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        r6 = r8[r5];
        kotlin.jvm.internal.Intrinsics.checkNotNull(r6);
        r6 = r6.getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r6);
        r9.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
    
        r5 = r5 + 1;
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d = (com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c + 95) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        r0 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r9, 10);
        r8 = new java.util.ArrayList(r0);
        r9 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (r9.hasNext() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d;
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c = (((r0 | 1) << 1) - (r0 ^ 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
    
        r0 = (byte[]) r9.next();
        r8.add(kotlin.collections.CollectionsKt.listOf(java.nio.ByteBuffer.allocate(4).order(java.nio.ByteOrder.LITTLE_ENDIAN).putInt(r0.length).array(), r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c = (com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d + 29) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b5, code lost:
    
        r8 = kotlin.collections.CollectionsKt.M(r8);
        r9 = r8.iterator();
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
    
        if (r9.hasNext() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
    
        r5 = com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c + 45;
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cd, code lost:
    
        if ((r5 % 2) != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d8, code lost:
    
        r0 = r0 + ((byte[]) r9.next()).length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cf, code lost:
    
        r0 = r0 * ((byte[]) r9.next()).length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        r9 = java.nio.ByteBuffer.allocate(r0);
        r8 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c;
        r5 = (r0 & 15) + (r0 | 15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f0, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f8, code lost:
    
        if (r8.hasNext() == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fa, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d;
        r5 = (r0 ^ 77) + ((r0 & 77) << 1);
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0108, code lost:
    
        if ((r5 % 2) == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010a, code lost:
    
        r9.put((byte[]) r8.next());
        r0 = 88 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0120, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c;
        r5 = ((r0 | 31) << 1) - (r0 ^ 31);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0117, code lost:
    
        r9.put((byte[]) r8.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012a, code lost:
    
        r8 = android.util.Base64.encodeToString(r9.array(), 2);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r8);
        r8 = kotlin.Result.m66constructorimpl(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        if (r9.n == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        r8 = new com.fingerprintjs.android.fpjs_pro_internal.U1(r3, null, com.fingerprintjs.android.fpjs_pro_internal.component2.b.C0001b.f28002f);
        r9 = com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28188c;
        com.fingerprintjs.android.fpjs_pro_internal.C1951h2.f28189d = ((r9 ^ 91) + ((r9 & 91) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0064, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013a, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r8 = kotlin.Result.m66constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x001a, code lost:
    
        if (r9.n == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0030, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        r9 = kotlin.Result.INSTANCE;
        r8 = r8.f27990a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r8);
        r9 = new java.util.ArrayList(r8.length);
        r0 = r8.length;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fingerprintjs.android.fpjs_pro_internal.gF31878 a(com.fingerprintjs.android.fpjs_pro_internal.ca r8, com.fingerprintjs.android.fpjs_pro_internal.C1932d3 r9) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1951h2.a(com.fingerprintjs.android.fpjs_pro_internal.ca, com.fingerprintjs.android.fpjs_pro_internal.d3):com.fingerprintjs.android.fpjs_pro_internal.gF31878");
    }
}
