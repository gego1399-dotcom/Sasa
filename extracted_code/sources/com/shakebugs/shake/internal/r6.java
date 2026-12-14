package com.shakebugs.shake.internal;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo;

/* loaded from: classes4.dex */
public class r6 implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private final GestureDetector f41027a;

    /* renamed from: b, reason: collision with root package name */
    private final DeviceInfo f41028b;

    /* renamed from: c, reason: collision with root package name */
    private c f41029c;

    public interface c {
        void a();
    }

    public r6(Context context) {
        this.f41027a = new GestureDetector(context, new S1(this));
        this.f41028b = new DeviceInfo(context);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f41027a.onTouchEvent(motionEvent);
    }

    public void a(c cVar) {
        this.f41029c = cVar;
    }
}
