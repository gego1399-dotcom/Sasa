package androidx.work.impl.foreground;

import O4.y;
import P4.w;
import U.l;
import V4.b;
import X4.k;
import Y4.a;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.A;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import md.K;

/* loaded from: classes3.dex */
public class SystemForegroundService extends A {

    /* renamed from: e, reason: collision with root package name */
    public static final String f22608e = y.d("SystemFgService");

    /* renamed from: b, reason: collision with root package name */
    public boolean f22609b;

    /* renamed from: c, reason: collision with root package name */
    public b f22610c;

    /* renamed from: d, reason: collision with root package name */
    public NotificationManager f22611d;

    public final void a() {
        this.f22611d = (NotificationManager) getApplicationContext().getSystemService(RemoteMessageConst.NOTIFICATION);
        b bVar = new b(getApplicationContext());
        this.f22610c = bVar;
        if (bVar.f16753i != null) {
            y.c().a(b.f16744j, "A callback already exists.");
        } else {
            bVar.f16753i = this;
        }
    }

    @Override // androidx.lifecycle.A, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.A, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f22610c.f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f22609b) {
            y.c().getClass();
            this.f22610c.f();
            a();
            this.f22609b = false;
        }
        if (intent == null) {
            return 3;
        }
        b bVar = this.f22610c;
        bVar.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            y c2 = y.c();
            Objects.toString(intent);
            c2.getClass();
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            a aVar = bVar.f16746b;
            K k10 = new K(14, bVar, stringExtra, false);
            aVar.getClass();
            ((Y4.b) aVar).f18632a.execute(k10);
            bVar.d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            bVar.d(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            y.c().getClass();
            SystemForegroundService systemForegroundService = bVar.f16753i;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f22609b = true;
            y.c().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i11);
            return 3;
        }
        y c4 = y.c();
        Objects.toString(intent);
        c4.getClass();
        String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
            return 3;
        }
        w wVar = bVar.f16745a;
        UUID id2 = UUID.fromString(stringExtra2);
        wVar.getClass();
        Intrinsics.d(id2, "id");
        O4.A a2 = wVar.f12331b.m;
        k kVar = ((Y4.b) wVar.f12333d).f18632a;
        Intrinsics.c(kVar, "getSerialTaskExecutor(...)");
        P4.y.q0(a2, "CancelWorkById", kVar, new l(6, wVar, id2));
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i10) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f22610c.g(i10, 2048);
    }

    public final void onTimeout(int i10, int i11) {
        this.f22610c.g(i10, i11);
    }
}
