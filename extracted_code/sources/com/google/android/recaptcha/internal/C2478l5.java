package com.google.android.recaptcha.internal;

import com.huawei.hms.framework.common.ContainerUtils;

/* renamed from: com.google.android.recaptcha.internal.l5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2478l5 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f32490a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f32491b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f32492c;

    public C2478l5(Object obj, Object obj2, Object obj3) {
        this.f32490a = obj;
        this.f32491b = obj2;
        this.f32492c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f32490a;
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(this.f32491b);
        String valueOf3 = String.valueOf(obj);
        String valueOf4 = String.valueOf(this.f32492c);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        StringBuilder sb2 = new StringBuilder(length + 33 + length2 + 5 + valueOf3.length() + 1 + valueOf4.length());
        A.B.z(sb2, "Multiple entries with same key: ", valueOf, ContainerUtils.KEY_VALUE_DELIMITER, valueOf2);
        return new IllegalArgumentException(A.B.r(sb2, " and ", valueOf3, ContainerUtils.KEY_VALUE_DELIMITER, valueOf4));
    }
}
