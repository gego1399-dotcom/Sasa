package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.x0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C2018x0 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28524d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28525e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2022y0 f28526c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2018x0(C2022y0 c2022y0) {
        super(0);
        this.f28526c = c2022y0;
    }

    public final String b() {
        int i10 = f28525e;
        f28524d = ((i10 & 103) + (i10 | 103)) % 128;
        int i11 = (C2022y0.f28536b + 71) % 128;
        bh bhVar = this.f28526c.f28537a;
        C2022y0.f28536b = (i11 + 95) % 128;
        if (!C1925c1.a()) {
            throw new C1920b1(null, null, 3, null);
        }
        String D8871 = bhVar.D8871();
        Intrinsics.checkNotNull(D8871);
        f28525e = (f28524d + 97) % 128;
        return D8871;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        String b7;
        int i10 = f28524d + 19;
        f28525e = i10 % 128;
        if (i10 % 2 == 0) {
            b7 = b();
            int i11 = 16 / 0;
        } else {
            b7 = b();
        }
        f28524d = (f28525e + 29) % 128;
        return b7;
    }
}
