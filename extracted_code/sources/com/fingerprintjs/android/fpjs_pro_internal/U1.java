package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.component2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class U1 extends gF31878 {

    /* renamed from: i, reason: collision with root package name */
    public static int f27805i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static int f27806j = 1;

    /* renamed from: f, reason: collision with root package name */
    public final String f27807f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f27808g;

    /* renamed from: h, reason: collision with root package name */
    public final component2.b f27809h;

    public U1(String str, Map map, component2.b bVar) {
        super(str, map, bVar, null);
        this.f27807f = str;
        this.f27808g = map;
        this.f27809h = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x009d, code lost:
    
        r11 = com.fingerprintjs.android.fpjs_pro_internal.U1.f27805i + 111;
        com.fingerprintjs.android.fpjs_pro_internal.U1.f27806j = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a6, code lost:
    
        if ((r11 % 2) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a8, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009b, code lost:
    
        if (r6.f27808g == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x008e, code lost:
    
        if (r6.f27808g == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00aa, code lost:
    
        r8 = r6.f27808g.hashCode();
        com.fingerprintjs.android.fpjs_pro_internal.U1.f27806j = (com.fingerprintjs.android.fpjs_pro_internal.U1.f27805i + 123) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object d(java.lang.Object[] r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.U1.d(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.gF31878
    public final String a() {
        int i10 = f27806j;
        int i11 = (i10 ^ 61) + ((i10 & 61) << 1);
        f27805i = i11 % 128;
        int i12 = i11 % 2;
        String str = this.f27807f;
        if (i12 != 0) {
            int i13 = 75 / 0;
        }
        return str;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.gF31878
    public final /* synthetic */ component2 c() {
        return (component2) d(new Object[]{this}, bi.a(), bi.a(), -1419173069, bi.a(), 1419173070, bi.a());
    }

    public final boolean equals(Object obj) {
        int i10 = f27805i;
        f27806j = ((i10 ^ 101) + ((i10 & 101) << 1)) % 128;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U1)) {
            int i11 = (((i10 | 101) << 1) - (i10 ^ 101)) % 128;
            f27806j = i11;
            int i12 = ((i11 | 73) << 1) - (i11 ^ 73);
            f27805i = i12 % 128;
            if (i12 % 2 == 0) {
                return false;
            }
            throw null;
        }
        U1 u12 = (U1) obj;
        if (!Intrinsics.areEqual(this.f27807f, u12.f27807f)) {
            int i13 = f27805i + 117;
            f27806j = i13 % 128;
            if (i13 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.f27808g, u12.f27808g)) {
            int i14 = f27806j + 83;
            f27805i = i14 % 128;
            return i14 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.f27809h, u12.f27809h)) {
            int i15 = f27805i;
            int i16 = (i15 ^ 85) + ((i15 & 85) << 1);
            f27806j = i16 % 128;
            return i16 % 2 == 0;
        }
        int i17 = f27806j + 121;
        f27805i = i17 % 128;
        if (i17 % 2 != 0) {
            int i18 = 18 / 0;
        }
        return true;
    }

    public final int hashCode() {
        return ((Integer) d(new Object[]{this}, bi.a(), bi.a(), 756233077, bi.a(), -756233077, bi.a())).intValue();
    }

    public final String toString() {
        return (String) d(new Object[]{this}, bi.a(), bi.a(), 420464181, bi.a(), -420464179, bi.a());
    }
}
