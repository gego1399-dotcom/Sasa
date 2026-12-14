package ig;

import B.C0124a;
import M2.u;
import Sh.f;
import Sh.j;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import kg.C4044d;
import kotlin.jvm.internal.Intrinsics;
import lg.C4157a;
import lg.C4158b;
import lg.InterfaceC4159c;
import qg.C4663a;
import qg.C4665c;
import qg.InterfaceC4664b;
import rg.C4720a;
import rg.C4721b;

/* renamed from: ig.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3765c implements InterfaceC4159c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f47172a;

    /* renamed from: b, reason: collision with root package name */
    public j f47173b;

    /* renamed from: c, reason: collision with root package name */
    public final C4721b f47174c;

    /* renamed from: d, reason: collision with root package name */
    public j f47175d;

    /* renamed from: e, reason: collision with root package name */
    public final C4720a f47176e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC4664b f47177f;

    /* renamed from: g, reason: collision with root package name */
    public C4158b f47178g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f47179h;

    /* renamed from: i, reason: collision with root package name */
    public final Fa.a f47180i;

    public C3765c(Context context, String recorderId, f messenger) {
        Intrinsics.d(context, "context");
        Intrinsics.d(recorderId, "recorderId");
        Intrinsics.d(messenger, "messenger");
        this.f47172a = context;
        C4721b c4721b = new C4721b();
        this.f47174c = c4721b;
        C4720a c4720a = new C4720a();
        this.f47176e = c4720a;
        j jVar = new j(messenger, "com.llfbandit.record/events/".concat(recorderId));
        this.f47173b = jVar;
        jVar.a(c4721b);
        j jVar2 = new j(messenger, "com.llfbandit.record/eventsRecord/".concat(recorderId));
        this.f47175d = jVar2;
        jVar2.a(c4720a);
        this.f47180i = new Fa.a(1);
    }

    public final void a(io.flutter.plugin.common.a aVar) {
        try {
            InterfaceC4664b interfaceC4664b = this.f47177f;
            if (interfaceC4664b != null) {
                interfaceC4664b.cancel();
            }
            aVar.success(null);
        } catch (Exception e10) {
            aVar.error("record", e10.getMessage(), e10.getCause());
        }
        g();
    }

    public final InterfaceC4664b b(C4044d c4044d) {
        boolean z5 = c4044d.f50694k;
        Context context = this.f47172a;
        if (z5) {
            AudioDeviceInfo audioDeviceInfo = c4044d.f50687d;
            if (audioDeviceInfo == null || audioDeviceInfo.getType() == 7) {
                if (this.f47178g == null) {
                    this.f47178g = new C4158b(context);
                }
                C4158b c4158b = this.f47178g;
                Intrinsics.checkNotNull(c4158b);
                if (c4158b.f51443d.isEmpty()) {
                    C4158b c4158b2 = this.f47178g;
                    Intrinsics.checkNotNull(c4158b2);
                    c4158b2.f51440a.registerReceiver(c4158b2, c4158b2.f51441b);
                    c4158b2.f51446g = true;
                    C4157a c4157a = new C4157a(c4158b2);
                    c4158b2.f51445f = c4157a;
                    c4158b2.f51442c.registerAudioDeviceCallback(c4157a, null);
                    C4158b c4158b3 = this.f47178g;
                    Intrinsics.checkNotNull(c4158b3);
                    c4158b3.getClass();
                    c4158b3.f51443d.add(this);
                }
            } else {
                g();
            }
        }
        boolean z6 = c4044d.f50691h;
        C4721b c4721b = this.f47174c;
        return z6 ? new C4665c(context, c4721b) : new C4663a(c4721b, this.f47176e, context);
    }

    public final void c() {
        try {
            InterfaceC4664b interfaceC4664b = this.f47177f;
            if (interfaceC4664b != null) {
                interfaceC4664b.dispose();
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            g();
            o();
            this.f47177f = null;
            throw th2;
        }
        g();
        o();
        this.f47177f = null;
        j jVar = this.f47173b;
        if (jVar != null) {
            jVar.a(null);
        }
        this.f47173b = null;
        j jVar2 = this.f47175d;
        if (jVar2 != null) {
            jVar2.a(null);
        }
        this.f47175d = null;
    }

    public final void d(io.flutter.plugin.common.a aVar) {
        InterfaceC4664b interfaceC4664b = this.f47177f;
        if (interfaceC4664b == null) {
            aVar.success(null);
            return;
        }
        Intrinsics.checkNotNull(interfaceC4664b);
        ArrayList a2 = interfaceC4664b.a();
        HashMap hashMap = new HashMap();
        hashMap.put("current", a2.get(0));
        hashMap.put("max", a2.get(1));
        aVar.success(hashMap);
    }

    public final void e(io.flutter.plugin.common.a aVar) {
        InterfaceC4664b interfaceC4664b = this.f47177f;
        aVar.success(Boolean.valueOf(interfaceC4664b != null ? interfaceC4664b.b() : false));
    }

    public final void f(io.flutter.plugin.common.a aVar) {
        InterfaceC4664b interfaceC4664b = this.f47177f;
        aVar.success(Boolean.valueOf(interfaceC4664b != null ? interfaceC4664b.d() : false));
    }

    public final void g() {
        C4158b c4158b;
        C4158b c4158b2 = this.f47178g;
        if (c4158b2 != null) {
            c4158b2.f51443d.remove(this);
        }
        if ((this.f47178g == null || !(!r0.f51443d.isEmpty())) && (c4158b = this.f47178g) != null) {
            AudioManager audioManager = c4158b.f51442c;
            if (audioManager.isBluetoothScoOn()) {
                audioManager.stopBluetoothSco();
            }
            C4157a c4157a = c4158b.f51445f;
            if (c4157a != null) {
                audioManager.unregisterAudioDeviceCallback(c4157a);
                c4158b.f51445f = null;
            }
            c4158b.f51443d.clear();
            if (c4158b.f51446g) {
                c4158b.f51440a.unregisterReceiver(c4158b);
                c4158b.f51446g = false;
            }
        }
    }

    public final void h(io.flutter.plugin.common.a aVar) {
        try {
            InterfaceC4664b interfaceC4664b = this.f47177f;
            if (interfaceC4664b != null) {
                interfaceC4664b.pause();
            }
            aVar.success(null);
        } catch (Exception e10) {
            aVar.error("record", e10.getMessage(), e10.getCause());
        }
    }

    public final void i(io.flutter.plugin.common.a aVar) {
        try {
            InterfaceC4664b interfaceC4664b = this.f47177f;
            if (interfaceC4664b != null) {
                interfaceC4664b.resume();
            }
            aVar.success(null);
        } catch (Exception e10) {
            aVar.error("record", e10.getMessage(), e10.getCause());
        }
    }

    public final void j(C4044d c4044d, io.flutter.plugin.common.a aVar) {
        try {
            InterfaceC4664b interfaceC4664b = this.f47177f;
            if (interfaceC4664b == null) {
                InterfaceC4664b b7 = b(c4044d);
                this.f47177f = b7;
                Intrinsics.checkNotNull(b7);
                b7.c(c4044d);
                aVar.success(null);
            } else {
                Intrinsics.checkNotNull(interfaceC4664b);
                if (interfaceC4664b.d()) {
                    InterfaceC4664b interfaceC4664b2 = this.f47177f;
                    Intrinsics.checkNotNull(interfaceC4664b2);
                    interfaceC4664b2.e(new C0124a(this, c4044d, aVar, 21));
                } else {
                    InterfaceC4664b interfaceC4664b3 = this.f47177f;
                    Intrinsics.checkNotNull(interfaceC4664b3);
                    interfaceC4664b3.c(c4044d);
                    aVar.success(null);
                }
            }
            m(c4044d);
        } catch (Exception e10) {
            aVar.error("record", e10.getMessage(), e10.getCause());
        }
    }

    public final void k(C4044d c4044d, io.flutter.plugin.common.a aVar) {
        j(c4044d, aVar);
    }

    public final void l(C4044d c4044d, io.flutter.plugin.common.a aVar) {
        if (c4044d.f50691h) {
            throw new Exception("Cannot stream audio while using the legacy recorder");
        }
        j(c4044d, aVar);
    }

    public final void m(C4044d c4044d) {
        u uVar = c4044d.f50692i;
        if (uVar != null) {
            Context context = this.f47172a;
            Intent intent = new Intent(context, (Class<?>) sg.a.class);
            intent.putExtra("title", uVar.f10138b);
            intent.putExtra(RemoteMessageConst.Notification.CONTENT, uVar.f10139c);
            context.startService(intent);
            this.f47179h = context.bindService(new Intent(context, (Class<?>) sg.a.class), this.f47180i, 1);
        }
    }

    public final void n(io.flutter.plugin.common.a aVar) {
        try {
            try {
                InterfaceC4664b interfaceC4664b = this.f47177f;
                if (interfaceC4664b == null) {
                    aVar.success(null);
                } else {
                    interfaceC4664b.e(new gh.c(aVar, 3));
                }
                o();
            } catch (Exception e10) {
                aVar.error("record", e10.getMessage(), e10.getCause());
                o();
            }
        } catch (Throwable th2) {
            o();
            throw th2;
        }
    }

    public final void o() {
        if (this.f47179h) {
            Fa.a aVar = this.f47180i;
            Context context = this.f47172a;
            context.unbindService(aVar);
            context.stopService(new Intent(context, (Class<?>) sg.a.class));
            this.f47179h = false;
        }
    }
}
