package Jf;

import Dc.f;
import L6.E;
import Of.e;
import Of.h;
import Of.i;
import Of.j;
import Ol.d;
import P2.u;
import P4.y;
import R6.p;
import Wf.c;
import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.AbstractC2339w5;
import com.google.android.gms.internal.measurement.C2141c6;
import com.google.android.gms.internal.measurement.InterfaceC2272p7;
import com.google.android.gms.internal.measurement.InterfaceC2341w7;
import com.google.android.gms.internal.measurement.Y;
import com.google.android.gms.internal.measurement.i9;
import d1.C2834e;
import d1.C2836g;
import d1.s;
import de.C2951b;
import de.C2957h;
import fe.InterfaceC3305b;
import ge.k;
import i1.C3641D;
import i1.InterfaceC3644G;
import ie.g;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import le.l;
import le.r;

/* loaded from: classes4.dex */
public final class b implements InterfaceC3644G, InterfaceC2272p7, InterfaceC3305b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8489a;

    public /* synthetic */ b(boolean z5) {
        this.f8489a = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC2272p7
    public /* bridge */ /* synthetic */ Object a(i9 i9Var) {
        C2141c6 a2;
        InputStream d7 = AbstractC2339w5.d(i9Var);
        try {
            int i10 = 4096;
            if (this.f8489a) {
                if (d7 instanceof InterfaceC2341w7) {
                    long length = ((InterfaceC2341w7) d7).b().length();
                    if (length == 0) {
                        i10 = 512;
                    } else if (length < 4096) {
                        i10 = (int) length;
                    }
                }
                a2 = C2141c6.a(Y.j(i10, d7), true);
            } else {
                a2 = C2141c6.a(Y.j(4096, d7), false);
            }
            y.A(d7, null);
            return a2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                y.A(d7, th2);
                throw th3;
            }
        }
    }

    @Override // fe.InterfaceC3305b
    public void b(long j10, C2957h c2957h, r rVar) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public Object c(Callable callable) {
        k.b("runInTransaction called when an existing transaction is already in progress.", !this.f8489a);
        this.f8489a = true;
        try {
            return callable.call();
        } finally {
        }
    }

    @Override // fe.InterfaceC3305b
    public void d(C2957h c2957h, C2951b c2951b) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void e(g gVar, HashSet hashSet, HashSet hashSet2) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public List f() {
        return Collections.EMPTY_LIST;
    }

    public void g(Context context, u uVar) {
        AbstractC2083t.h(context, "Application Context cannot be null");
        if (this.f8489a) {
            return;
        }
        int i10 = 1;
        this.f8489a = true;
        G6.g b7 = G6.g.b();
        Object obj = b7.f5570b;
        int i11 = 4;
        b7.f5571c = new Nf.b(new Handler(), context, new E(i11), b7);
        boolean z5 = context instanceof Application;
        if (z5) {
            ((Application) context).registerActivityLifecycleCallbacks(Of.b.f11404d);
        }
        android.support.v4.media.session.a.f20204a = (UiModeManager) context.getSystemService("uimode");
        WindowManager windowManager = c.f18019a;
        c.f18021c = context.getResources().getDisplayMetrics().density;
        c.f18019a = (WindowManager) context.getSystemService("window");
        context.registerReceiver(new i(i10), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        Context applicationContext = context.getApplicationContext();
        h hVar = h.f11417c;
        hVar.f11418a = applicationContext;
        hVar.f11419b = uVar;
        Of.a aVar = Of.a.f11398f;
        e eVar = aVar.f11402d;
        int i12 = 0;
        if (!aVar.f11401c) {
            eVar.getClass();
            if (z5) {
                ((Application) context).registerActivityLifecycleCallbacks(eVar);
            }
            eVar.f11410c = aVar;
            eVar.f11408a = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            eVar.f11409b = runningAppProcessInfo.importance == 100;
            aVar.f11403e = eVar.f11409b;
            aVar.f11401c = true;
        }
        j.f11421d.f11422a = new WeakReference(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new i(i12), intentFilter);
        if (uVar != null) {
            o2.r sandbox = ((Qf.a) uVar.f12196b).getSandbox();
            u uVar2 = sandbox != null ? new u(5, sandbox) : null;
            if (uVar2 != null && ((o2.r) uVar2.f12196b).f53389i.contains("JS_FEATURE_PROMISE_RETURN")) {
                return;
            }
        }
        Executors.newSingleThreadExecutor().execute(new f(i11, context));
    }

    @Override // fe.InterfaceC3305b
    public void h(long j10, C2951b c2951b, C2957h c2957h) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void i(g gVar, HashSet hashSet) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void j(C2957h c2957h, r rVar) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void k(g gVar) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void l(g gVar) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void m(C2957h c2957h, C2951b c2951b) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void n(g gVar) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void o() {
        t();
    }

    @Override // fe.InterfaceC3305b
    public void p(long j10) {
        t();
    }

    @Override // fe.InterfaceC3305b
    public N1.b q(g gVar) {
        return new N1.b(new l(le.j.f51404e, gVar.f47158b.f47155g), false, false);
    }

    @Override // fe.InterfaceC3305b
    public void r(g gVar, r rVar) {
        t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [d1.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    @Override // i1.InterfaceC3644G
    public C3641D s(C2836g text) {
        Intrinsics.d(text, "text");
        String str = text.f41673b;
        boolean z5 = d.D(str) || d.A(str);
        if (z5) {
            text = "0" + str.charAt(0) + text.subSequence(1, str.length()).f41673b;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < text.length(); i10++) {
            sb2.append(text.charAt(i10));
            if (i10 == 1) {
                sb2.append(" / ");
            }
        }
        String sb3 = sb2.toString();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= sb3.length()) {
                break;
            }
            char charAt = sb3.charAt(i11);
            int i13 = i12 + 1;
            Integer valueOf = Integer.valueOf(i12);
            if (!Character.isDigit(charAt)) {
                valueOf = null;
            }
            Integer valueOf2 = valueOf != null ? Integer.valueOf(valueOf.intValue() + 1) : null;
            if (valueOf2 != null) {
                arrayList.add(valueOf2);
            }
            i11++;
            i12 = i13;
        }
        List plus = CollectionsKt.plus(CollectionsKt.h0(o.h(0), CollectionsKt.F(arrayList)), Integer.valueOf(sb3.length()));
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        int i15 = 0;
        while (i14 < sb3.length()) {
            char charAt2 = sb3.charAt(i14);
            int i16 = i15 + 1;
            Integer valueOf3 = Integer.valueOf(i15);
            if (Character.isDigit(charAt2)) {
                valueOf3 = null;
            }
            if (valueOf3 != null) {
                arrayList2.add(valueOf3);
            }
            i14++;
            i15 = i16;
        }
        return new C3641D(new C2836g(sb3, null, o.h(new C2834e(0, sb3.length(), new s(this.f8489a ? 2 : 1))), 2), new p(3, plus, arrayList2, z5));
    }

    public void t() {
        k.b("Transaction expected to already be in progress.", this.f8489a);
    }

    public b() {
        this.f8489a = false;
    }
}
