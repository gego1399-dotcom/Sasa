package A2;

import C2.C0210c;
import C2.K;
import C2.P;
import Em.X;
import Na.C0622s;
import Na.InterfaceC0620p;
import P.C0655c;
import P4.y;
import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.room.I;
import com.adjust.sdk.ActivityHandler;
import com.incognia.internal.Lsv;
import com.incognia.internal.YWS;
import com.incognia.internal.zZG;
import dl.InterfaceC3061p0;
import io.sentry.Sentry;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import mi.C4277b;
import mi.C4279c;
import mi.C4283e;
import mi.C4321x0;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f520b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f519a = i10;
        this.f520b = obj;
    }

    private final void a() {
        h2.q qVar = (h2.q) this.f520b;
        synchronized (qVar.f46105d) {
            try {
                if (qVar.f46109h == null) {
                    return;
                }
                try {
                    O1.k c2 = qVar.c();
                    int i10 = c2.f11042f;
                    if (i10 == 2) {
                        synchronized (qVar.f46105d) {
                        }
                    }
                    if (i10 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                    }
                    try {
                        int i11 = N1.g.f10492a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        x5.f fVar = qVar.f46104c;
                        Context context = qVar.f46102a;
                        fVar.getClass();
                        O1.k[] kVarArr = {c2};
                        I i12 = I1.e.f6923a;
                        Trace.beginSection(k.c0("TypefaceCompat.createFromFontInfo"));
                        try {
                            Typeface i02 = I1.e.f6923a.i0(context, kVarArr, 0);
                            Trace.endSection();
                            MappedByteBuffer n02 = za.f.n0(qVar.f46102a, c2.f11037a);
                            if (n02 == null || i02 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                X x10 = new X(i02, y.A0(n02));
                                Trace.endSection();
                                synchronized (qVar.f46105d) {
                                    try {
                                        za.f fVar2 = qVar.f46109h;
                                        if (fVar2 != null) {
                                            fVar2.p0(x10);
                                        }
                                    } finally {
                                    }
                                }
                                qVar.a();
                            } finally {
                                int i13 = N1.g.f10492a;
                            }
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Throwable th3) {
                    synchronized (qVar.f46105d) {
                        try {
                            za.f fVar3 = qVar.f46109h;
                            if (fVar3 != null) {
                                fVar3.o0(th3);
                            }
                            qVar.a();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isEmpty;
        int i10 = 1;
        String str = null;
        Map map = null;
        boolean z5 = false;
        switch (this.f519a) {
            case 0:
                d dVar = (d) this.f520b;
                ((Context) dVar.f527b).unregisterReceiver((c) dVar.f528c);
                return;
            case 1:
                Ca.h this$0 = (Ca.h) this.f520b;
                Intrinsics.d(this$0, "this$0");
                this$0.a();
                return;
            case 2:
                I2.I i11 = (I2.I) this.f520b;
                C0210c c0210c = i11.f6956D;
                Context context = i11.f6985f;
                String str2 = P.f2293a;
                int generateAudioSessionId = k.t(context).generateAudioSessionId();
                Integer valueOf = Integer.valueOf(generateAudioSessionId != -1 ? generateAudioSessionId : 0);
                c0210c.f2327f = valueOf;
                j jVar = new j(i10, c0210c, valueOf);
                K k10 = (K) c0210c.f2324c;
                if (k10.f2281a.getLooper().getThread().isAlive()) {
                    k10.c(jVar);
                    return;
                }
                return;
            case 3:
                Jh.h hVar = (Jh.h) this.f520b;
                ExecutorService executorService = hVar.f8517a;
                ConcurrentLinkedQueue concurrentLinkedQueue = hVar.f8518b;
                AtomicBoolean atomicBoolean = hVar.f8519c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    int i12 = 3;
                    try {
                        Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                        if (runnable != null) {
                            runnable.run();
                        }
                        if (isEmpty) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            executorService.execute(new a(i12, hVar));
                        }
                    }
                }
                return;
            case 4:
                ((Mh.b) this.f520b).f10311b.f10318e.prefetchDefaultFontManager();
                return;
            case 5:
                Na.r rVar = (Na.r) this.f520b;
                InterfaceC0620p interfaceC0620p = rVar.f10705a;
                C0622s c0622s = C0622s.f10707a;
                interfaceC0620p.e(C0622s.b(rVar.f10706b));
                return;
            case 6:
                InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) this.f520b;
                if (interfaceC3061p0 != null) {
                    interfaceC3061p0.b(null);
                    return;
                }
                return;
            case 7:
                Ud.c cVar = (Ud.c) this.f520b;
                synchronized (((AtomicMarkableReference) cVar.f16229h)) {
                    try {
                        if (((AtomicMarkableReference) cVar.f16229h).isMarked()) {
                            str = (String) ((AtomicMarkableReference) cVar.f16229h).getReference();
                            ((AtomicMarkableReference) cVar.f16229h).set(str, false);
                        } else {
                            i10 = 0;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (i10 != 0) {
                    ((Qd.h) cVar.f16224c).h((String) cVar.f16223b, str);
                    return;
                }
                return;
            case 8:
                d dVar2 = (d) this.f520b;
                ((AtomicReference) dVar2.f528c).set(null);
                synchronized (dVar2) {
                    if (((AtomicMarkableReference) dVar2.f527b).isMarked()) {
                        Qd.e eVar = (Qd.e) ((AtomicMarkableReference) dVar2.f527b).getReference();
                        synchronized (eVar) {
                            map = Collections.unmodifiableMap(new HashMap(eVar.f12845a));
                        }
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) dVar2.f527b;
                        atomicMarkableReference.set((Qd.e) atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    Ud.c cVar2 = (Ud.c) dVar2.f529d;
                    ((Qd.h) cVar2.f16224c).g((String) cVar2.f16223b, map, dVar2.f526a);
                    return;
                }
                return;
            case 9:
                ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) this.f520b;
                C1351z c1351z = processLifecycleOwner.f21684f;
                if (processLifecycleOwner.f21680b == 0) {
                    processLifecycleOwner.f21681c = true;
                    c1351z.f(EnumC1342p.ON_PAUSE);
                }
                if (processLifecycleOwner.f21679a == 0 && processLifecycleOwner.f21681c) {
                    c1351z.f(EnumC1342p.ON_STOP);
                    processLifecycleOwner.f21682d = true;
                    return;
                }
                return;
            case 10:
                ((ActivityHandler) this.f520b).lambda$sendReftagReferrer$17();
                return;
            case 11:
                com.google.firebase.messaging.K k11 = (com.google.firebase.messaging.K) this.f520b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + k11.f33080a.getAction() + " finishing.");
                k11.f33081b.d(null);
                return;
            case 12:
                Lsv.W((YWS) this.f520b);
                return;
            case 13:
                zZG.b((zZG) this.f520b);
                return;
            case 14:
                ((Function0) this.f520b).invoke();
                return;
            case 15:
                a();
                return;
            case 16:
                Sentry.lambda$initConfigurations$5((File) this.f520b);
                return;
            case 17:
                AnrProfilingIntegration anrProfilingIntegration = (AnrProfilingIntegration) this.f520b;
                anrProfilingIntegration.getClass();
                anrProfilingIntegration.f48297e = SystemClock.uptimeMillis();
                return;
            case 18:
                ((io.sentry.android.core.internal.modules.a) this.f520b).a();
                return;
            case 19:
                C4279c c4279c = (C4279c) this.f520b;
                if (c4279c.f52003j) {
                    return;
                }
                while (true) {
                    C4277b c4277b = (C4277b) c4279c.f51998e.poll();
                    if (c4277b == null) {
                        c4279c.f52000g.postDelayed(c4279c.f52001h, c4279c.f52004k);
                        return;
                    }
                    Long l10 = (Long) A.c(c4279c.f51999f).remove(c4277b);
                    if (l10 != null) {
                        c4279c.f51996c.remove(l10);
                        c4279c.f51997d.remove(l10);
                        new X(((C4283e) c4279c.f51994a.f19319b).f52016a, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (Sh.n) C4283e.f52015b.getValue(), null, 3).p(kotlin.collections.o.h(l10), new io.sentry.android.replay.capture.i(4, new C0655c(l10.longValue(), 7)));
                    }
                }
            case 20:
                nh.e eVar2 = (nh.e) this.f520b;
                ArrayList arrayList = eVar2.f53050f;
                while (!arrayList.isEmpty() && eVar2.f53056l == null) {
                    ((oh.e) arrayList.get(0)).a();
                    arrayList.remove(0);
                }
                return;
            case 21:
                X x10 = (X) this.f520b;
                ((rb.h) ((sb.c) x10.f4421e)).f(new C4321x0(8, x10));
                return;
            default:
                za.l reason = (za.l) this.f520b;
                Intrinsics.d(reason, "$reason");
                za.h.a(reason);
                return;
        }
    }
}
