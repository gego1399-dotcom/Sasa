package Od;

import A.B;
import B.V0;
import Rd.C0796d0;
import Rd.C0804h0;
import Rd.C0806i0;
import Rd.V;
import Rd.X;
import Rd.Y;
import Rh.J;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f11363f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f11364g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f11365a;

    /* renamed from: b, reason: collision with root package name */
    public final v f11366b;

    /* renamed from: c, reason: collision with root package name */
    public final a f11367c;

    /* renamed from: d, reason: collision with root package name */
    public final J f11368d;

    /* renamed from: e, reason: collision with root package name */
    public final Wd.d f11369e;

    static {
        HashMap hashMap = new HashMap();
        f11363f = hashMap;
        B.t(5, hashMap, "armeabi", 6, "armeabi-v7a");
        B.t(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        f11364g = "Crashlytics Android SDK/20.0.5";
    }

    public q(Context context, v vVar, a aVar, J j10, Wd.d dVar) {
        this.f11365a = context;
        this.f11366b = vVar;
        this.f11367c = aVar;
        this.f11368d = j10;
        this.f11369e = dVar;
    }

    public static Y c(V0 v02, int i10) {
        String str = (String) v02.f1077b;
        String str2 = (String) v02.f1080e;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) v02.f1078c;
        int i11 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        V0 v03 = (V0) v02.f1079d;
        if (i10 >= 8) {
            V0 v04 = v03;
            while (v04 != null) {
                v04 = (V0) v04.f1079d;
                i11++;
            }
        }
        X x10 = new X();
        x10.f(str);
        x10.e(str2);
        x10.c(d(stackTraceElementArr, 4));
        x10.d(i11);
        if (v03 != null && i11 == 0) {
            x10.b(c(v03, i10 + 1));
        }
        return x10.a();
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            C0796d0 c0796d0 = new C0796d0();
            c0796d0.c(i10);
            long j10 = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j10 = stackTraceElement.getLineNumber();
            }
            c0796d0.e(max);
            c0796d0.f(str);
            c0796d0.b(fileName);
            c0796d0.d(j10);
            arrayList.add(c0796d0.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final List a() {
        V v10 = new V();
        v10.b(0L);
        v10.d(0L);
        a aVar = this.f11367c;
        v10.c(aVar.f11288e);
        v10.e(aVar.f11285b);
        return Collections.singletonList(v10.a());
    }

    public final C0806i0 b(int i10) {
        Context context = this.f11365a;
        Dc.c b7 = Dc.c.b(context);
        Float d7 = b7.d();
        Double valueOf = d7 != null ? Double.valueOf(d7.doubleValue()) : null;
        int e10 = b7.e();
        boolean z5 = false;
        if (!g.f() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z5 = true;
        }
        long a2 = g.a(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j10 = a2 - memoryInfo.availMem;
        if (j10 <= 0) {
            j10 = 0;
        }
        long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        C0804h0 c0804h0 = new C0804h0();
        c0804h0.b(valueOf);
        c0804h0.c(e10);
        c0804h0.f(z5);
        c0804h0.e(i10);
        c0804h0.g(j10);
        c0804h0.d((r3.getBlockCount() * blockSize) - (blockSize * r3.getAvailableBlocks()));
        return c0804h0.a();
    }
}
