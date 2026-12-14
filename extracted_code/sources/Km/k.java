package Km;

import android.media.SoundPool;
import dl.J;
import dl.W;
import il.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class k implements g {

    /* renamed from: a, reason: collision with root package name */
    public final m f9374a;

    /* renamed from: b, reason: collision with root package name */
    public final Ae.d f9375b;

    /* renamed from: c, reason: collision with root package name */
    public final il.d f9376c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f9377d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f9378e;

    /* renamed from: f, reason: collision with root package name */
    public Jm.a f9379f;

    /* renamed from: g, reason: collision with root package name */
    public l f9380g;

    /* renamed from: h, reason: collision with root package name */
    public Lm.d f9381h;

    public k(m mVar, Ae.d soundPoolManager) {
        Intrinsics.d(soundPoolManager, "soundPoolManager");
        this.f9374a = mVar;
        this.f9375b = soundPoolManager;
        C4061e c4061e = W.f42970a;
        this.f9376c = J.b(o.f47249a);
        Jm.a aVar = mVar.f9387c;
        this.f9379f = aVar;
        soundPoolManager.r(aVar);
        Jm.a audioContext = this.f9379f;
        Intrinsics.d(audioContext, "audioContext");
        l lVar = (l) ((HashMap) soundPoolManager.f804b).get(audioContext.a());
        if (lVar != null) {
            this.f9380g = lVar;
        } else {
            throw new IllegalStateException(("Could not create SoundPool " + this.f9379f).toString());
        }
    }

    @Override // Km.g
    public final void L(boolean z5) {
        Integer num = this.f9378e;
        if (num != null) {
            this.f9380g.f9382a.setLoop(num.intValue(), z5 ? -1 : 0);
        }
    }

    @Override // Km.g
    public final void a() {
    }

    public final void b(Lm.d dVar) {
        k kVar;
        Lm.d dVar2;
        Throwable th2;
        if (dVar != null) {
            synchronized (this.f9380g.f9384c) {
                try {
                    Map map = this.f9380g.f9384c;
                    Object obj = map.get(dVar);
                    if (obj == null) {
                        try {
                            obj = new ArrayList();
                            map.put(dVar, obj);
                        } catch (Throwable th3) {
                            th2 = th3;
                            throw th2;
                        }
                    }
                    List list = (List) obj;
                    k kVar2 = (k) CollectionsKt.L(list);
                    if (kVar2 != null) {
                        boolean z5 = kVar2.f9374a.m;
                        this.f9374a.m(z5);
                        this.f9377d = kVar2.f9377d;
                        this.f9374a.g("Reusing soundId " + this.f9377d + " for " + dVar + " is prepared=" + z5 + ' ' + this);
                        kVar = this;
                        dVar2 = dVar;
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        this.f9374a.m(false);
                        this.f9374a.g("Fetching actual URL for " + dVar);
                        il.d dVar3 = this.f9376c;
                        C4061e c4061e = W.f42970a;
                        kVar = this;
                        dVar2 = dVar;
                        try {
                            J.x(dVar3, ExecutorC4060d.f50774b, null, new j(dVar2, kVar, this, currentTimeMillis, null), 2);
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    }
                    list.add(this);
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        } else {
            kVar = this;
            dVar2 = dVar;
        }
        kVar.f9381h = dVar2;
    }

    @Override // Km.g
    public final /* bridge */ /* synthetic */ Integer getCurrentPosition() {
        return null;
    }

    @Override // Km.g
    public final /* bridge */ /* synthetic */ Integer getDuration() {
        return null;
    }

    @Override // Km.g
    public final void j0(float f6, float f10) {
        Integer num = this.f9378e;
        if (num != null) {
            this.f9380g.f9382a.setVolume(num.intValue(), f6, f10);
        }
    }

    @Override // Km.g
    public final void p0(Lm.c source) {
        Intrinsics.d(source, "source");
        source.b(this);
    }

    @Override // Km.g
    public final void pause() {
        Integer num = this.f9378e;
        if (num != null) {
            this.f9380g.f9382a.pause(num.intValue());
        }
    }

    @Override // Km.g
    public final void release() {
        stop();
        Integer num = this.f9377d;
        if (num != null) {
            int intValue = num.intValue();
            Lm.d dVar = this.f9381h;
            if (dVar == null) {
                return;
            }
            synchronized (this.f9380g.f9384c) {
                try {
                    List list = (List) this.f9380g.f9384c.get(dVar);
                    if (list == null) {
                        return;
                    }
                    if (CollectionsKt.t0(list) == this) {
                        this.f9380g.f9384c.remove(dVar);
                        this.f9380g.f9382a.unload(intValue);
                        this.f9380g.f9383b.remove(num);
                        this.f9374a.g("unloaded soundId " + intValue);
                    } else {
                        list.remove(this);
                    }
                    this.f9377d = null;
                    b(null);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // Km.g
    public final void reset() {
    }

    @Override // Km.g
    public final void seekTo(int i10) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("LOW_LATENCY mode does not support: seek");
        }
        Integer num = this.f9378e;
        if (num != null) {
            int intValue = num.intValue();
            stop();
            if (this.f9374a.n) {
                this.f9380g.f9382a.resume(intValue);
            }
        }
    }

    @Override // Km.g
    public final void start() {
        Integer num = this.f9378e;
        Integer num2 = this.f9377d;
        if (num != null) {
            this.f9380g.f9382a.resume(num.intValue());
            return;
        }
        if (num2 != null) {
            SoundPool soundPool = this.f9380g.f9382a;
            int intValue = num2.intValue();
            m mVar = this.f9374a;
            float f6 = mVar.f9391g;
            this.f9378e = Integer.valueOf(soundPool.play(intValue, f6, f6, 0, mVar.f9394j == Jm.h.f8645b ? -1 : 0, mVar.f9393i));
        }
    }

    @Override // Km.g
    public final void stop() {
        Integer num = this.f9378e;
        if (num != null) {
            this.f9380g.f9382a.stop(num.intValue());
            this.f9378e = null;
        }
    }

    @Override // Km.g
    public final void u0(Jm.a aVar) {
        if (!Intrinsics.areEqual(this.f9379f.a(), aVar.a())) {
            release();
            Ae.d dVar = this.f9375b;
            dVar.r(aVar);
            l lVar = (l) ((HashMap) dVar.f804b).get(aVar.a());
            if (lVar == null) {
                throw new IllegalStateException(("Could not create SoundPool " + aVar).toString());
            }
            this.f9380g = lVar;
        }
        this.f9379f = aVar;
    }

    @Override // Km.g
    public final boolean x0() {
        return false;
    }

    @Override // Km.g
    public final void y0(float f6) {
        Integer num = this.f9378e;
        if (num != null) {
            this.f9380g.f9382a.setRate(num.intValue(), f6);
        }
    }
}
