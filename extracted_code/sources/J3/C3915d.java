package j3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: j3.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3915d implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f49770a = new float[16];

    /* renamed from: b, reason: collision with root package name */
    public final float[] f49771b = new float[16];

    /* renamed from: c, reason: collision with root package name */
    public final float[] f49772c = new float[16];

    /* renamed from: d, reason: collision with root package name */
    public final float[] f49773d = new float[3];

    /* renamed from: e, reason: collision with root package name */
    public final Display f49774e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3914c[] f49775f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f49776g;

    public C3915d(Display display, InterfaceC3914c... interfaceC3914cArr) {
        this.f49774e = display;
        this.f49775f = interfaceC3914cArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f49770a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f49774e.getRotation();
        float[] fArr3 = this.f49771b;
        if (rotation != 0) {
            int i11 = 129;
            if (rotation != 1) {
                i10 = 130;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i11 = 130;
                    i10 = 1;
                }
            } else {
                i10 = 129;
                i11 = 2;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i11, i10, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, 131, fArr3);
        float[] fArr4 = this.f49773d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f6 = fArr4[2];
        Matrix.rotateM(fArr2, 0, 90.0f, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        boolean z5 = this.f49776g;
        float[] fArr5 = this.f49772c;
        if (!z5) {
            A6.c.d(fArr5, fArr2);
            this.f49776g = true;
        }
        System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr5, 0);
        for (int i12 = 0; i12 < 2; i12++) {
            this.f49775f[i12].a(fArr2, f6);
        }
    }
}
