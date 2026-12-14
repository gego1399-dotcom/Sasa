package W4;

import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import O4.H;
import O4.J;
import O4.z;
import androidx.room.I;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17607b;

    public /* synthetic */ q(int i10, int i11) {
        this.f17606a = i11;
        this.f17607b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10;
        int i11;
        Integer valueOf;
        List hitEvents$lambda$0;
        int i12 = this.f17606a;
        int i13 = this.f17607b;
        switch (i12) {
            case 0:
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                InterfaceC4645c p22 = _connection.p2("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
                try {
                    p22.r(1, i13);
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
                    ArrayList arrayList = new ArrayList();
                    while (p22.l2()) {
                        String M1 = p22.M1(x10);
                        ArrayList arrayList2 = arrayList;
                        int i14 = x10;
                        J m12 = I.m1((int) p22.getLong(x11));
                        String M12 = p22.M1(x12);
                        String M13 = p22.M1(x13);
                        byte[] blob = p22.getBlob(x14);
                        C0641h c0641h = C0641h.f11128b;
                        C0641h Z02 = I.Z0(blob);
                        C0641h Z03 = I.Z0(p22.getBlob(x15));
                        long j10 = p22.getLong(x16);
                        long j11 = p22.getLong(x17);
                        long j12 = p22.getLong(x18);
                        int i15 = (int) p22.getLong(x19);
                        EnumC0634a j13 = I.j1((int) p22.getLong(x20));
                        long j14 = p22.getLong(x21);
                        long j15 = p22.getLong(x22);
                        long j16 = p22.getLong(x23);
                        int i16 = x24;
                        long j17 = p22.getLong(i16);
                        int i17 = x23;
                        int i18 = x25;
                        boolean z5 = ((int) p22.getLong(i18)) != 0;
                        int i19 = x26;
                        H l12 = I.l1((int) p22.getLong(i19));
                        int i20 = x11;
                        int i21 = x27;
                        int i22 = x12;
                        int i23 = (int) p22.getLong(i21);
                        int i24 = x28;
                        int i25 = (int) p22.getLong(i24);
                        int i26 = x29;
                        long j18 = p22.getLong(i26);
                        int i27 = x30;
                        int i28 = (int) p22.getLong(i27);
                        int i29 = x31;
                        int i30 = (int) p22.getLong(i29);
                        int i31 = x32;
                        Boolean bool = null;
                        String M14 = p22.isNull(i31) ? null : p22.M1(i31);
                        int i32 = x33;
                        if (p22.isNull(i32)) {
                            i10 = i31;
                            i11 = i29;
                            valueOf = null;
                        } else {
                            i10 = i31;
                            i11 = i29;
                            valueOf = Integer.valueOf((int) p22.getLong(i32));
                        }
                        if (valueOf != null) {
                            bool = Boolean.valueOf(valueOf.intValue() != 0);
                        }
                        int i33 = x34;
                        Boolean bool2 = bool;
                        z k12 = I.k1((int) p22.getLong(i33));
                        int i34 = x35;
                        X4.g S12 = I.S1(p22.getBlob(i34));
                        int i35 = x36;
                        boolean z6 = ((int) p22.getLong(i35)) != 0;
                        int i36 = x37;
                        boolean z10 = ((int) p22.getLong(i36)) != 0;
                        int i37 = x38;
                        boolean z11 = ((int) p22.getLong(i37)) != 0;
                        x38 = i37;
                        int i38 = x39;
                        int i39 = x40;
                        int i40 = x41;
                        x40 = i39;
                        int i41 = x42;
                        o oVar = new o(M1, m12, M12, M13, Z02, Z03, j10, j11, j12, new C0638e(S12, k12, z6, z10, z11, ((int) p22.getLong(i38)) != 0, p22.getLong(i39), p22.getLong(i40), I.N(p22.getBlob(i41))), i15, j13, j14, j15, j16, j17, z5, l12, i23, i25, j18, i28, i30, M14, bool2);
                        x42 = i41;
                        x41 = i40;
                        arrayList = arrayList2;
                        arrayList.add(oVar);
                        x39 = i38;
                        x23 = i17;
                        x24 = i16;
                        x25 = i18;
                        x26 = i19;
                        x11 = i20;
                        x29 = i26;
                        x30 = i27;
                        x31 = i11;
                        x32 = i10;
                        x33 = i32;
                        x34 = i33;
                        x28 = i24;
                        x36 = i35;
                        x35 = i34;
                        x37 = i36;
                        x12 = i22;
                        x10 = i14;
                        x27 = i21;
                    }
                    p22.close();
                    return arrayList;
                } catch (Throwable th2) {
                    p22.close();
                    throw th2;
                }
            default:
                hitEvents$lambda$0 = CachedHitEventsDao_Impl.getHitEvents$lambda$0("SELECT * FROM tracking_perseus_events ORDER BY priority ASC, timestamp DESC LIMIT ?", i13, (InterfaceC4643a) obj);
                return hitEvents$lambda$0;
        }
    }
}
