package com.shakebugs.shake.internal;

import android.graphics.Color;

/* renamed from: com.shakebugs.shake.internal.o0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2773o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2773o0 f40882a = new C2773o0();

    private C2773o0() {
    }

    public static /* synthetic */ int a(C2773o0 c2773o0, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 100;
        }
        return c2773o0.a(i10, i11);
    }

    public final int a(int i10, int i11) {
        return Color.argb(i11, Color.red(i10), Color.green(i10), Color.blue(i10));
    }
}
