package j3;

import I2.C;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import i3.t;
import io.sentry.android.core.D0;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public final class k extends GLSurfaceView {

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f49817a;

    /* renamed from: b, reason: collision with root package name */
    public final SensorManager f49818b;

    /* renamed from: c, reason: collision with root package name */
    public final Sensor f49819c;

    /* renamed from: d, reason: collision with root package name */
    public final C3915d f49820d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f49821e;

    /* renamed from: f, reason: collision with root package name */
    public final i f49822f;

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f49823g;

    /* renamed from: h, reason: collision with root package name */
    public Surface f49824h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f49825i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f49826j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f49827k;

    public k(Context context) {
        super(context, null);
        this.f49817a = new CopyOnWriteArrayList();
        this.f49821e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f49818b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f49819c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f49822f = iVar;
        j jVar = new j(this, iVar);
        View.OnTouchListener lVar = new l(context, jVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f49820d = new C3915d(windowManager.getDefaultDisplay(), lVar, jVar);
        this.f49825i = true;
        setEGLContextClientVersion(2);
        setRenderer(jVar);
        setOnTouchListener(lVar);
    }

    public final void a(C c2) {
        this.f49817a.add(c2);
    }

    public final void b(C c2) {
        this.f49817a.remove(c2);
    }

    public final void c() {
        boolean z5 = this.f49825i && this.f49826j;
        Sensor sensor = this.f49819c;
        if (sensor == null || z5 == this.f49827k) {
            return;
        }
        C3915d c3915d = this.f49820d;
        SensorManager sensorManager = this.f49818b;
        if (z5) {
            sensorManager.registerListener(c3915d, sensor, 0);
        } else {
            sensorManager.unregisterListener(c3915d);
        }
        this.f49827k = z5;
    }

    public InterfaceC3912a getCameraMotionListener() {
        return this.f49822f;
    }

    public t getVideoFrameMetadataListener() {
        return this.f49822f;
    }

    public Surface getVideoSurface() {
        return this.f49824h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f49821e.post(new D0(6, this));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f49826j = false;
        c();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f49826j = true;
        c();
    }

    public void setDefaultStereoMode(int i10) {
        this.f49822f.f49804k = i10;
    }

    public void setUseSensorRotation(boolean z5) {
        this.f49825i = z5;
        c();
    }
}
