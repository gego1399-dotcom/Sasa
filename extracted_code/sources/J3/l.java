package j3;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class l extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, InterfaceC3914c {

    /* renamed from: c, reason: collision with root package name */
    public final j f49830c;

    /* renamed from: e, reason: collision with root package name */
    public final GestureDetector f49832e;

    /* renamed from: a, reason: collision with root package name */
    public final PointF f49828a = new PointF();

    /* renamed from: b, reason: collision with root package name */
    public final PointF f49829b = new PointF();

    /* renamed from: d, reason: collision with root package name */
    public final float f49831d = 25.0f;

    /* renamed from: f, reason: collision with root package name */
    public volatile float f49833f = 3.1415927f;

    public l(Context context, j jVar) {
        this.f49830c = jVar;
        this.f49832e = new GestureDetector(context, this);
    }

    @Override // j3.InterfaceC3914c
    public final void a(float[] fArr, float f6) {
        this.f49833f = -f6;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f49828a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f10) {
        float x10 = (motionEvent2.getX() - this.f49828a.x) / this.f49831d;
        float y6 = motionEvent2.getY();
        PointF pointF = this.f49828a;
        float f11 = (y6 - pointF.y) / this.f49831d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d7 = this.f49833f;
        float cos = (float) Math.cos(d7);
        float sin = (float) Math.sin(d7);
        PointF pointF2 = this.f49829b;
        pointF2.x -= (cos * x10) - (sin * f11);
        float f12 = (cos * f11) + (sin * x10) + pointF2.y;
        pointF2.y = f12;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f12));
        j jVar = this.f49830c;
        PointF pointF3 = this.f49829b;
        synchronized (jVar) {
            float f13 = pointF3.y;
            jVar.f49812g = f13;
            Matrix.setRotateM(jVar.f49810e, 0, -f13, (float) Math.cos(jVar.f49813h), (float) Math.sin(jVar.f49813h), BitmapDescriptorFactory.HUE_RED);
            Matrix.setRotateM(jVar.f49811f, 0, -pointF3.x, BitmapDescriptorFactory.HUE_RED, 1.0f, BitmapDescriptorFactory.HUE_RED);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f49830c.f49816k.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f49832e.onTouchEvent(motionEvent);
    }
}
