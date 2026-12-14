package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1928d extends Lambda implements Function1<Integer, Boolean> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1928d f28014c = new C1928d(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28015d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28016e = 1;

    public C1928d() {
        super(1);
    }

    public final Boolean a(int i10) {
        int i11 = f28016e;
        boolean z5 = true;
        int i12 = (i11 ^ 93) + ((i11 & 93) << 1);
        int i13 = i12 % 128;
        f28015d = i13;
        if (i12 % 2 != 0) {
            throw null;
        }
        if (i10 == 0) {
            f28016e = (i13 + 37) % 128;
        } else {
            f28016e = ((i13 ^ 49) + ((i13 & 49) << 1)) % 128;
            z5 = false;
        }
        Boolean valueOf = Boolean.valueOf(z5);
        int i14 = f28016e + 27;
        f28015d = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 48 / 0;
        }
        return valueOf;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(Integer num) {
        int i10 = f28016e + 61;
        f28015d = i10 % 128;
        int i11 = i10 % 2;
        Boolean a2 = a(num.intValue());
        if (i11 != 0) {
            int i12 = 79 / 0;
        }
        f28016e = (f28015d + 7) % 128;
        return a2;
    }
}
