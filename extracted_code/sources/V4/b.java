package V4;

import D4.AbstractC0257e;
import Gl.q;
import O4.C0647n;
import O4.y;
import P4.C0686e;
import P4.C0692k;
import P4.InterfaceC0683b;
import P4.w;
import S4.c;
import S4.f;
import W4.i;
import W4.o;
import X4.l;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import dl.InterfaceC3061p0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class b implements f, InterfaceC0683b {

    /* renamed from: j, reason: collision with root package name */
    public static final String f16744j = y.d("SystemFgDispatcher");

    /* renamed from: a, reason: collision with root package name */
    public final w f16745a;

    /* renamed from: b, reason: collision with root package name */
    public final Y4.a f16746b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16747c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public i f16748d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f16749e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f16750f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f16751g;

    /* renamed from: h, reason: collision with root package name */
    public final q f16752h;

    /* renamed from: i, reason: collision with root package name */
    public SystemForegroundService f16753i;

    public b(Context context) {
        w a2 = w.a(context);
        this.f16745a = a2;
        this.f16746b = a2.f12333d;
        this.f16748d = null;
        this.f16749e = new LinkedHashMap();
        this.f16751g = new HashMap();
        this.f16750f = new HashMap();
        this.f16752h = new q(a2.f12339j);
        a2.f12335f.a(this);
    }

    public static Intent b(Context context, i iVar, C0647n c0647n) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", iVar.f17570a);
        intent.putExtra("KEY_GENERATION", iVar.f17571b);
        intent.putExtra("KEY_NOTIFICATION_ID", c0647n.f11140a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c0647n.f11141b);
        intent.putExtra("KEY_NOTIFICATION", c0647n.f11142c);
        return intent;
    }

    public static Intent c(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // S4.f
    public final void a(o oVar, c cVar) {
        if (cVar instanceof S4.b) {
            y.c().getClass();
            i v10 = Vb.c.v(oVar);
            int i10 = ((S4.b) cVar).f14999a;
            w wVar = this.f16745a;
            Y4.a aVar = wVar.f12333d;
            l lVar = new l(wVar.f12335f, new C0692k(v10), true, i10);
            aVar.getClass();
            ((Y4.b) aVar).f18632a.execute(lVar);
        }
    }

    public final void d(Intent intent) {
        if (this.f16753i == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        i iVar = new i(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        y.c().getClass();
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C0647n c0647n = new C0647n(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f16749e;
        linkedHashMap.put(iVar, c0647n);
        C0647n c0647n2 = (C0647n) linkedHashMap.get(this.f16748d);
        if (c0647n2 == null) {
            this.f16748d = iVar;
        } else {
            this.f16753i.f22611d.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i10 |= ((C0647n) ((Map.Entry) it.next()).getValue()).f11141b;
                }
                c0647n = new C0647n(c0647n2.f11140a, c0647n2.f11142c, i10);
            } else {
                c0647n = c0647n2;
            }
        }
        SystemForegroundService systemForegroundService = this.f16753i;
        int i11 = c0647n.f11140a;
        int i12 = c0647n.f11141b;
        Notification notification2 = c0647n.f11142c;
        systemForegroundService.getClass();
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 31) {
            AbstractC0257e.o(systemForegroundService, i11, notification2, i12);
        } else if (i13 >= 29) {
            AbstractC0257e.n(systemForegroundService, i11, notification2, i12);
        } else {
            systemForegroundService.startForeground(i11, notification2);
        }
    }

    @Override // P4.InterfaceC0683b
    public final void e(i iVar, boolean z5) {
        Map.Entry entry;
        synchronized (this.f16747c) {
            try {
                InterfaceC3061p0 interfaceC3061p0 = ((o) this.f16750f.remove(iVar)) != null ? (InterfaceC3061p0) this.f16751g.remove(iVar) : null;
                if (interfaceC3061p0 != null) {
                    interfaceC3061p0.b(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0647n c0647n = (C0647n) this.f16749e.remove(iVar);
        if (iVar.equals(this.f16748d)) {
            if (this.f16749e.size() > 0) {
                Iterator it = this.f16749e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f16748d = (i) entry.getKey();
                if (this.f16753i != null) {
                    C0647n c0647n2 = (C0647n) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f16753i;
                    int i10 = c0647n2.f11140a;
                    int i11 = c0647n2.f11141b;
                    Notification notification = c0647n2.f11142c;
                    systemForegroundService.getClass();
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 31) {
                        AbstractC0257e.o(systemForegroundService, i10, notification, i11);
                    } else if (i12 >= 29) {
                        AbstractC0257e.n(systemForegroundService, i10, notification, i11);
                    } else {
                        systemForegroundService.startForeground(i10, notification);
                    }
                    this.f16753i.f22611d.cancel(c0647n2.f11140a);
                }
            } else {
                this.f16748d = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f16753i;
        if (c0647n == null || systemForegroundService2 == null) {
            return;
        }
        y c2 = y.c();
        iVar.toString();
        c2.getClass();
        systemForegroundService2.f22611d.cancel(c0647n.f11140a);
    }

    public final void f() {
        this.f16753i = null;
        synchronized (this.f16747c) {
            try {
                Iterator it = this.f16751g.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC3061p0) it.next()).b(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0686e c0686e = this.f16745a.f12335f;
        synchronized (c0686e.f12287k) {
            c0686e.f12286j.remove(this);
        }
    }

    public final void g(int i10, int i11) {
        y.c().getClass();
        for (Map.Entry entry : this.f16749e.entrySet()) {
            if (((C0647n) entry.getValue()).f11141b == i11) {
                i iVar = (i) entry.getKey();
                w wVar = this.f16745a;
                Y4.a aVar = wVar.f12333d;
                l lVar = new l(wVar.f12335f, new C0692k(iVar), true, -128);
                aVar.getClass();
                ((Y4.b) aVar).f18632a.execute(lVar);
            }
        }
        SystemForegroundService systemForegroundService = this.f16753i;
        if (systemForegroundService != null) {
            systemForegroundService.f22609b = true;
            y.c().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i10);
        }
    }
}
