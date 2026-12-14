package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "setPivotYN16904", "()V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class H3 extends Lambda implements Function0<Unit> {

    /* renamed from: f, reason: collision with root package name */
    public static int f27176f;

    /* renamed from: g, reason: collision with root package name */
    public static int f27177g;

    /* renamed from: h, reason: collision with root package name */
    public static int f27178h;

    /* renamed from: i, reason: collision with root package name */
    public static int f27179i;

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f27180j = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N14263A23323 f27181c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N2 f27182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M3 f27183e;

    static {
        b();
        f27178h = 0;
        f27179i = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H3(N14263A23323 n14263a23323, N2 n22, M3 m32) {
        super(0);
        this.f27181c = n14263a23323;
        this.f27182d = n22;
        this.f27183e = m32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0235  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x043e -> B:61:0x0445). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(java.lang.Object[] r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 1511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.H3.a(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    public static void b() {
        f27180j = new byte[]{99, 108, -85, -94, -18, -4, 57, -62, -9, -11, 1, -4, -19, -4, -8, 3, -11, -12, 4, -15, 63, -57, -19, 4, -20, -3, 0, -1, 48, -62, -16, 0, -15, 14, -23, -8, -3, 59, -38, -39, -11, 45, -59, 15, -14, -9, 5, -7, -16, 1, 8, -24, -17, 6, -13, -12, -5, 25, 14};
    }

    public static int component9() {
        int i10 = f27176f;
        int i11 = i10 % 7374943;
        f27176f = i10 + 1;
        if (i11 != 0) {
            return f27177g;
        }
        int a2 = Rh.C.a(1460360908);
        f27177g = a2;
        return a2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int a2 = com.fingerprintjs.android.fpjs_pro.i.a();
        int a10 = com.fingerprintjs.android.fpjs_pro.i.a();
        return a(new Object[]{this}, com.fingerprintjs.android.fpjs_pro.i.a(), -1982864750, a2, 1982864751, com.fingerprintjs.android.fpjs_pro.i.a(), a10);
    }
}
