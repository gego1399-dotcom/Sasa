package P;

import A0.C0070n;
import F.T0;
import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import a0.AbstractC1050D;
import a0.C1049C;
import a0.EnumC1048B;
import a1.C1111k;
import a1.InterfaceC1098A;
import android.util.Log;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import io.sentry.protocol.User;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* renamed from: P.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0655c implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11782a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11783b;

    public /* synthetic */ C0655c(long j10, int i10) {
        this.f11782a = i10;
        this.f11783b = j10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10;
        int i11;
        Integer valueOf;
        Unit retentionTime$lambda$0;
        Unit retentionTime$lambda$02;
        int i12 = this.f11782a;
        long j10 = this.f11783b;
        switch (i12) {
            case 0:
                x0.c cVar = (x0.c) obj;
                float intBitsToFloat = Float.intBitsToFloat((int) (cVar.f57308a.d() >> 32)) / 2.0f;
                return cVar.a(new T0(intBitsToFloat, Hf.c.x(cVar, intBitsToFloat), new C0070n(j10, 5)));
            case 1:
                ((C1111k) ((InterfaceC1098A) obj)).s(AbstractC1050D.f19431c, new C1049C(N.f11676a, this.f11783b, EnumC1048B.f19422b, true));
                return Unit.INSTANCE;
            case 2:
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                InterfaceC4645c p22 = _connection.p2("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    p22.r(1, j10);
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
                        int i13 = x10;
                        ArrayList arrayList2 = arrayList;
                        O4.J m12 = androidx.room.I.m1((int) p22.getLong(x11));
                        String M12 = p22.M1(x12);
                        String M13 = p22.M1(x13);
                        byte[] blob = p22.getBlob(x14);
                        C0641h c0641h = C0641h.f11128b;
                        C0641h Z02 = androidx.room.I.Z0(blob);
                        C0641h Z03 = androidx.room.I.Z0(p22.getBlob(x15));
                        long j11 = p22.getLong(x16);
                        long j12 = p22.getLong(x17);
                        long j13 = p22.getLong(x18);
                        int i14 = (int) p22.getLong(x19);
                        EnumC0634a j14 = androidx.room.I.j1((int) p22.getLong(x20));
                        long j15 = p22.getLong(x21);
                        long j16 = p22.getLong(x22);
                        long j17 = p22.getLong(x23);
                        int i15 = x24;
                        long j18 = p22.getLong(i15);
                        int i16 = x22;
                        int i17 = x25;
                        int i18 = x23;
                        boolean z5 = ((int) p22.getLong(i17)) != 0;
                        int i19 = x26;
                        O4.H l12 = androidx.room.I.l1((int) p22.getLong(i19));
                        int i20 = x27;
                        int i21 = (int) p22.getLong(i20);
                        int i22 = x28;
                        int i23 = (int) p22.getLong(i22);
                        int i24 = x29;
                        long j19 = p22.getLong(i24);
                        int i25 = x30;
                        int i26 = (int) p22.getLong(i25);
                        int i27 = x31;
                        int i28 = (int) p22.getLong(i27);
                        int i29 = x32;
                        Boolean bool = null;
                        String M14 = p22.isNull(i29) ? null : p22.M1(i29);
                        int i30 = x33;
                        if (p22.isNull(i30)) {
                            i10 = i29;
                            i11 = i27;
                            valueOf = null;
                        } else {
                            i10 = i29;
                            i11 = i27;
                            valueOf = Integer.valueOf((int) p22.getLong(i30));
                        }
                        if (valueOf != null) {
                            bool = Boolean.valueOf(valueOf.intValue() != 0);
                        }
                        int i31 = x34;
                        Boolean bool2 = bool;
                        O4.z k12 = androidx.room.I.k1((int) p22.getLong(i31));
                        int i32 = x35;
                        X4.g S12 = androidx.room.I.S1(p22.getBlob(i32));
                        int i33 = x36;
                        boolean z6 = ((int) p22.getLong(i33)) != 0;
                        int i34 = x37;
                        boolean z10 = ((int) p22.getLong(i34)) != 0;
                        int i35 = x38;
                        boolean z11 = ((int) p22.getLong(i35)) != 0;
                        int i36 = x39;
                        int i37 = x40;
                        int i38 = x41;
                        x40 = i37;
                        int i39 = x42;
                        W4.o oVar = new W4.o(M1, m12, M12, M13, Z02, Z03, j11, j12, j13, new C0638e(S12, k12, z6, z10, z11, ((int) p22.getLong(i36)) != 0, p22.getLong(i37), p22.getLong(i38), androidx.room.I.N(p22.getBlob(i39))), i14, j14, j15, j16, j17, j18, z5, l12, i21, i23, j19, i26, i28, M14, bool2);
                        x42 = i39;
                        x41 = i38;
                        arrayList = arrayList2;
                        arrayList.add(oVar);
                        x22 = i16;
                        x24 = i15;
                        x34 = i31;
                        x36 = i33;
                        x38 = i35;
                        x39 = i36;
                        x37 = i34;
                        x23 = i18;
                        x25 = i17;
                        x26 = i19;
                        x27 = i20;
                        x28 = i22;
                        x29 = i24;
                        x30 = i25;
                        x31 = i11;
                        x32 = i10;
                        x33 = i30;
                        x35 = i32;
                        x10 = i13;
                    }
                    p22.close();
                    return arrayList;
                } catch (Throwable th2) {
                    p22.close();
                    throw th2;
                }
            case 3:
                return com.braze.requests.framework.b.b(j10, (com.braze.requests.framework.h) obj);
            case 4:
                return com.braze.requests.framework.g.b(j10, (com.braze.requests.framework.b) obj);
            case 5:
                retentionTime$lambda$0 = PerseusApp.setRetentionTime$lambda$0(j10, (PerseusParamsConfig) obj);
                return retentionTime$lambda$0;
            case 6:
                retentionTime$lambda$02 = DefaultPerseusConfigProvider.setRetentionTime$lambda$0(j10, (PerseusParamsConfig) obj);
                return retentionTime$lambda$02;
            case 7:
                if (Result.m72isFailureimpl(((Result) obj).getValue())) {
                    Log.e("PigeonProxyApiRegistrar", "Failed to remove Dart strong reference with identifier: " + j10);
                }
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(j10 - ((Long) obj).longValue() > 30000);
        }
    }
}
