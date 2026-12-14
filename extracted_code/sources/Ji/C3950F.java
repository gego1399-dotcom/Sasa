package ji;

import B5.K;
import C2.U;
import I2.C0484b;
import I2.I;
import android.content.Context;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.util.HashMap;
import java.util.Objects;
import li.C4165b;

/* renamed from: ji.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3950F implements Oh.b, InterfaceC3953c {

    /* renamed from: b, reason: collision with root package name */
    public Gl.C f50081b;

    /* renamed from: a, reason: collision with root package name */
    public final LongSparseArray f50080a = new LongSparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final U f50082c = new U();

    /* renamed from: d, reason: collision with root package name */
    public long f50083d = 1;

    public static y b(C3956f c3956f) {
        String str = c3956f.f50098a;
        if (str.startsWith("asset:")) {
            if (str.startsWith("asset:///")) {
                return new l(str);
            }
            throw new IllegalArgumentException("assetUrl must start with 'asset:///'");
        }
        if (str.startsWith("rtsp:")) {
            if (str.startsWith("rtsp://")) {
                return new w(str);
            }
            throw new IllegalArgumentException("rtspUrl must start with 'rtsp://'");
        }
        r rVar = c3956f.f50099b;
        int i10 = 1;
        if (rVar != null) {
            int ordinal = rVar.ordinal();
            if (ordinal == 0) {
                i10 = 3;
            } else if (ordinal == 1) {
                i10 = 4;
            } else if (ordinal == 2) {
                i10 = 2;
            }
        }
        return new i(str, i10, new HashMap(c3956f.f50100c), c3956f.f50101d);
    }

    public final x a(C3956f c3956f) {
        y b7 = b(c3956f);
        long j10 = this.f50083d;
        this.f50083d = 1 + j10;
        String l10 = Long.toString(j10);
        io.flutter.view.p pVar = (io.flutter.view.p) this.f50081b.f5828f;
        pVar.getClass();
        TextureRegistry$SurfaceProducer c2 = ((io.flutter.embedding.engine.renderer.i) pVar).c(1);
        Gl.C c4 = this.f50081b;
        C4165b c4165b = new C4165b(C3946B.a((Sh.f) c4.f5825c, l10), b7.i(), this.f50082c, c2, new Ca.c(13, (Context) c4.f5824b, b7));
        c4165b.f51480g = true;
        c2.setCallback(c4165b);
        Surface surface = c2.getSurface();
        ((I) c4165b.f50072e).d0(surface);
        c4165b.f51480g = surface == null;
        Sh.f fVar = (Sh.f) this.f50081b.f5825c;
        String l11 = Long.toString(j10);
        InterfaceC3949E.f50079a.getClass();
        C3948D.b(fVar, c4165b, l11);
        c4165b.f50071d = new Ca.c(12, fVar, l11);
        this.f50080a.put(j10, c4165b);
        return new x(j10, c2.id());
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Bd.o M8 = Bd.o.M();
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Mh.d dVar = (Mh.d) M8.f1973b;
        this.f50081b = new Gl.C(context, fVar, new hi.q(dVar), new hi.q(dVar), flutterPlugin$FlutterPluginBinding.f47279d, 7);
        InterfaceC3953c.f50088D0.getClass();
        C3952b.b(fVar, this);
        io.flutter.plugin.platform.j jVar = flutterPlugin$FlutterPluginBinding.f47280e;
        LongSparseArray longSparseArray = this.f50080a;
        Objects.requireNonNull(longSparseArray);
        ((C0484b) jVar).d("plugins.flutter.dev/video_player_android", new Qg.c(new K(27, longSparseArray)));
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        if (this.f50081b == null) {
            Log.wtf("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        Gl.C c2 = this.f50081b;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        c2.getClass();
        InterfaceC3953c.f50088D0.getClass();
        C3952b.b(fVar, null);
        this.f50081b = null;
        int i10 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.f50080a;
            if (i10 >= longSparseArray.size()) {
                longSparseArray.clear();
                return;
            } else {
                ((AbstractC3945A) longSparseArray.valueAt(i10)).b();
                i10++;
            }
        }
    }
}
