package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.input.InputManager;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.l1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1970l1 {

    /* renamed from: b, reason: collision with root package name */
    public static int f28272b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f28273c = 1;

    /* renamed from: a, reason: collision with root package name */
    public final InputManager f28274a;

    public C1970l1(InputManager inputManager) {
        this.f28274a = inputManager;
    }

    public static final /* synthetic */ InputManager a(C1970l1 c1970l1) {
        int i10 = f28272b;
        int i11 = ((i10 | 123) << 1) - (i10 ^ 123);
        f28273c = i11 % 128;
        int i12 = i11 % 2;
        InputManager inputManager = c1970l1.f28274a;
        if (i12 == 0) {
            throw null;
        }
        f28273c = (i10 + 61) % 128;
        return inputManager;
    }
}
