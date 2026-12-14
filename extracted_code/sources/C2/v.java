package C2;

import K2.C0537b;
import K2.C0540e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import io.sentry.android.core.D0;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import ug.C4943o;
import ug.EnumC4941m;
import ug.v0;
import y2.C5290c;

/* loaded from: classes.dex */
public final class v extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static v f2381c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2382a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2383b;

    public /* synthetic */ v(int i10, Object obj) {
        this.f2382a = i10;
        this.f2383b = obj;
    }

    public void finalize() {
        switch (this.f2382a) {
            case 2:
                C5290c a2 = C5290c.a((Context) this.f2383b);
                Intrinsics.c(a2, "getInstance(applicationContext)");
                a2.d(this);
                break;
            default:
                super.finalize();
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle bundleExtra;
        Set<String> set;
        switch (this.f2382a) {
            case 0:
                ((w) this.f2383b).f2385a.execute(new A2.j(context, 3, this));
                break;
            case 1:
                if (!isInitialStickyBroadcast()) {
                    C0540e c0540e = (C0540e) this.f2383b;
                    c0540e.a(C0537b.b(context, intent, c0540e.f8985i, c0540e.f8984h));
                    break;
                }
                break;
            case 2:
                za.j jVar = new za.j(context, (String) null);
                String j10 = Intrinsics.j(intent == null ? null : intent.getStringExtra("event_name"), "bf_");
                if (intent == null) {
                    bundleExtra = null;
                    set = null;
                } else {
                    bundleExtra = intent.getBundleExtra("event_args");
                    set = null;
                }
                Bundle bundle = new Bundle();
                if (bundleExtra != null) {
                    set = bundleExtra.keySet();
                }
                if (set != null) {
                    for (String key : set) {
                        Intrinsics.c(key, "key");
                        bundle.putString(new Regex("[ -]*$").d(new Regex("^[ -]*").d(new Regex("[^0-9a-zA-Z _-]").d(key, "-"), ""), ""), (String) bundleExtra.get(key));
                    }
                }
                HashSet hashSet = ya.o.f58431a;
                if (ya.E.a()) {
                    jVar.a(j10, null, bundle, false, Ha.d.b());
                    break;
                }
                break;
            case 3:
                Intrinsics.d(context, "context");
                Intrinsics.d(intent, "intent");
                U4.a aVar = (U4.a) this.f2383b;
                switch (aVar.f16081g) {
                    case 0:
                        String action = intent.getAction();
                        if (action != null) {
                            O4.y c2 = O4.y.c();
                            String str = U4.b.f16082a;
                            c2.getClass();
                            switch (action.hashCode()) {
                                case -1886648615:
                                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                        aVar.b(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case -54942926:
                                    if (action.equals("android.os.action.DISCHARGING")) {
                                        aVar.b(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case 948344062:
                                    if (action.equals("android.os.action.CHARGING")) {
                                        aVar.b(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                                case 1019184907:
                                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                        aVar.b(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 1:
                        if (intent.getAction() != null) {
                            O4.y c4 = O4.y.c();
                            String str2 = U4.c.f16083a;
                            intent.getAction();
                            c4.getClass();
                            String action2 = intent.getAction();
                            if (action2 != null) {
                                int hashCode = action2.hashCode();
                                if (hashCode != -1980154005) {
                                    if (hashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                        aVar.b(Boolean.FALSE);
                                        break;
                                    }
                                } else if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    aVar.b(Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (intent.getAction() != null) {
                            O4.y c10 = O4.y.c();
                            int i10 = U4.i.f16096a;
                            intent.getAction();
                            c10.getClass();
                            String action3 = intent.getAction();
                            if (action3 != null) {
                                int hashCode2 = action3.hashCode();
                                if (hashCode2 != -1181163412) {
                                    if (hashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                        aVar.b(Boolean.TRUE);
                                        break;
                                    }
                                } else if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    aVar.b(Boolean.FALSE);
                                    break;
                                }
                            }
                        }
                        break;
                }
            default:
                Intrinsics.d(context, "context");
                Intrinsics.d(intent, "intent");
                if (Intrinsics.areEqual(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED")) {
                    Handler handler = ((v0) this.f2383b).f55794g;
                    if (handler != null) {
                        handler.post(new D0(11, (v0) this.f2383b));
                        break;
                    }
                } else if (Intrinsics.areEqual(intent.getAction(), "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                    C4943o d7 = ug.S.d(intent);
                    if (d7 == null) {
                        ug.T.c("No device found in ACTION_BOND_STATE_CHANGED intent");
                        break;
                    } else {
                        int b7 = d7.b();
                        if (b7 != Integer.MIN_VALUE) {
                            switch (b7) {
                                case 10:
                                    EnumC4941m enumC4941m = ug.T.f55596a;
                                    ug.T.c(d7.a().getAddress() + " BOND_NONE");
                                    v0 v0Var = (v0) this.f2383b;
                                    String address = d7.a().getAddress();
                                    Intrinsics.c(address, "getAddress(...)");
                                    int i11 = v0.f55782F;
                                    v0Var.g(address, null, false);
                                    break;
                                case 11:
                                    EnumC4941m enumC4941m2 = ug.T.f55596a;
                                    ug.T.d(d7.a().getAddress() + " BOND_BONDING");
                                    break;
                                case 12:
                                    v0 v0Var2 = (v0) this.f2383b;
                                    String address2 = d7.a().getAddress();
                                    Intrinsics.c(address2, "getAddress(...)");
                                    int i12 = v0.f55782F;
                                    v0Var2.g(address2, null, true);
                                    break;
                            }
                        } else {
                            v0 v0Var3 = (v0) this.f2383b;
                            String address3 = d7.a().getAddress();
                            Intrinsics.c(address3, "getAddress(...)");
                            int i13 = v0.f55782F;
                            v0Var3.g(address3, "Failed to Pair", false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public v(Context context) {
        this.f2382a = 2;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.c(applicationContext, "context.applicationContext");
        this.f2383b = applicationContext;
    }
}
