package com.shakebugs.shake.internal;

import android.view.MotionEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;

/* loaded from: classes4.dex */
public final class C extends ka {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ba f40050a;

    public C(ba baVar) {
        this.f40050a = baVar;
    }

    @Override // com.shakebugs.shake.internal.ka
    public final void a() {
        InterfaceC2803w1 interfaceC2803w1;
        ba baVar = this.f40050a;
        interfaceC2803w1 = baVar.f40353d;
        if (interfaceC2803w1.k()) {
            TouchEvent touchEvent = new TouchEvent();
            touchEvent.setTouchType("Pan");
            touchEvent.setClassName("");
            touchEvent.setProperty("");
            touchEvent.setPropertyType(TouchEvent.PropertyType.NONE);
            touchEvent.setTimestamp(C2762l1.a());
            baVar.a(touchEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        InterfaceC2803w1 interfaceC2803w1;
        ba baVar = this.f40050a;
        interfaceC2803w1 = baVar.f40353d;
        if (interfaceC2803w1.k()) {
            baVar.a(motionEvent, "LongPress");
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        InterfaceC2803w1 interfaceC2803w1;
        ba baVar = this.f40050a;
        interfaceC2803w1 = baVar.f40353d;
        if (!interfaceC2803w1.k()) {
            return false;
        }
        baVar.a(motionEvent, "Tap");
        return true;
    }
}
