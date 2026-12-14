package com.google.android.material.timepicker;

import R1.C0747b;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class c extends C0747b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f31494d;

    public c(ClockFaceView clockFaceView) {
        this.f31494d = clockFaceView;
    }

    @Override // R1.C0747b
    public final void e(View view, S1.f fVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f14924a;
        this.f13131a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f31494d.f31474w.get(intValue - 1));
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, intValue, 1, false, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        fVar.b(S1.c.f14910e);
    }

    @Override // R1.C0747b
    public final boolean h(View view, int i10, Bundle bundle) {
        if (i10 != 16) {
            return super.h(view, i10, bundle);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f31494d;
        view.getHitRect(clockFaceView.f31472t);
        float centerX = clockFaceView.f31472t.centerX();
        float centerY = clockFaceView.f31472t.centerY();
        clockFaceView.f31471s.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
        clockFaceView.f31471s.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
        return true;
    }
}
