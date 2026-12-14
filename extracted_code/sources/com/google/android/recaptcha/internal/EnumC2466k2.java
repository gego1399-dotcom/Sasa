package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.k2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public enum EnumC2466k2 implements V {
    JS_CODE_UNSPECIFIED(0),
    JS_CODE_SUCCESS(1),
    JS_NETWORK_ERROR(2),
    JS_INTERNAL_ERROR(3),
    JS_INVALID_SITE_KEY(4),
    JS_INVALID_SITE_KEY_TYPE(5),
    JS_3P_APP_PACKAGE_NAME_NOT_ALLOWED(6),
    JS_INVALID_ACTION(7),
    JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED(8),
    JS_PROGRAM_ERROR(9),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f32472a;

    EnumC2466k2(int i10) {
        this.f32472a = i10;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f32472a);
    }
}
