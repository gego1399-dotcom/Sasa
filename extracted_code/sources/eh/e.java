package eh;

import Rh.C;
import android.app.ActivityManager;
import android.os.Debug;
import d1.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f44103b;

    public /* synthetic */ e(f fVar, int i10) {
        this.f44102a = i10;
        this.f44103b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String p10;
        List list;
        switch (this.f44102a) {
            case 0:
                f fVar = this.f44103b;
                Thread currentThread = Thread.currentThread();
                while (fVar.f44112i && fVar.f44113j == currentThread) {
                    boolean z5 = false;
                    if (fVar.f44114k.compareAndSet(false, true)) {
                        fVar.f44108e.post(fVar.f44115l);
                    }
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException unused) {
                    }
                    long longValue = ((Number) fVar.f44105b.invoke()).longValue() - fVar.f44111h;
                    if (longValue > fVar.f44104a && fVar.f44114k.get() && fVar.f44112i) {
                        if (Debug.isDebuggerConnected() || Debug.waitingForDebugger()) {
                            fVar.f44110g.set(true);
                        } else if (((Boolean) fVar.f44106c.invoke()).booleanValue()) {
                            if (fVar.f44110g.compareAndSet(false, true)) {
                                h hVar = fVar.f44107d;
                                Long valueOf = Long.valueOf(longValue);
                                try {
                                    StackTraceElement[] stackTrace = fVar.f44109f.getStackTrace();
                                    Intrinsics.c(stackTrace, "getStackTrace(...)");
                                    if (50 >= stackTrace.length) {
                                        list = ArraysKt.k0(stackTrace);
                                    } else {
                                        ArrayList arrayList = new ArrayList(50);
                                        int i10 = 0;
                                        for (StackTraceElement stackTraceElement : stackTrace) {
                                            arrayList.add(stackTraceElement);
                                            i10++;
                                            if (i10 == 50) {
                                                list = arrayList;
                                            }
                                        }
                                        list = arrayList;
                                    }
                                    p10 = CollectionsKt.T(list, "\n", null, null, new y(12), 30);
                                } catch (Exception e10) {
                                    p10 = C.p("Failed to capture stack trace: ", e10.getMessage());
                                }
                                String name = fVar.f44109f.getName();
                                Intrinsics.c(name, "getName(...)");
                                try {
                                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                                    if (runningAppProcessInfo.importance > 200) {
                                        z5 = true;
                                    }
                                } catch (Exception unused2) {
                                }
                                hVar.invoke(valueOf, p10, name, Boolean.valueOf(z5));
                            }
                            long j10 = fVar.f44111h;
                            while (fVar.f44111h <= j10 && fVar.f44112i && fVar.f44113j == currentThread) {
                                try {
                                    Thread.sleep(500L);
                                } catch (InterruptedException unused3) {
                                }
                            }
                        }
                    }
                }
                break;
            default:
                f fVar2 = this.f44103b;
                fVar2.f44111h = ((Number) fVar2.f44105b.invoke()).longValue();
                fVar2.f44110g.set(false);
                fVar2.f44114k.set(false);
                break;
        }
    }
}
