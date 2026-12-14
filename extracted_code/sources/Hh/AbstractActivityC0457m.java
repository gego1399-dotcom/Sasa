package Hh;

import Em.U;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.N;
import com.huawei.hms.flutter.map.constants.Param;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: Hh.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0457m extends N implements InterfaceC0450f, InterfaceC0449e {

    /* renamed from: v, reason: collision with root package name */
    public static final int f6585v = View.generateViewId();
    public ComponentCallbacks2C0456l u;

    @Override // Hh.InterfaceC0450f
    public final Ih.c Y() {
        return null;
    }

    @Override // Hh.InterfaceC0449e
    public final void a(Ih.c cVar) {
        ComponentCallbacks2C0456l componentCallbacks2C0456l = this.u;
        if (componentCallbacks2C0456l == null || !componentCallbacks2C0456l.f6582E.f4399a) {
            Vb.c.P(cVar);
        }
    }

    @Override // Hh.InterfaceC0449e
    public final void b(Ih.c cVar) {
    }

    public final String b0() {
        String dataString;
        if ((getApplicationInfo().flags & 2) == 0 || !"android.intent.action.RUN".equals(getIntent().getAction()) || (dataString = getIntent().getDataString()) == null) {
            return null;
        }
        return dataString;
    }

    public final int c0() {
        if (!getIntent().hasExtra("background_mode")) {
            return 1;
        }
        String stringExtra = getIntent().getStringExtra("background_mode");
        if (stringExtra == null) {
            throw new NullPointerException("Name is null");
        }
        if (stringExtra.equals("opaque")) {
            return 1;
        }
        if (stringExtra.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(stringExtra));
    }

    public final String d0() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle e02 = e0();
            if (e02 != null) {
                return e02.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle e0() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    public final boolean f0() {
        try {
            Bundle e02 = e0();
            if (e02 == null || !e02.containsKey("flutter_deeplinking_enabled")) {
                return true;
            }
            return e02.getBoolean("flutter_deeplinking_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Override // androidx.fragment.app.N, e.n, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.u.onActivityResult(i10, i11, intent);
    }

    @Override // e.n, android.app.Activity
    public final void onBackPressed() {
        this.u.f0();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0328 A[Catch: Exception -> 0x0347, TRY_LEAVE, TryCatch #4 {Exception -> 0x0347, blocks: (B:118:0x031c, B:120:0x0328, B:122:0x0349, B:123:0x0363), top: B:117:0x031c }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0349 A[Catch: Exception -> 0x0347, TRY_ENTER, TryCatch #4 {Exception -> 0x0347, blocks: (B:118:0x031c, B:120:0x0328, B:122:0x0349, B:123:0x0363), top: B:117:0x031c }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028d  */
    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hh.AbstractActivityC0457m.onCreate(android.os.Bundle):void");
    }

    @Override // e.n, android.app.Activity
    public final void onNewIntent(Intent intent) {
        ComponentCallbacks2C0456l componentCallbacks2C0456l = this.u;
        if (componentCallbacks2C0456l.i0("onNewIntent")) {
            U u = componentCallbacks2C0456l.f6582E;
            u.c();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                Ih.d dVar = cVar.f8091d;
                if (dVar.g()) {
                    Yl.a.c("FlutterEngineConnectionRegistry#onNewIntent");
                    try {
                        Iterator it = ((HashSet) ((Ud.c) dVar.f8114g).f16227f).iterator();
                        while (it.hasNext()) {
                            ((Sh.q) it.next()).onNewIntent(intent);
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
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
                }
                String d7 = u.d(intent);
                if (d7 != null && !d7.isEmpty()) {
                    C3.c cVar2 = ((Ih.c) u.f4404f).f8096i;
                    cVar2.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put(Param.LOCATION, d7);
                    ((MethodChannel) cVar2.f2418a).a("pushRouteInformation", hashMap, null);
                }
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
            }
        }
        super.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        ComponentCallbacks2C0456l componentCallbacks2C0456l = this.u;
        if (componentCallbacks2C0456l.i0("onPostResume")) {
            U u = componentCallbacks2C0456l.f6582E;
            u.c();
            if (((Ih.c) u.f4404f) == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) u.f4406h;
            if (gVar != null) {
                gVar.b();
            }
            Iterator it = ((Ih.c) u.f4404f).f8103r.f47470j.values().iterator();
            while (it.hasNext()) {
                ((io.flutter.plugin.platform.B) it.next()).i();
            }
        }
    }

    @Override // androidx.fragment.app.N, e.n, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.u.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // e.n, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        this.u.onTrimMemory(i10);
    }

    @Override // e.n, android.app.Activity
    public final void onUserLeaveHint() {
        ComponentCallbacks2C0456l componentCallbacks2C0456l = this.u;
        if (componentCallbacks2C0456l.i0("onUserLeaveHint")) {
            U u = componentCallbacks2C0456l.f6582E;
            u.c();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Ih.d dVar = cVar.f8091d;
            if (!dVar.g()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            Yl.a.c("FlutterEngineConnectionRegistry#onUserLeaveHint");
            try {
                Iterator it = ((HashSet) ((Ud.c) dVar.f8114g).f16228g).iterator();
                if (!it.hasNext()) {
                    Trace.endSection();
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
