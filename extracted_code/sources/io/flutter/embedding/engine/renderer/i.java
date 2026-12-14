package io.flutter.embedding.engine.renderer;

import Hh.C0446b;
import I2.I;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.n;
import io.flutter.view.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import li.C4165b;

/* loaded from: classes.dex */
public final class i implements p {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f47321a;

    /* renamed from: c, reason: collision with root package name */
    public Surface f47323c;

    /* renamed from: h, reason: collision with root package name */
    public final C0446b f47328h;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f47322b = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    public boolean f47324d = false;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f47325e = new Handler();

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f47326f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f47327g = new ArrayList();

    public i(FlutterJNI flutterJNI) {
        C0446b c0446b = new C0446b(3, this);
        this.f47328h = c0446b;
        this.f47321a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(c0446b);
    }

    public final void a(io.flutter.view.m mVar) {
        HashSet hashSet = this.f47326f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((io.flutter.view.m) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(mVar));
    }

    public final TextureRegistry$ImageTextureEntry b() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f47322b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f47321a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer c(int i10) {
        if (Build.VERSION.SDK_INT < 29) {
            g d7 = d();
            return new m(d7.id(), this.f47325e, this.f47321a, d7);
        }
        long andIncrement = this.f47322b.getAndIncrement();
        FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
        boolean z5 = i10 == 2;
        this.f47321a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z5);
        if (z5) {
            a(flutterRenderer$ImageReaderSurfaceProducer);
        }
        this.f47327g.add(flutterRenderer$ImageReaderSurfaceProducer);
        return flutterRenderer$ImageReaderSurfaceProducer;
    }

    public final g d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f47322b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        g gVar = new g(this, andIncrement, surfaceTexture);
        this.f47321a.registerTexture(gVar.id(), gVar.a());
        a(gVar);
        return gVar;
    }

    public final void e(int i10) {
        Iterator it = this.f47326f.iterator();
        while (it.hasNext()) {
            io.flutter.view.m mVar = (io.flutter.view.m) ((WeakReference) it.next()).get();
            if (mVar != null) {
                mVar.onTrimMemory(i10);
            } else {
                it.remove();
            }
        }
    }

    public final void f(io.flutter.view.m mVar) {
        HashSet hashSet = this.f47326f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == mVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void g() {
        Iterator it = this.f47327g.iterator();
        while (it.hasNext()) {
            FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = (FlutterRenderer$ImageReaderSurfaceProducer) it.next();
            n nVar = flutterRenderer$ImageReaderSurfaceProducer.callback;
            if (nVar != null && flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy) {
                flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy = false;
                C4165b c4165b = (C4165b) nVar;
                if (c4165b.f51480g) {
                    ((I) c4165b.f50072e).d0(c4165b.f50070c.getSurface());
                    c4165b.f51480g = false;
                }
            }
        }
    }

    public final void h() {
        if (this.f47323c != null) {
            this.f47321a.onSurfaceDestroyed();
            if (this.f47324d) {
                this.f47328h.a();
            }
            this.f47324d = false;
            this.f47323c = null;
        }
    }
}
