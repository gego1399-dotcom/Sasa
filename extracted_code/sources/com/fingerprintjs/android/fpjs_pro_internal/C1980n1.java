package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Intent;
import android.content.IntentFilter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.n1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1980n1 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28308d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28309e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1984o1 f28310c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1980n1(C1984o1 c1984o1) {
        super(0);
        this.f28310c = c1984o1;
    }

    public final String b() {
        Intent registerReceiver = C1984o1.d(this.f28310c).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Intrinsics.checkNotNull(registerReceiver);
        int intExtra = registerReceiver.getIntExtra("health", -1);
        if (intExtra == -1) {
            int i10 = f28309e;
            f28308d = ((i10 & 91) + (i10 | 91)) % 128;
            return "";
        }
        int i11 = f28309e;
        int i12 = ((i11 | 13) << 1) - (i11 ^ 13);
        f28308d = i12 % 128;
        if (i12 % 2 == 0) {
            return C1984o1.a(intExtra);
        }
        C1984o1.a(intExtra);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f28309e;
        int i11 = ((i10 | 25) << 1) - (i10 ^ 25);
        f28308d = i11 % 128;
        if (i11 % 2 != 0) {
            b();
            throw null;
        }
        String b7 = b();
        int i12 = f28308d;
        int i13 = ((i12 | 53) << 1) - (i12 ^ 53);
        f28309e = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 99 / 0;
        }
        return b7;
    }
}
