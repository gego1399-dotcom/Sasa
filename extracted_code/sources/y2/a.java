package Y2;

import Fi.AbstractC0388m;
import S0.C0;
import Sh.h;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.CustomTabActivity;
import com.facebook.CustomTabMainActivity;
import com.google.android.gms.internal.measurement.C2117a2;
import dc.C2910g0;
import dc.C2912h0;
import dc.HandlerC2887F;
import g3.n;
import io.flutter.plugins.urllauncher.WebViewActivity;
import kotlin.jvm.internal.Intrinsics;
import nc.AbstractC4427z;
import nc.C4384g0;
import nc.C4390i0;
import nc.S;
import uh.C4954a;

/* loaded from: classes3.dex */
public final class a extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f18586c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18587a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f18588b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f18587a = i10;
        this.f18588b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f18587a) {
            case 0:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                ((C0) this.f18588b).g();
                return;
            case 1:
                String action = intent.getAction();
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    Bundle extras = intent.getExtras();
                    Boolean bool = Boolean.FALSE;
                    if (extras != null) {
                        bool = Boolean.valueOf(intent.getExtras().getBoolean("noConnectivity"));
                    }
                    C2910g0 c2910g0 = (C2910g0) this.f18588b;
                    boolean z5 = !bool.booleanValue();
                    synchronized (c2910g0) {
                        c2910g0.c(c2910g0.f42108k, z5);
                    }
                    return;
                }
                if (!"com.google.analytics.RADIO_POWERED".equals(action) || intent.hasExtra("Y2.a")) {
                    return;
                }
                C2910g0 c2910g02 = (C2910g0) this.f18588b;
                synchronized (c2910g02) {
                    if (!c2910g02.b()) {
                        C2912h0 c2912h0 = c2910g02.f42106i;
                        HandlerC2887F handlerC2887F = (HandlerC2887F) c2912h0.f42119b;
                        Object obj = C2910g0.f42097l;
                        handlerC2887F.removeMessages(1, obj);
                        handlerC2887F.sendMessage(((HandlerC2887F) c2912h0.f42119b).obtainMessage(1, obj));
                    }
                }
                return;
            case 2:
                if ("close action".equals(intent.getAction())) {
                    ((WebViewActivity) this.f18588b).finish();
                    return;
                }
                return;
            case 3:
                ((AbstractC0388m) this.f18588b).p();
                return;
            case 4:
                C4390i0 c4390i0 = (C4390i0) this.f18588b;
                if (intent == null) {
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52431j.b("App receiver called with null intent");
                    return;
                }
                String action2 = intent.getAction();
                if (action2 == null) {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52431j.b("App receiver called with null action");
                    return;
                }
                int hashCode = action2.hashCode();
                if (hashCode != -1928239649) {
                    if (hashCode == 1279883384 && action2.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                        S s11 = c4390i0.f52673g;
                        C4390i0.m(s11);
                        s11.f52434o.b("[sgtm] App Receiver notified batches are available");
                        C4384g0 c4384g0 = c4390i0.f52674h;
                        C4390i0.m(c4384g0);
                        c4384g0.K(new n(25, this));
                        return;
                    }
                } else if (action2.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                    C2117a2.a();
                    if (c4390i0.f52671e.M(null, AbstractC4427z.f52924P0)) {
                        S s12 = c4390i0.f52673g;
                        C4390i0.m(s12);
                        s12.f52434o.b("App receiver notified triggers are available");
                        C4384g0 c4384g02 = c4390i0.f52674h;
                        C4390i0.m(c4384g02);
                        c4384g02.K(new n(26, c4390i0));
                        return;
                    }
                    return;
                }
                S s13 = c4390i0.f52673g;
                C4390i0.m(s13);
                s13.f52431j.b("App receiver called with unknown action");
                return;
            case 5:
                Intrinsics.d(context, "context");
                Intrinsics.d(intent, "intent");
                int intExtra = intent.getIntExtra("status", -1);
                h hVar = (h) this.f18588b;
                String b7 = C4954a.b(intExtra);
                if (b7 != null) {
                    hVar.success(b7);
                    return;
                } else {
                    hVar.error("UNAVAILABLE", "Charging status unavailable", null);
                    return;
                }
            case 6:
                Intrinsics.d(context, "context");
                Intrinsics.d(intent, "intent");
                ((CustomTabActivity) this.f18588b).finish();
                return;
            default:
                Intrinsics.d(context, "context");
                Intrinsics.d(intent, "intent");
                CustomTabMainActivity customTabMainActivity = (CustomTabMainActivity) this.f18588b;
                Intent intent2 = new Intent(customTabMainActivity, (Class<?>) CustomTabMainActivity.class);
                intent2.setAction(CustomTabMainActivity.f26757h);
                String str = CustomTabMainActivity.f26755f;
                intent2.putExtra(str, intent.getStringExtra(str));
                intent2.addFlags(603979776);
                customTabMainActivity.startActivity(intent2);
                return;
        }
    }

    public /* synthetic */ a(boolean z5, int i10, Object obj) {
        this.f18587a = i10;
        this.f18588b = obj;
    }

    public a(C4954a c4954a, h hVar) {
        this.f18587a = 5;
        this.f18588b = hVar;
    }
}
