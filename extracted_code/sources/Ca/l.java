package Ca;

import Na.C0626w;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import ya.E;
import ya.o;

/* loaded from: classes.dex */
public final class l implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public c f2684a;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
        Intrinsics.d(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Intrinsics.d(event, "event");
        c cVar = this.f2684a;
        if (cVar == null) {
            return;
        }
        float[] fArr = event.values;
        int i10 = 0;
        double d7 = fArr[0] / 9.80665f;
        double d8 = fArr[1] / 9.80665f;
        double d10 = fArr[2] / 9.80665f;
        if (Math.sqrt((d10 * d10) + (d8 * d8) + (d7 * d7)) > 2.3d) {
            C0626w c0626w = (C0626w) cVar.f2649c;
            String str = (String) cVar.f2648b;
            boolean z5 = c0626w != null && c0626w.f10726g;
            HashSet hashSet = o.f58431a;
            E.c();
            boolean a2 = E.f58384f.a();
            if (z5 && a2) {
                l lVar = e.f2652a;
                if (e.f2658g) {
                    return;
                }
                e.f2658g = true;
                o.c().execute(new d(str, i10));
            }
        }
    }
}
