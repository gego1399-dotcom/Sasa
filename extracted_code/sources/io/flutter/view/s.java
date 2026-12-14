package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static s f47620e;

    /* renamed from: f, reason: collision with root package name */
    public static q f47621f;

    /* renamed from: b, reason: collision with root package name */
    public final FlutterJNI f47623b;

    /* renamed from: a, reason: collision with root package name */
    public long f47622a = -1;

    /* renamed from: c, reason: collision with root package name */
    public r f47624c = new r(this, 0);

    /* renamed from: d, reason: collision with root package name */
    public final Zg.a f47625d = new Zg.a(18, this);

    public s(FlutterJNI flutterJNI) {
        this.f47623b = flutterJNI;
    }

    public static s a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f47620e == null) {
            f47620e = new s(flutterJNI);
        }
        if (f47621f == null) {
            s sVar = f47620e;
            Objects.requireNonNull(sVar);
            q qVar = new q(sVar, displayManager);
            f47621f = qVar;
            displayManager.registerDisplayListener(qVar, null);
        }
        if (f47620e.f47622a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f47620e.f47622a = (long) (1.0E9d / refreshRate);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f47620e;
    }
}
