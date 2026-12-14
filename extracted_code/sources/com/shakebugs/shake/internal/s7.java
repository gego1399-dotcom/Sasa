package com.shakebugs.shake.internal;

import android.content.Context;
import android.hardware.SensorManager;
import com.google.android.gms.internal.identity.C2111q;

/* loaded from: classes4.dex */
public class s7 {

    /* renamed from: a, reason: collision with root package name */
    private final SensorManager f41094a;

    public s7(Context context) {
        this.f41094a = (SensorManager) context.getSystemService("sensor");
    }

    public r7 a() {
        return new C2111q(4, this);
    }
}
