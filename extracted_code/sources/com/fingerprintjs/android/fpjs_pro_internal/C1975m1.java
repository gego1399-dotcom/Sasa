package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.m1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1975m1 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28285d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28286e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1984o1 f28287c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1975m1(C1984o1 c1984o1) {
        super(0);
        this.f28287c = c1984o1;
    }

    public final String b() {
        int i10 = f28286e;
        f28285d = ((i10 & 41) + (i10 | 41)) % 128;
        String valueOf = String.valueOf(((Double) Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", null).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(C1984o1.d(this.f28287c)), null)).doubleValue());
        int i11 = f28285d;
        int i12 = (i11 & 35) + (i11 | 35);
        f28286e = i12 % 128;
        if (i12 % 2 != 0) {
            return valueOf;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f28286e;
        f28285d = ((i10 & 59) + (i10 | 59)) % 128;
        String b7 = b();
        int i11 = f28286e;
        int i12 = (i11 & 7) + (i11 | 7);
        f28285d = i12 % 128;
        if (i12 % 2 == 0) {
            return b7;
        }
        throw null;
    }
}
