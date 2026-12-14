package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.StatFs;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class R1 extends Lambda implements Function0<Long> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T1 f27771c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(T1 t12) {
        super(0);
        this.f27771c = t12;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long invoke() {
        Object[] objArr = {this.f27771c};
        int D8871 = n3.D8871();
        StatFs statFs = (StatFs) T1.a(objArr, n3.D8871(), 1688170046, n3.D8871(), n3.D8871(), -1688170046, D8871);
        Intrinsics.checkNotNull(statFs);
        return Long.valueOf(statFs.getTotalBytes());
    }
}
