package com.shakebugs.shake.internal;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.h6;

/* loaded from: classes4.dex */
public final class X implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public long f40253a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h6 f40254b;

    public X(h6 h6Var) {
        this.f40254b = h6Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams layoutParams2;
        h6.h hVar;
        WindowManager.LayoutParams layoutParams3;
        int i10;
        WindowManager.LayoutParams layoutParams4;
        int i11;
        h6.h hVar2;
        float f6;
        float f10;
        int action = motionEvent.getAction();
        h6 h6Var = this.f40254b;
        if (action == 0) {
            view.setPressed(true);
            this.f40253a = System.currentTimeMillis();
            layoutParams = h6Var.f40613q;
            h6Var.f40604f = layoutParams.x - motionEvent.getRawX();
            layoutParams2 = h6Var.f40613q;
            h6Var.f40605g = layoutParams2.y - (motionEvent.getRawY() * (-1.0f));
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            if (this.f40253a != -1 && System.currentTimeMillis() - this.f40253a > 200) {
                float rawX = motionEvent.getRawX();
                f6 = h6Var.f40604f;
                int i12 = (int) (f6 + rawX);
                float rawY = motionEvent.getRawY() * (-1.0f);
                f10 = h6Var.f40605g;
                h6Var.a(i12, (int) (f10 + rawY));
                h6Var.a(true);
            }
            return true;
        }
        if (this.f40253a != -1 && System.currentTimeMillis() - this.f40253a < 200) {
            return false;
        }
        hVar = h6Var.f40614r;
        if (hVar != null) {
            layoutParams3 = h6Var.f40613q;
            float f11 = layoutParams3.x;
            i10 = h6Var.f40600b;
            float f12 = f11 / i10;
            layoutParams4 = h6Var.f40613q;
            float f13 = layoutParams4.y;
            i11 = h6Var.f40601c;
            float f14 = f13 / i11;
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            float f15 = BitmapDescriptorFactory.HUE_RED;
            if (f12 < BitmapDescriptorFactory.HUE_RED) {
                f12 = 0.0f;
            }
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            if (f14 >= BitmapDescriptorFactory.HUE_RED) {
                f15 = f14;
            }
            hVar2 = h6Var.f40614r;
            hVar2.a(f12, f15);
        }
        h6Var.a(false);
        view.setPressed(false);
        this.f40253a = -1L;
        return true;
    }
}
