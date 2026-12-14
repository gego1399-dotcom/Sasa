package com.shakebugs.shake.internal;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo;
import com.shakebugs.shake.internal.r6;

/* loaded from: classes4.dex */
public final class S1 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r6 f40218a;

    public S1(r6 r6Var) {
        this.f40218a = r6Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f10) {
        DeviceInfo deviceInfo;
        r6.c cVar;
        r6.c cVar2;
        if (motionEvent == null || motionEvent2 == null) {
            StringBuilder sb2 = new StringBuilder("Right edge pan failed because one of motion events is null; e1 is null = ");
            sb2.append(motionEvent == null);
            sb2.append(", e2 is null = ");
            sb2.append(motionEvent2 == null);
            d4.a(sb2.toString());
            return false;
        }
        r6 r6Var = this.f40218a;
        deviceInfo = r6Var.f41028b;
        double parseDouble = Double.parseDouble(deviceInfo.getScreenWidth()) - motionEvent.getRawX();
        float x10 = motionEvent2.getX() - motionEvent.getX();
        if (Math.abs(x10) <= Math.abs(motionEvent2.getY() - motionEvent.getY()) || Math.abs(x10) <= 500.0f || Math.abs(f6) <= 100.0f || parseDouble > 40.0d) {
            return false;
        }
        cVar = r6Var.f41029c;
        if (cVar != null) {
            cVar2 = r6Var.f41029c;
            cVar2.a();
        }
        return true;
    }
}
