package C5;

import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import O4.H;
import O4.J;
import Rd.A0;
import androidx.room.I;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.protocol.User;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2588a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2589b;

    public /* synthetic */ g(String str, int i10) {
        this.f2588a = i10;
        this.f2589b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit onMethodCall$lambda$35;
        Unit onMethodCall$lambda$41;
        Unit onMethodCall$lambda$43;
        Unit onMethodCall$lambda$46;
        Unit onMethodCall$lambda$47;
        Unit onMethodCall$lambda$49;
        Unit onMethodCall$lambda$51;
        Unit onMethodCall$lambda$52;
        Unit onMethodCall$lambda$53;
        Unit onMethodCall$lambda$54;
        InterfaceC4645c p22;
        boolean z5;
        boolean z6;
        boolean z10;
        W4.o oVar;
        Boolean bool;
        J j10;
        Unit userId$lambda$0;
        Unit advertisingId$lambda$0;
        int i10 = this.f2588a;
        String str = this.f2589b;
        switch (i10) {
            case 0:
                onMethodCall$lambda$35 = BrazePlugin.onMethodCall$lambda$35(str, (BrazeUser) obj);
                return onMethodCall$lambda$35;
            case 1:
                onMethodCall$lambda$41 = BrazePlugin.onMethodCall$lambda$41(str, (BrazeUser) obj);
                return onMethodCall$lambda$41;
            case 2:
                onMethodCall$lambda$43 = BrazePlugin.onMethodCall$lambda$43(str, (BrazeUser) obj);
                return onMethodCall$lambda$43;
            case 3:
                onMethodCall$lambda$46 = BrazePlugin.onMethodCall$lambda$46(str, (BrazeUser) obj);
                return onMethodCall$lambda$46;
            case 4:
                onMethodCall$lambda$47 = BrazePlugin.onMethodCall$lambda$47(str, (BrazeUser) obj);
                return onMethodCall$lambda$47;
            case 5:
                onMethodCall$lambda$49 = BrazePlugin.onMethodCall$lambda$49(str, (BrazeUser) obj);
                return onMethodCall$lambda$49;
            case 6:
                onMethodCall$lambda$51 = BrazePlugin.onMethodCall$lambda$51(str, (BrazeUser) obj);
                return onMethodCall$lambda$51;
            case 7:
                onMethodCall$lambda$52 = BrazePlugin.onMethodCall$lambda$52(str, (BrazeUser) obj);
                return onMethodCall$lambda$52;
            case 8:
                onMethodCall$lambda$53 = BrazePlugin.onMethodCall$lambda$53(str, (BrazeUser) obj);
                return onMethodCall$lambda$53;
            case 9:
                onMethodCall$lambda$54 = BrazePlugin.onMethodCall$lambda$54(str, (BrazeUser) obj);
                return onMethodCall$lambda$54;
            case 10:
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                p22 = _connection.p2("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    p22.Z(1, str);
                    if (p22.l2()) {
                        z5 = false;
                        if (((int) p22.getLong(0)) != 0) {
                            z6 = true;
                            p22.close();
                            return Boolean.valueOf(z6);
                        }
                    } else {
                        z5 = false;
                    }
                    z6 = z5;
                    p22.close();
                    return Boolean.valueOf(z6);
                } finally {
                }
            case 11:
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                p22 = _connection2.p2("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                try {
                    p22.Z(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (p22.l2()) {
                        arrayList.add(p22.M1(0));
                    }
                    return arrayList;
                } finally {
                }
            case 12:
                InterfaceC4643a _connection3 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection3, "_connection");
                p22 = _connection3.p2("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    p22.Z(1, str);
                    if (p22.l2()) {
                        if (((int) p22.getLong(0)) != 0) {
                            z10 = true;
                            p22.close();
                            return Boolean.valueOf(z10);
                        }
                    }
                    z10 = false;
                    p22.close();
                    return Boolean.valueOf(z10);
                } finally {
                }
            case 13:
                InterfaceC4643a _connection4 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection4, "_connection");
                p22 = _connection4.p2("SELECT long_value FROM Preference where `key`=?");
                try {
                    p22.Z(1, str);
                    return (!p22.l2() || p22.isNull(0)) ? null : Long.valueOf(p22.getLong(0));
                } finally {
                }
            case 14:
                InterfaceC4643a _connection5 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection5, "_connection");
                p22 = _connection5.p2("DELETE FROM SystemIdInfo where work_spec_id=?");
                try {
                    p22.Z(1, str);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 15:
                InterfaceC4643a _connection6 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection6, "_connection");
                p22 = _connection6.p2("DELETE from WorkProgress where work_spec_id=?");
                try {
                    p22.Z(1, str);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 16:
                InterfaceC4643a _connection7 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection7, "_connection");
                p22 = _connection7.p2("SELECT * FROM workspec WHERE id=?");
                try {
                    p22.Z(1, str);
                    int x10 = Vb.c.x(p22, User.JsonKeys.ID);
                    int x11 = Vb.c.x(p22, "state");
                    int x12 = Vb.c.x(p22, "worker_class_name");
                    int x13 = Vb.c.x(p22, "input_merger_class_name");
                    int x14 = Vb.c.x(p22, "input");
                    int x15 = Vb.c.x(p22, "output");
                    int x16 = Vb.c.x(p22, "initial_delay");
                    int x17 = Vb.c.x(p22, "interval_duration");
                    int x18 = Vb.c.x(p22, "flex_duration");
                    int x19 = Vb.c.x(p22, "run_attempt_count");
                    int x20 = Vb.c.x(p22, "backoff_policy");
                    int x21 = Vb.c.x(p22, "backoff_delay_duration");
                    int x22 = Vb.c.x(p22, "last_enqueue_time");
                    int x23 = Vb.c.x(p22, "minimum_retention_duration");
                    int x24 = Vb.c.x(p22, "schedule_requested_at");
                    int x25 = Vb.c.x(p22, "run_in_foreground");
                    int x26 = Vb.c.x(p22, "out_of_quota_policy");
                    int x27 = Vb.c.x(p22, "period_count");
                    int x28 = Vb.c.x(p22, "generation");
                    int x29 = Vb.c.x(p22, "next_schedule_time_override");
                    int x30 = Vb.c.x(p22, "next_schedule_time_override_generation");
                    int x31 = Vb.c.x(p22, "stop_reason");
                    int x32 = Vb.c.x(p22, "trace_tag");
                    int x33 = Vb.c.x(p22, "backoff_on_system_interruptions");
                    int x34 = Vb.c.x(p22, "required_network_type");
                    int x35 = Vb.c.x(p22, "required_network_request");
                    int x36 = Vb.c.x(p22, "requires_charging");
                    int x37 = Vb.c.x(p22, "requires_device_idle");
                    int x38 = Vb.c.x(p22, "requires_battery_not_low");
                    int x39 = Vb.c.x(p22, "requires_storage_not_low");
                    int x40 = Vb.c.x(p22, "trigger_content_update_delay");
                    int x41 = Vb.c.x(p22, "trigger_max_content_delay");
                    int x42 = Vb.c.x(p22, "content_uri_triggers");
                    if (p22.l2()) {
                        String M1 = p22.M1(x10);
                        J m12 = I.m1((int) p22.getLong(x11));
                        String M12 = p22.M1(x12);
                        String M13 = p22.M1(x13);
                        byte[] blob = p22.getBlob(x14);
                        C0641h c0641h = C0641h.f11128b;
                        C0641h Z02 = I.Z0(blob);
                        C0641h Z03 = I.Z0(p22.getBlob(x15));
                        long j11 = p22.getLong(x16);
                        long j12 = p22.getLong(x17);
                        long j13 = p22.getLong(x18);
                        int i11 = (int) p22.getLong(x19);
                        EnumC0634a j14 = I.j1((int) p22.getLong(x20));
                        long j15 = p22.getLong(x21);
                        long j16 = p22.getLong(x22);
                        long j17 = p22.getLong(x23);
                        long j18 = p22.getLong(x24);
                        boolean z11 = ((int) p22.getLong(x25)) != 0;
                        H l12 = I.l1((int) p22.getLong(x26));
                        int i12 = (int) p22.getLong(x27);
                        int i13 = (int) p22.getLong(x28);
                        long j19 = p22.getLong(x29);
                        int i14 = (int) p22.getLong(x30);
                        int i15 = (int) p22.getLong(x31);
                        String M14 = p22.isNull(x32) ? null : p22.M1(x32);
                        Integer valueOf = p22.isNull(x33) ? null : Integer.valueOf((int) p22.getLong(x33));
                        if (valueOf != null) {
                            bool = Boolean.valueOf(valueOf.intValue() != 0);
                        } else {
                            bool = null;
                        }
                        oVar = new W4.o(M1, m12, M12, M13, Z02, Z03, j11, j12, j13, new C0638e(I.S1(p22.getBlob(x35)), I.k1((int) p22.getLong(x34)), ((int) p22.getLong(x36)) != 0, ((int) p22.getLong(x37)) != 0, ((int) p22.getLong(x38)) != 0, ((int) p22.getLong(x39)) != 0, p22.getLong(x40), p22.getLong(x41), I.N(p22.getBlob(x42))), i11, j14, j15, j16, j17, j18, z11, l12, i12, i13, j19, i14, i15, M14, bool);
                    } else {
                        oVar = null;
                    }
                    return oVar;
                } finally {
                }
            case 17:
                InterfaceC4643a _connection8 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection8, "_connection");
                p22 = _connection8.p2("SELECT state FROM workspec WHERE id=?");
                try {
                    p22.Z(1, str);
                    if (p22.l2()) {
                        Integer valueOf2 = p22.isNull(0) ? null : Integer.valueOf((int) p22.getLong(0));
                        if (valueOf2 != null) {
                            j10 = I.m1(valueOf2.intValue());
                            return j10;
                        }
                    }
                    j10 = null;
                    return j10;
                } finally {
                }
            case 18:
                InterfaceC4643a _connection9 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection9, "_connection");
                p22 = _connection9.p2("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    p22.Z(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (p22.l2()) {
                        arrayList2.add(p22.M1(0));
                    }
                    return arrayList2;
                } finally {
                }
            case 19:
                InterfaceC4643a _connection10 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection10, "_connection");
                p22 = _connection10.p2("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    p22.Z(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (p22.l2()) {
                        byte[] blob2 = p22.getBlob(0);
                        C0641h c0641h2 = C0641h.f11128b;
                        arrayList3.add(I.Z0(blob2));
                    }
                    return arrayList3;
                } finally {
                }
            case 20:
                InterfaceC4643a _connection11 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection11, "_connection");
                p22 = _connection11.p2("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    p22.Z(1, str);
                    p22.l2();
                    int y6 = A0.y(_connection11);
                    p22.close();
                    return Integer.valueOf(y6);
                } finally {
                }
            case 21:
                InterfaceC4643a _connection12 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection12, "_connection");
                p22 = _connection12.p2("DELETE FROM workspec WHERE id=?");
                try {
                    p22.Z(1, str);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 22:
                InterfaceC4643a _connection13 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection13, "_connection");
                p22 = _connection13.p2("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    p22.Z(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (p22.l2()) {
                        String id2 = p22.M1(0);
                        J m13 = I.m1((int) p22.getLong(1));
                        Intrinsics.d(id2, "id");
                        W4.n nVar = new W4.n();
                        nVar.f17580a = id2;
                        nVar.f17581b = m13;
                        arrayList4.add(nVar);
                    }
                    return arrayList4;
                } finally {
                }
            case 23:
                InterfaceC4643a _connection14 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection14, "_connection");
                p22 = _connection14.p2("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    p22.Z(1, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (p22.l2()) {
                        arrayList5.add(p22.M1(0));
                    }
                    return arrayList5;
                } finally {
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                InterfaceC4643a _connection15 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection15, "_connection");
                p22 = _connection15.p2("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    p22.Z(1, str);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                userId$lambda$0 = PerseusApp.setUserId$lambda$0(str, (PerseusParamsConfig) obj);
                return userId$lambda$0;
            default:
                advertisingId$lambda$0 = PerseusApp.setAdvertisingId$lambda$0(str, (PerseusParamsConfig) obj);
                return advertisingId$lambda$0;
        }
    }
}
