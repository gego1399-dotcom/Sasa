package io.sentry.android.core;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* loaded from: classes.dex */
public final class v0 implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public SensorManager f48662a;

    /* renamed from: b, reason: collision with root package name */
    public Sensor f48663b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f48664c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f48665d;

    /* renamed from: e, reason: collision with root package name */
    public volatile s0 f48666e;

    /* renamed from: f, reason: collision with root package name */
    public ILogger f48667f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f48668g;

    /* renamed from: h, reason: collision with root package name */
    public final u0 f48669h = new u0();

    public v0(ILogger iLogger) {
        this.f48667f = iLogger;
    }

    public final synchronized void a() {
        this.f48668g = true;
        d();
        HandlerThread handlerThread = this.f48664c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f48664c = null;
            this.f48665d = null;
        }
    }

    public final synchronized void b(Context context) {
        try {
            if (this.f48668g) {
                return;
            }
            if (this.f48662a == null) {
                this.f48662a = (SensorManager) context.getSystemService("sensor");
            }
            SensorManager sensorManager = this.f48662a;
            if (sensorManager != null && this.f48663b == null) {
                this.f48663b = sensorManager.getDefaultSensor(1, false);
            }
            if (this.f48663b != null && this.f48664c == null) {
                HandlerThread handlerThread = new HandlerThread("sentry-shake");
                this.f48664c = handlerThread;
                handlerThread.start();
                this.f48665d = new Handler(this.f48664c.getLooper());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(Activity activity, s0 s0Var) {
        if (this.f48668g) {
            return;
        }
        this.f48666e = s0Var;
        b(activity);
        SensorManager sensorManager = this.f48662a;
        if (sensorManager == null) {
            this.f48667f.n(SentryLevel.WARNING, "SensorManager is not available. Shake detection disabled.", new Object[0]);
            return;
        }
        Sensor sensor = this.f48663b;
        if (sensor == null) {
            this.f48667f.n(SentryLevel.WARNING, "Accelerometer sensor not available. Shake detection disabled.", new Object[0]);
        } else {
            sensorManager.registerListener(this, sensor, 3, this.f48665d);
        }
    }

    public final synchronized void d() {
        try {
            this.f48666e = null;
            SensorManager sensorManager = this.f48662a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            Handler handler = this.f48665d;
            if (handler != null) {
                handler.post(new Ye.p(29, this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        int i11;
        t0 t0Var;
        int i12;
        t0 t0Var2;
        int i13 = 1;
        if (sensorEvent.sensor.getType() != 1) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f6 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        boolean z5 = Math.sqrt((double) ((f11 * f11) + ((f10 * f10) + (f6 * f6)))) > 13.0d;
        u0 u0Var = this.f48669h;
        long j10 = sensorEvent.timestamp;
        N n = u0Var.f48656a;
        long j11 = j10 - 500000000;
        while (true) {
            i10 = u0Var.f48659d;
            if (i10 >= 4 && (t0Var2 = u0Var.f48657b) != null) {
                i11 = i13;
                if (j11 - t0Var2.f48650a <= 0) {
                    break;
                }
                if (t0Var2.f48651b) {
                    u0Var.f48660e -= i11;
                }
                u0Var.f48659d = i10 - 1;
                t0 t0Var3 = t0Var2.f48652c;
                u0Var.f48657b = t0Var3;
                if (t0Var3 == null) {
                    u0Var.f48658c = null;
                }
                t0Var2.f48652c = (t0) n.f48192a;
                n.f48192a = t0Var2;
                i13 = i11;
            } else {
                break;
            }
        }
        i11 = i13;
        t0 t0Var4 = (t0) n.f48192a;
        if (t0Var4 == null) {
            t0Var4 = new t0();
        } else {
            n.f48192a = t0Var4.f48652c;
        }
        t0Var4.f48650a = j10;
        t0Var4.f48651b = z5;
        t0Var4.f48652c = null;
        t0 t0Var5 = u0Var.f48658c;
        if (t0Var5 != null) {
            t0Var5.f48652c = t0Var4;
        }
        u0Var.f48658c = t0Var4;
        if (u0Var.f48657b == null) {
            u0Var.f48657b = t0Var4;
        }
        u0Var.f48659d = i10 + i11;
        if (z5) {
            u0Var.f48660e += i11;
        }
        u0 u0Var2 = this.f48669h;
        t0 t0Var6 = u0Var2.f48658c;
        if (t0Var6 == null || (t0Var = u0Var2.f48657b) == null || (i12 = u0Var2.f48659d) < 4 || t0Var6.f48650a - t0Var.f48650a < 250000000 || u0Var2.f48660e < (i12 >> 1) + (i12 >> 2)) {
            return;
        }
        while (true) {
            t0 t0Var7 = u0Var2.f48657b;
            if (t0Var7 == null) {
                break;
            }
            u0Var2.f48657b = t0Var7.f48652c;
            N n3 = u0Var2.f48656a;
            t0Var7.f48652c = (t0) n3.f48192a;
            n3.f48192a = t0Var7;
        }
        u0Var2.f48658c = null;
        u0Var2.f48659d = 0;
        u0Var2.f48660e = 0;
        s0 s0Var = this.f48666e;
        if (s0Var != null) {
            s0Var.d();
        }
    }
}
