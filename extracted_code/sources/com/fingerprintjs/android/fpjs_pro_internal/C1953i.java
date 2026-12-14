package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1953i extends Lambda implements Function1<String, Boolean> {

    /* renamed from: c, reason: collision with root package name */
    public static final C1953i f28210c = new C1953i(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f28211d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28212e = 1;

    static {
        if (((1 & 33) + (1 | 33)) % 2 != 0) {
            throw null;
        }
    }

    public C1953i() {
        super(1);
    }

    public final Boolean a(String str) {
        boolean z5;
        int i10 = f28212e + 25;
        f28211d = i10 % 128;
        if (i10 % 2 != 0) {
            str.length();
            throw null;
        }
        if (str.length() == 0) {
            int i11 = f28212e;
            f28211d = ((i11 & 83) + (i11 | 83)) % 128;
            z5 = true;
        } else {
            f28212e = (f28211d + 107) % 128;
            z5 = false;
        }
        Boolean valueOf = Boolean.valueOf(z5);
        int i12 = f28212e + 103;
        f28211d = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 53 / 0;
        }
        return valueOf;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(String str) {
        f28211d = (f28212e + 29) % 128;
        Boolean a2 = a(str);
        int i10 = f28212e;
        int i11 = ((i10 | 3) << 1) - (i10 ^ 3);
        f28211d = i11 % 128;
        if (i11 % 2 == 0) {
            return a2;
        }
        throw null;
    }
}
