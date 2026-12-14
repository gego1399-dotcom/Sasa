package nc;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Iterator;
import java.util.TreeSet;

/* loaded from: classes3.dex */
public final class I0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f52347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0 f52348c;

    public /* synthetic */ I0(O0 o02, Bundle bundle, int i10) {
        this.f52346a = i10;
        this.f52347b = bundle;
        this.f52348c = o02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52346a) {
            case 0:
                O0 o02 = this.f52348c;
                o02.B();
                o02.C();
                Bundle bundle = this.f52347b;
                Preconditions.checkNotNull(bundle);
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                Preconditions.checkNotEmpty(string);
                Preconditions.checkNotEmpty(string2);
                Preconditions.checkNotNull(bundle.get(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                C4390i0 c4390i0 = (C4390i0) o02.f50144b;
                if (!c4390i0.f()) {
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52434o.b("Conditional property not set since app measurement is disabled");
                    break;
                } else {
                    zzpl zzplVar = new zzpl(bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP), bundle.get(AppMeasurementSdk.ConditionalUserProperty.VALUE), string, string2);
                    try {
                        K1 k12 = c4390i0.f52676j;
                        C4390i0.k(k12);
                        bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                        zzbh h02 = k12.h0(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS), string2, 0L, 0L, true);
                        C4390i0.k(k12);
                        bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                        zzbh h03 = k12.h0(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS), string2, 0L, 0L, true);
                        bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                        c4390i0.p().U(new zzah(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), string2, zzplVar, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), false, bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), h03, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), h02, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), k12.h0(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), string2, 0L, 0L, true)));
                        break;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
            case 1:
                O0 o03 = this.f52348c;
                o03.B();
                o03.C();
                Bundle bundle2 = this.f52347b;
                Preconditions.checkNotNull(bundle2);
                String checkNotEmpty = Preconditions.checkNotEmpty(bundle2.getString("name"));
                C4390i0 c4390i02 = (C4390i0) o03.f50144b;
                if (!c4390i02.f()) {
                    S s10 = c4390i02.f52673g;
                    C4390i0.m(s10);
                    s10.f52434o.b("Conditional property not cleared since app measurement is disabled");
                    break;
                } else {
                    zzpl zzplVar2 = new zzpl(0L, null, checkNotEmpty, "");
                    try {
                        K1 k13 = c4390i02.f52676j;
                        C4390i0.k(k13);
                        bundle2.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                        c4390i02.p().U(new zzah(bundle2.getString(HiAnalyticsConstant.BI_KEY_APP_ID), "", zzplVar2, bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), bundle2.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE), bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), null, bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), null, bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), k13.h0(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle2.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), "", bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), 0L, true)));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
            default:
                O0 o04 = this.f52348c;
                J0 j02 = o04.f52416w;
                C4390i0 c4390i03 = (C4390i0) o04.f50144b;
                Bundle bundle3 = this.f52347b;
                if (!bundle3.isEmpty()) {
                    Z z5 = c4390i03.f52672f;
                    K1 k14 = c4390i03.f52676j;
                    C4380f c4380f = c4390i03.f52671e;
                    S s11 = c4390i03.f52673g;
                    C4390i0.k(z5);
                    Bundle bundle4 = new Bundle(z5.f52555z.s());
                    for (String str : bundle3.keySet()) {
                        Object obj = bundle3.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            C4390i0.k(k14);
                            if (K1.M0(obj)) {
                                K1.T(j02, null, 27, null, null, 0);
                            }
                            C4390i0.m(s11);
                            s11.f52433l.d(str, obj, "Invalid default event parameter type. Name, value");
                        } else if (K1.e0(str)) {
                            C4390i0.m(s11);
                            s11.f52433l.c(str, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle4.remove(str);
                        } else {
                            C4390i0.k(k14);
                            c4380f.getClass();
                            if (k14.F(RemoteMessageConst.MessageBody.PARAM, str, ServiceStarter.ERROR_UNKNOWN, obj)) {
                                k14.S(str, bundle4, obj);
                            }
                        }
                    }
                    C4390i0.k(k14);
                    K1 k15 = ((C4390i0) c4380f.f50144b).f52676j;
                    C4390i0.k(k15);
                    int i10 = k15.k0(201500000) ? 100 : 25;
                    if (bundle4.size() > i10) {
                        Iterator it = new TreeSet(bundle4.keySet()).iterator();
                        int i11 = 0;
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            i11++;
                            if (i11 > i10) {
                                bundle4.remove(str2);
                            }
                        }
                        C4390i0.k(k14);
                        K1.T(j02, null, 26, null, null, 0);
                        C4390i0.m(s11);
                        s11.f52433l.b("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle3 = bundle4;
                }
                Z z6 = c4390i03.f52672f;
                C4390i0.k(z6);
                z6.f52555z.t(bundle3);
                c4390i03.p().G(bundle3);
                break;
        }
    }
}
