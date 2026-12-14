package com.shakebugs.shake.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* loaded from: classes4.dex */
public class x7 implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    private double f41405a = 0.0d;

    /* renamed from: b, reason: collision with root package name */
    private final d f41406b = new d();

    /* renamed from: c, reason: collision with root package name */
    private final a f41407c;

    /* renamed from: d, reason: collision with root package name */
    private r7 f41408d;

    /* renamed from: e, reason: collision with root package name */
    private Sensor f41409e;

    public interface a {
        void a();
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        long f41410a;

        /* renamed from: b, reason: collision with root package name */
        boolean f41411b;

        /* renamed from: c, reason: collision with root package name */
        b f41412c;
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final c f41414a = new c();

        /* renamed from: b, reason: collision with root package name */
        private b f41415b;

        /* renamed from: c, reason: collision with root package name */
        private b f41416c;

        /* renamed from: d, reason: collision with root package name */
        private int f41417d;

        /* renamed from: e, reason: collision with root package name */
        private int f41418e;

        public void a(long j10, boolean z5) {
            a(j10 - 500000000);
            b a2 = this.f41414a.a();
            a2.f41410a = j10;
            a2.f41411b = z5;
            a2.f41412c = null;
            b bVar = this.f41416c;
            if (bVar != null) {
                bVar.f41412c = a2;
            }
            this.f41416c = a2;
            if (this.f41415b == null) {
                this.f41415b = a2;
            }
            this.f41417d++;
            if (z5) {
                this.f41418e++;
            }
        }

        public boolean b() {
            b bVar;
            int i10;
            int i11;
            b bVar2 = this.f41416c;
            return (bVar2 == null || (bVar = this.f41415b) == null || (i10 = this.f41417d) == (i11 = this.f41418e) || bVar2.f41410a - bVar.f41410a < 250000000 || i11 < (i10 >> 1) + (i10 >> 2)) ? false : true;
        }

        public void a() {
            while (true) {
                b bVar = this.f41415b;
                if (bVar != null) {
                    this.f41415b = bVar.f41412c;
                    this.f41414a.a(bVar);
                } else {
                    this.f41416c = null;
                    this.f41417d = 0;
                    this.f41418e = 0;
                    return;
                }
            }
        }

        public void a(long j10) {
            b bVar;
            while (true) {
                int i10 = this.f41417d;
                if (i10 < 4 || (bVar = this.f41415b) == null || j10 - bVar.f41410a <= 0) {
                    return;
                }
                if (bVar.f41411b) {
                    this.f41418e--;
                }
                this.f41417d = i10 - 1;
                b bVar2 = bVar.f41412c;
                this.f41415b = bVar2;
                if (bVar2 == null) {
                    this.f41416c = null;
                }
                this.f41414a.a(bVar);
            }
        }
    }

    public x7(a aVar) {
        this.f41407c = aVar;
    }

    private double a(double d7) {
        return (((d7 - 1.0d) * 12.5d) / 999.0d) + 12.5d;
    }

    public void b(double d7) {
        if (d7 > 1000.0d) {
            d7 = 1000.0d;
        }
        if (d7 < 1.0d) {
            d7 = 1.0d;
        }
        this.f41405a = a(d7);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.f41406b.a(sensorEvent.timestamp, a(sensorEvent));
        if (this.f41406b.b()) {
            d4.a("Shake detected (" + this.f41406b.f41418e + "/" + this.f41406b.f41417d + ")");
            this.f41406b.a();
            this.f41407c.a();
        }
    }

    public boolean a(r7 r7Var) {
        if (this.f41409e != null) {
            return true;
        }
        Sensor a2 = r7Var.a(1);
        this.f41409e = a2;
        if (a2 != null) {
            this.f41408d = r7Var;
            r7Var.a(this, a2, 0);
        }
        return this.f41409e != null;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private b f41413a;

        public b a() {
            b bVar = this.f41413a;
            if (bVar == null) {
                return new b();
            }
            this.f41413a = bVar.f41412c;
            return bVar;
        }

        public void a(b bVar) {
            bVar.f41412c = this.f41413a;
            this.f41413a = bVar;
        }
    }

    public void a() {
        Sensor sensor = this.f41409e;
        if (sensor != null) {
            this.f41408d.a(this, sensor);
            this.f41408d = null;
            this.f41409e = null;
            this.f41406b.a();
        }
    }

    private boolean a(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f6 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        double d7 = (f11 * f11) + (f10 * f10) + (f6 * f6);
        double d8 = this.f41405a;
        return d7 > d8 * d8;
    }
}
