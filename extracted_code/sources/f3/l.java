package f3;

import C2.P;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import i1.ExecutorC3638A;
import java.util.Objects;
import z2.C5379e;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Spatializer f44484a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f44485b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f44486c;

    /* renamed from: d, reason: collision with root package name */
    public final C3270k f44487d;

    public l(Context context, q qVar, Boolean bool) {
        AudioManager t9 = context == null ? null : A2.k.t(context);
        if (t9 == null || (bool != null && bool.booleanValue())) {
            this.f44484a = null;
            this.f44485b = false;
            this.f44486c = null;
            this.f44487d = null;
            return;
        }
        Spatializer spatializer = t9.getSpatializer();
        this.f44484a = spatializer;
        this.f44485b = spatializer.getImmersiveAudioLevel() != 0;
        C3270k c3270k = new C3270k(qVar);
        this.f44487d = c3270k;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        Handler handler = new Handler(myLooper);
        this.f44486c = handler;
        spatializer.addOnSpatializerStateChangedListener(new ExecutorC3638A(1, handler), c3270k);
    }

    public final boolean a(androidx.media3.common.b bVar, C5379e c5379e) {
        String str = bVar.n;
        String str2 = bVar.n;
        int i10 = bVar.f21786F;
        if (Objects.equals(str, "audio/eac3-joc")) {
            if (i10 == 16) {
                i10 = 12;
            }
        } else if (Objects.equals(str2, "audio/iamf")) {
            if (i10 == -1) {
                i10 = 6;
            }
        } else if (Objects.equals(str2, "audio/ac4") && (i10 == 18 || i10 == 21)) {
            i10 = 24;
        }
        int u = P.u(i10);
        if (u == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(u);
        int i11 = bVar.f21787G;
        if (i11 != -1) {
            channelMask.setSampleRate(i11);
        }
        Spatializer spatializer = this.f44484a;
        spatializer.getClass();
        return spatializer.canBeSpatialized(c5379e.a(), channelMask.build());
    }

    public final boolean b() {
        Spatializer spatializer = this.f44484a;
        spatializer.getClass();
        return spatializer.isAvailable();
    }

    public final boolean c() {
        Spatializer spatializer = this.f44484a;
        spatializer.getClass();
        return spatializer.isEnabled();
    }

    public final boolean d() {
        return this.f44485b;
    }

    public final void e() {
        C3270k c3270k;
        Handler handler;
        Spatializer spatializer = this.f44484a;
        if (spatializer == null || (c3270k = this.f44487d) == null || (handler = this.f44486c) == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(c3270k);
        handler.removeCallbacksAndMessages(null);
    }
}
