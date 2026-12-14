package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Process;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class G2 implements SensorEventListener {

    /* renamed from: c, reason: collision with root package name */
    public static int f27157c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27158d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static int f27159e;

    /* renamed from: f, reason: collision with root package name */
    public static int f27160f;

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ CountDownLatch f27161a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ LinkedList f27162b;

    public static int a() {
        int i10 = f27159e;
        int i11 = i10 % 7493607;
        f27159e = i10 + 1;
        if (i11 != 0) {
            return f27160f;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f27160f = elapsedCpuTime;
        return elapsedCpuTime;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
        int i11 = f27158d;
        int i12 = (i11 ^ 29) + ((i11 & 29) << 1);
        f27157c = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 86 / 0;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        int i10 = f27157c;
        f27158d = ((i10 & 9) + (i10 | 9)) % 128;
        this.f27161a.countDown();
        if (sensorEvent != null) {
            int i11 = f27157c;
            int i12 = ((i11 & 99) + (i11 | 99)) % 128;
            f27158d = i12;
            fArr = sensorEvent.values;
            f27157c = (i12 + 117) % 128;
        } else {
            fArr = null;
        }
        if (fArr == null) {
            int i13 = f27157c + 77;
            f27158d = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 83 / 0;
                return;
            }
            return;
        }
        this.f27162b.add(CollectionsKt.listOf(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2])));
        int i15 = f27158d;
        int i16 = ((i15 | 47) << 1) - (i15 ^ 47);
        f27157c = i16 % 128;
        if (i16 % 2 != 0) {
            throw null;
        }
    }
}
