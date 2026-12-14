package io.flutter.plugin.platform;

import android.content.Context;
import android.view.MotionEvent;

/* loaded from: classes4.dex */
public final class d extends Hh.n {

    /* renamed from: h, reason: collision with root package name */
    public final C3775a f47421h;

    public d(Context context, int i10, int i11, C3775a c3775a) {
        super(context, i10, i11, 2);
        this.f47421h = c3775a;
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C3775a c3775a = this.f47421h;
        if (c3775a != null) {
            io.flutter.view.f fVar = c3775a.f47413a;
            if (fVar == null ? false : fVar.f(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
