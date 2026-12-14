package com.fingerprintjs.android.fpjs_pro_internal;

import android.app.ActivityManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class S1 extends Lambda implements Function0<Long> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T1 f27781c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S1(T1 t12) {
        super(0);
        this.f27781c = t12;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long invoke() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        int i10 = T1.f27792c;
        T1.f27793d = ((i10 & 33) + (i10 | 33)) % 128;
        ActivityManager activityManager = this.f27781c.f27794a;
        int i11 = i10 + 45;
        T1.f27793d = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 81 / 0;
        }
        Intrinsics.checkNotNull(activityManager);
        activityManager.getMemoryInfo(memoryInfo);
        return Long.valueOf(memoryInfo.totalMem);
    }
}
