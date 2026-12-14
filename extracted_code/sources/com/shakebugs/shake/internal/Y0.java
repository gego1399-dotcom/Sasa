package com.shakebugs.shake.internal;

import android.os.Handler;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;
import nc.C4390i0;

/* loaded from: classes4.dex */
public final class Y0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40261a;

    /* renamed from: b, reason: collision with root package name */
    public final long f40262b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f40263c;

    public /* synthetic */ Y0(long j10, Object obj, int i10) {
        this.f40261a = i10;
        this.f40262b = j10;
        this.f40263c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        switch (this.f40261a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Upload failed, retrying in ");
                long j10 = this.f40262b;
                sb2.append(j10);
                d4.a(sb2.toString());
                handler = l6.f40808d;
                handler.postDelayed(new Dc.f(19, this), j10 * 1000);
                System.out.println();
                break;
            case 1:
                FlutterJNI flutterJNI = (FlutterJNI) this.f40263c;
                if (flutterJNI.isAttached()) {
                    flutterJNI.unregisterTexture(this.f40262b);
                    break;
                }
                break;
            default:
                nc.Y0 y02 = (nc.Y0) this.f40263c;
                nc.r rVar = ((C4390i0) y02.f50144b).f52679o;
                C4390i0.j(rVar);
                rVar.E(this.f40262b);
                y02.f52528f = null;
                break;
        }
    }

    public Y0(nc.Y0 y02, long j10) {
        this.f40261a = 2;
        this.f40262b = j10;
        Objects.requireNonNull(y02);
        this.f40263c = y02;
    }
}
