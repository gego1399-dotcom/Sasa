package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "p0", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1938f extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1938f f28050c = new C1938f(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28051d;

    static {
        if (((1 & 51) + (1 | 51)) % 2 != 0) {
            throw null;
        }
    }

    public C1938f() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = f28051d;
        int i11 = ((i10 & 33) + (i10 | 33)) % 128;
        int i12 = (i11 ^ 7) + ((i11 & 7) << 1);
        f28051d = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 78 / 0;
        }
        return obj;
    }
}
