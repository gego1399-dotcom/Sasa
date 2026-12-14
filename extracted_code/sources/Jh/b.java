package Jh;

import Sh.m;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements Sh.f {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f8497a;

    /* renamed from: b, reason: collision with root package name */
    public final AssetManager f8498b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8499c;

    /* renamed from: d, reason: collision with root package name */
    public final i f8500d;

    /* renamed from: e, reason: collision with root package name */
    public final C3.c f8501e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8502f;

    public b(FlutterJNI flutterJNI, AssetManager assetManager, long j10) {
        this.f8502f = false;
        W4.f fVar = new W4.f(this);
        this.f8497a = flutterJNI;
        this.f8498b = assetManager;
        this.f8499c = j10;
        i iVar = new i(flutterJNI);
        this.f8500d = iVar;
        iVar.c("flutter/isolate", fVar, null);
        this.f8501e = new C3.c(iVar);
        if (flutterJNI.isAttached()) {
            this.f8502f = true;
        }
    }

    @Override // Sh.f
    public final void a(String str, Sh.d dVar) {
        this.f8501e.a(str, dVar);
    }

    @Override // Sh.f
    public final void c(String str, Sh.d dVar, io.sentry.hints.j jVar) {
        this.f8501e.c(str, dVar, jVar);
    }

    public final void d(a aVar, ArrayList arrayList) {
        if (this.f8502f) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        Yl.a.c("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            this.f8497a.runBundleAndSnapshotFromLibrary(aVar.f8494a, aVar.f8496c, aVar.f8495b, this.f8498b, arrayList, this.f8499c);
            this.f8502f = true;
            Trace.endSection();
        } finally {
        }
    }

    @Override // Sh.f
    public final void e(ByteBuffer byteBuffer, String str) {
        this.f8501e.e(byteBuffer, str);
    }

    @Override // Sh.f
    public final void f(String str, ByteBuffer byteBuffer, Sh.e eVar) {
        this.f8501e.f(str, byteBuffer, eVar);
    }

    @Override // Sh.f
    public final io.sentry.hints.j i(m mVar) {
        return ((i) this.f8501e.f2418a).i(mVar);
    }
}
