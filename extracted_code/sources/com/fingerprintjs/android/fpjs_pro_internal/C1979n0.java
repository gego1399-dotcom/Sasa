package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1979n0 extends Lambda implements Function0<Integer> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1979n0 f28307c = new C1979n0(0);

    static {
        if ((1 + 41) % 2 != 0) {
            int i10 = 25 / 0;
        }
    }

    public C1979n0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Integer invoke() {
        Runtime runtime = Runtime.getRuntime();
        Intrinsics.checkNotNull(runtime);
        return Integer.valueOf(runtime.availableProcessors());
    }
}
