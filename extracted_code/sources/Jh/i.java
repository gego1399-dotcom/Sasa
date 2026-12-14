package Jh;

import Bd.o;
import Sh.m;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class i implements Sh.f, j {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f8520a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8521b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f8522c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8523d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8524e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f8525f;

    /* renamed from: g, reason: collision with root package name */
    public int f8526g;

    /* renamed from: h, reason: collision with root package name */
    public final k f8527h;

    /* renamed from: i, reason: collision with root package name */
    public final WeakHashMap f8528i;

    /* renamed from: j, reason: collision with root package name */
    public final C3.c f8529j;

    public i(FlutterJNI flutterJNI) {
        C3.c cVar = new C3.c();
        cVar.f2418a = (ExecutorService) o.M().f1975d;
        this.f8521b = new HashMap();
        this.f8522c = new HashMap();
        this.f8523d = new Object();
        this.f8524e = new AtomicBoolean(false);
        this.f8525f = new HashMap();
        this.f8526g = 1;
        this.f8527h = new k();
        this.f8528i = new WeakHashMap();
        this.f8520a = flutterJNI;
        this.f8529j = cVar;
    }

    @Override // Sh.f
    public final void a(String str, Sh.d dVar) {
        c(str, dVar, null);
    }

    @Override // Sh.f
    public final void c(String str, Sh.d dVar, io.sentry.hints.j jVar) {
        e eVar;
        if (dVar == null) {
            synchronized (this.f8523d) {
                this.f8521b.remove(str);
            }
            return;
        }
        if (jVar != null) {
            eVar = (e) this.f8528i.get(jVar);
            if (eVar == null) {
                throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
            }
        } else {
            eVar = null;
        }
        synchronized (this.f8523d) {
            try {
                this.f8521b.put(str, new f(dVar, eVar));
                List<d> list = (List) this.f8522c.remove(str);
                if (list == null) {
                    return;
                }
                for (d dVar2 : list) {
                    d(str, (f) this.f8521b.get(str), dVar2.f8509a, dVar2.f8510b, dVar2.f8511c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [Jh.c] */
    public final void d(final String str, final f fVar, final ByteBuffer byteBuffer, final int i10, final long j10) {
        e eVar = fVar != null ? fVar.f8513b : null;
        A2.k.e(i10, Yl.a.a("PlatformChannel ScheduleHandler on " + str));
        ?? r02 = new Runnable() { // from class: Jh.c
            @Override // java.lang.Runnable
            public final void run() {
                long j11 = j10;
                FlutterJNI flutterJNI = i.this.f8520a;
                StringBuilder sb2 = new StringBuilder("PlatformChannel ScheduleHandler on ");
                String str2 = str;
                sb2.append(str2);
                String a2 = Yl.a.a(sb2.toString());
                int i11 = i10;
                A2.k.p(i11, a2);
                try {
                    Yl.a.c("DartMessenger#handleMessageFromDart on " + str2);
                    f fVar2 = fVar;
                    ByteBuffer byteBuffer2 = byteBuffer;
                    try {
                        if (fVar2 != null) {
                            try {
                                fVar2.f8512a.p(byteBuffer2, new g(flutterJNI, i11));
                            } catch (Error e10) {
                                Thread currentThread = Thread.currentThread();
                                if (currentThread.getUncaughtExceptionHandler() == null) {
                                    throw e10;
                                }
                                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, e10);
                            } catch (Exception e11) {
                                Log.e("DartMessenger", "Uncaught exception in binary message listener", e11);
                                flutterJNI.invokePlatformMessageEmptyResponseCallback(i11);
                            }
                        } else {
                            flutterJNI.invokePlatformMessageEmptyResponseCallback(i11);
                        }
                        if (byteBuffer2 != null && byteBuffer2.isDirect()) {
                            byteBuffer2.limit(0);
                        }
                        Trace.endSection();
                    } finally {
                    }
                } finally {
                    flutterJNI.cleanupMessageData(j11);
                }
            }
        };
        e eVar2 = eVar;
        if (eVar == null) {
            eVar2 = this.f8527h;
        }
        eVar2.a(r02);
    }

    @Override // Sh.f
    public final void e(ByteBuffer byteBuffer, String str) {
        f(str, byteBuffer, null);
    }

    @Override // Sh.f
    public final void f(String str, ByteBuffer byteBuffer, Sh.e eVar) {
        Yl.a.c("DartMessenger#send on " + str);
        try {
            int i10 = this.f8526g;
            this.f8526g = i10 + 1;
            if (eVar != null) {
                this.f8525f.put(Integer.valueOf(i10), eVar);
            }
            FlutterJNI flutterJNI = this.f8520a;
            if (byteBuffer == null) {
                flutterJNI.dispatchEmptyPlatformMessage(str, i10);
            } else {
                flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i10);
            }
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // Sh.f
    public final io.sentry.hints.j i(m mVar) {
        C3.c cVar = this.f8529j;
        cVar.getClass();
        h hVar = new h((ExecutorService) cVar.f2418a);
        io.sentry.hints.j jVar = new io.sentry.hints.j(3);
        this.f8528i.put(jVar, hVar);
        return jVar;
    }
}
