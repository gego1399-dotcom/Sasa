package He;

import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import Rd.A0;
import android.util.Log;
import b2.C1439b;
import com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource;
import com.deliveryhero.adtechsdk.data.repository.JavaScriptSandboxProviderAdapter;
import com.deliveryhero.adtechsdk.di.ServiceLocator;
import com.deliveryhero.adtechsdk.di.Services;
import com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory;
import com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository;
import com.deliveryhero.adtechsdk.domain.repository.OpenMeasurementRepository;
import com.deliveryhero.adtechsdk.domain.usecase.AddFriendlyObstructionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.CreateOpenMeasurementSessionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetCreativesUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetFriendlyObstructionsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.GetSettingsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.RemoveAllGlobalFriendlyObstructionsUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.RemoveFriendlyObstructionUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.SendDebuggerMessageUseCase;
import com.deliveryhero.adtechsdk.domain.usecase.UpdateSettingsUseCase;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpUrlFactory;
import com.deliveryhero.adtechsdk.infrastructure.util.MainLooperTaskRunner;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.protocol.User;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import xj.C5226j;

/* renamed from: He.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0436q implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6489a;

    public /* synthetic */ C0436q(int i10) {
        this.f6489a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC4645c p22;
        Integer valueOf;
        Boolean bool;
        Integer valueOf2;
        Boolean bool2;
        boolean z5;
        Integer valueOf3;
        Boolean bool3;
        MainLooperTaskRunner registerServices$lambda$1;
        JavaScriptSandboxProviderAdapter registerServices$lambda$21;
        HttpUrlFactory registerServices$lambda$2;
        OpenMeasurementRepository registerServices$lambda$22;
        DebuggerRepository registerServices$lambda$23;
        AddFriendlyObstructionUseCase registerServices$lambda$24;
        CreateOpenMeasurementSessionUseCase registerServices$lambda$25;
        FireTrackingUseCase registerServices$lambda$26;
        GetCreativesUseCase registerServices$lambda$27;
        GetCreativesFromJsonUseCase registerServices$lambda$28;
        GetFriendlyObstructionsUseCase registerServices$lambda$29;
        OmJsSdkDataSource registerServices$lambda$11;
        GetSettingsUseCase registerServices$lambda$30;
        RemoveFriendlyObstructionUseCase registerServices$lambda$31;
        HttpClient registerServices$lambda$3;
        RemoveAllGlobalFriendlyObstructionsUseCase registerServices$lambda$32;
        UpdateSettingsUseCase registerServices$lambda$33;
        SendDebuggerMessageUseCase registerServices$lambda$34;
        ProcessorFactory registerServices$lambda$4;
        switch (this.f6489a) {
            case 0:
                C1439b ex = (C1439b) obj;
                Intrinsics.d(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ex);
                return Ke.j.f9161b;
            case 1:
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                p22 = _connection.p2("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (p22.l2()) {
                        arrayList.add(p22.M1(0));
                    }
                    return arrayList;
                } finally {
                }
            case 2:
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                p22 = _connection2.p2("DELETE FROM WorkProgress");
                try {
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 3:
                InterfaceC4643a _connection3 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection3, "_connection");
                p22 = _connection3.p2("SELECT * FROM workspec WHERE state=1");
                try {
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
                    ArrayList arrayList2 = new ArrayList();
                    while (p22.l2()) {
                        String M1 = p22.M1(x10);
                        int i10 = x23;
                        int i11 = x22;
                        O4.J m12 = androidx.room.I.m1((int) p22.getLong(x11));
                        String M12 = p22.M1(x12);
                        String M13 = p22.M1(x13);
                        byte[] blob = p22.getBlob(x14);
                        C0641h c0641h = C0641h.f11128b;
                        C0641h Z02 = androidx.room.I.Z0(blob);
                        C0641h Z03 = androidx.room.I.Z0(p22.getBlob(x15));
                        long j10 = p22.getLong(x16);
                        long j11 = p22.getLong(x17);
                        long j12 = p22.getLong(x18);
                        int i12 = (int) p22.getLong(x19);
                        int i13 = x13;
                        int i14 = x12;
                        EnumC0634a j13 = androidx.room.I.j1((int) p22.getLong(x20));
                        long j14 = p22.getLong(x21);
                        long j15 = p22.getLong(i11);
                        long j16 = p22.getLong(i10);
                        int i15 = x24;
                        long j17 = p22.getLong(i15);
                        x24 = i15;
                        int i16 = x25;
                        int i17 = x11;
                        boolean z6 = ((int) p22.getLong(i16)) != 0;
                        int i18 = x26;
                        int i19 = x10;
                        O4.H l12 = androidx.room.I.l1((int) p22.getLong(i18));
                        int i20 = x27;
                        int i21 = (int) p22.getLong(i20);
                        int i22 = x28;
                        int i23 = (int) p22.getLong(i22);
                        int i24 = x29;
                        long j18 = p22.getLong(i24);
                        int i25 = x30;
                        int i26 = (int) p22.getLong(i25);
                        x30 = i25;
                        int i27 = x31;
                        int i28 = (int) p22.getLong(i27);
                        int i29 = x32;
                        String M14 = p22.isNull(i29) ? null : p22.M1(i29);
                        int i30 = x33;
                        if (p22.isNull(i30)) {
                            x32 = i29;
                            x31 = i27;
                            valueOf = null;
                        } else {
                            x32 = i29;
                            x31 = i27;
                            valueOf = Integer.valueOf((int) p22.getLong(i30));
                        }
                        if (valueOf != null) {
                            bool = Boolean.valueOf(valueOf.intValue() != 0);
                        } else {
                            bool = null;
                        }
                        int i31 = x34;
                        O4.z k12 = androidx.room.I.k1((int) p22.getLong(i31));
                        int i32 = x35;
                        X4.g S12 = androidx.room.I.S1(p22.getBlob(i32));
                        int i33 = x36;
                        boolean z10 = ((int) p22.getLong(i33)) != 0;
                        int i34 = x37;
                        boolean z11 = ((int) p22.getLong(i34)) != 0;
                        int i35 = x38;
                        boolean z12 = ((int) p22.getLong(i35)) != 0;
                        x38 = i35;
                        int i36 = x39;
                        int i37 = x40;
                        int i38 = x41;
                        x40 = i37;
                        int i39 = x42;
                        arrayList2.add(new W4.o(M1, m12, M12, M13, Z02, Z03, j10, j11, j12, new C0638e(S12, k12, z10, z11, z12, ((int) p22.getLong(i36)) != 0, p22.getLong(i37), p22.getLong(i38), androidx.room.I.N(p22.getBlob(i39))), i12, j13, j14, j15, j16, j17, z6, l12, i21, i23, j18, i26, i28, M14, bool));
                        x37 = i34;
                        x10 = i19;
                        x26 = i18;
                        x27 = i20;
                        x28 = i22;
                        x29 = i24;
                        x33 = i30;
                        x34 = i31;
                        x35 = i32;
                        x36 = i33;
                        x42 = i39;
                        x41 = i38;
                        x39 = i36;
                        x12 = i14;
                        x11 = i17;
                        x22 = i11;
                        x23 = i10;
                        x13 = i13;
                        x25 = i16;
                    }
                    return arrayList2;
                } finally {
                }
            case 4:
                InterfaceC4643a _connection4 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection4, "_connection");
                p22 = _connection4.p2("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
                try {
                    int x43 = Vb.c.x(p22, User.JsonKeys.ID);
                    int x44 = Vb.c.x(p22, "state");
                    int x45 = Vb.c.x(p22, "worker_class_name");
                    int x46 = Vb.c.x(p22, "input_merger_class_name");
                    int x47 = Vb.c.x(p22, "input");
                    int x48 = Vb.c.x(p22, "output");
                    int x49 = Vb.c.x(p22, "initial_delay");
                    int x50 = Vb.c.x(p22, "interval_duration");
                    int x51 = Vb.c.x(p22, "flex_duration");
                    int x52 = Vb.c.x(p22, "run_attempt_count");
                    int x53 = Vb.c.x(p22, "backoff_policy");
                    int x54 = Vb.c.x(p22, "backoff_delay_duration");
                    int x55 = Vb.c.x(p22, "last_enqueue_time");
                    int x56 = Vb.c.x(p22, "minimum_retention_duration");
                    int x57 = Vb.c.x(p22, "schedule_requested_at");
                    int x58 = Vb.c.x(p22, "run_in_foreground");
                    int x59 = Vb.c.x(p22, "out_of_quota_policy");
                    int x60 = Vb.c.x(p22, "period_count");
                    int x61 = Vb.c.x(p22, "generation");
                    int x62 = Vb.c.x(p22, "next_schedule_time_override");
                    int x63 = Vb.c.x(p22, "next_schedule_time_override_generation");
                    int x64 = Vb.c.x(p22, "stop_reason");
                    int x65 = Vb.c.x(p22, "trace_tag");
                    int x66 = Vb.c.x(p22, "backoff_on_system_interruptions");
                    int x67 = Vb.c.x(p22, "required_network_type");
                    int x68 = Vb.c.x(p22, "required_network_request");
                    int x69 = Vb.c.x(p22, "requires_charging");
                    int x70 = Vb.c.x(p22, "requires_device_idle");
                    int x71 = Vb.c.x(p22, "requires_battery_not_low");
                    int x72 = Vb.c.x(p22, "requires_storage_not_low");
                    int x73 = Vb.c.x(p22, "trigger_content_update_delay");
                    int x74 = Vb.c.x(p22, "trigger_max_content_delay");
                    int x75 = Vb.c.x(p22, "content_uri_triggers");
                    ArrayList arrayList3 = new ArrayList();
                    while (p22.l2()) {
                        String M15 = p22.M1(x43);
                        int i40 = x56;
                        int i41 = x55;
                        O4.J m13 = androidx.room.I.m1((int) p22.getLong(x44));
                        String M16 = p22.M1(x45);
                        String M17 = p22.M1(x46);
                        byte[] blob2 = p22.getBlob(x47);
                        C0641h c0641h2 = C0641h.f11128b;
                        C0641h Z04 = androidx.room.I.Z0(blob2);
                        C0641h Z05 = androidx.room.I.Z0(p22.getBlob(x48));
                        long j19 = p22.getLong(x49);
                        long j20 = p22.getLong(x50);
                        long j21 = p22.getLong(x51);
                        int i42 = (int) p22.getLong(x52);
                        int i43 = x46;
                        int i44 = x45;
                        EnumC0634a j110 = androidx.room.I.j1((int) p22.getLong(x53));
                        long j22 = p22.getLong(x54);
                        long j23 = p22.getLong(i41);
                        long j24 = p22.getLong(i40);
                        int i45 = x57;
                        long j25 = p22.getLong(i45);
                        int i46 = x44;
                        int i47 = x58;
                        boolean z13 = ((int) p22.getLong(i47)) != 0;
                        int i48 = x59;
                        int i49 = x43;
                        O4.H l13 = androidx.room.I.l1((int) p22.getLong(i48));
                        x58 = i47;
                        int i50 = x60;
                        int i51 = (int) p22.getLong(i50);
                        x60 = i50;
                        int i52 = x61;
                        int i53 = (int) p22.getLong(i52);
                        int i54 = x62;
                        long j26 = p22.getLong(i54);
                        int i55 = x63;
                        int i56 = (int) p22.getLong(i55);
                        x63 = i55;
                        int i57 = x64;
                        int i58 = (int) p22.getLong(i57);
                        int i59 = x65;
                        String M18 = p22.isNull(i59) ? null : p22.M1(i59);
                        int i60 = x66;
                        if (p22.isNull(i60)) {
                            x65 = i59;
                            x64 = i57;
                            valueOf2 = null;
                        } else {
                            x65 = i59;
                            x64 = i57;
                            valueOf2 = Integer.valueOf((int) p22.getLong(i60));
                        }
                        if (valueOf2 != null) {
                            bool2 = Boolean.valueOf(valueOf2.intValue() != 0);
                        } else {
                            bool2 = null;
                        }
                        int i61 = x67;
                        O4.z k13 = androidx.room.I.k1((int) p22.getLong(i61));
                        int i62 = x68;
                        X4.g S13 = androidx.room.I.S1(p22.getBlob(i62));
                        int i63 = x69;
                        boolean z14 = ((int) p22.getLong(i63)) != 0;
                        int i64 = x70;
                        boolean z15 = ((int) p22.getLong(i64)) != 0;
                        int i65 = x71;
                        boolean z16 = ((int) p22.getLong(i65)) != 0;
                        x71 = i65;
                        int i66 = x72;
                        int i67 = x73;
                        int i68 = x74;
                        x73 = i67;
                        int i69 = x75;
                        arrayList3.add(new W4.o(M15, m13, M16, M17, Z04, Z05, j19, j20, j21, new C0638e(S13, k13, z14, z15, z16, ((int) p22.getLong(i66)) != 0, p22.getLong(i67), p22.getLong(i68), androidx.room.I.N(p22.getBlob(i69))), i42, j110, j22, j23, j24, j25, z13, l13, i51, i53, j26, i56, i58, M18, bool2));
                        x70 = i64;
                        x43 = i49;
                        x59 = i48;
                        x61 = i52;
                        x62 = i54;
                        x66 = i60;
                        x67 = i61;
                        x68 = i62;
                        x69 = i63;
                        x75 = i69;
                        x74 = i68;
                        x72 = i66;
                        x56 = i40;
                        x45 = i44;
                        x46 = i43;
                        x44 = i46;
                        x57 = i45;
                        x55 = i41;
                    }
                    return arrayList3;
                } finally {
                }
            case 5:
                InterfaceC4643a _connection5 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection5, "_connection");
                p22 = _connection5.p2("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                try {
                    if (p22.l2()) {
                        z5 = ((int) p22.getLong(0)) != 0;
                    } else {
                        z5 = false;
                    }
                    p22.close();
                    return Boolean.valueOf(z5);
                } finally {
                }
            case 6:
                InterfaceC4643a _connection6 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection6, "_connection");
                p22 = _connection6.p2("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
                try {
                    p22.r(1, 200);
                    int x76 = Vb.c.x(p22, User.JsonKeys.ID);
                    int x77 = Vb.c.x(p22, "state");
                    int x78 = Vb.c.x(p22, "worker_class_name");
                    int x79 = Vb.c.x(p22, "input_merger_class_name");
                    int x80 = Vb.c.x(p22, "input");
                    int x81 = Vb.c.x(p22, "output");
                    int x82 = Vb.c.x(p22, "initial_delay");
                    int x83 = Vb.c.x(p22, "interval_duration");
                    int x84 = Vb.c.x(p22, "flex_duration");
                    int x85 = Vb.c.x(p22, "run_attempt_count");
                    int x86 = Vb.c.x(p22, "backoff_policy");
                    int x87 = Vb.c.x(p22, "backoff_delay_duration");
                    int x88 = Vb.c.x(p22, "last_enqueue_time");
                    int x89 = Vb.c.x(p22, "minimum_retention_duration");
                    int x90 = Vb.c.x(p22, "schedule_requested_at");
                    int x91 = Vb.c.x(p22, "run_in_foreground");
                    int x92 = Vb.c.x(p22, "out_of_quota_policy");
                    int x93 = Vb.c.x(p22, "period_count");
                    int x94 = Vb.c.x(p22, "generation");
                    int x95 = Vb.c.x(p22, "next_schedule_time_override");
                    int x96 = Vb.c.x(p22, "next_schedule_time_override_generation");
                    int x97 = Vb.c.x(p22, "stop_reason");
                    int x98 = Vb.c.x(p22, "trace_tag");
                    int x99 = Vb.c.x(p22, "backoff_on_system_interruptions");
                    int x100 = Vb.c.x(p22, "required_network_type");
                    int x101 = Vb.c.x(p22, "required_network_request");
                    int x102 = Vb.c.x(p22, "requires_charging");
                    int x103 = Vb.c.x(p22, "requires_device_idle");
                    int x104 = Vb.c.x(p22, "requires_battery_not_low");
                    int x105 = Vb.c.x(p22, "requires_storage_not_low");
                    int x106 = Vb.c.x(p22, "trigger_content_update_delay");
                    int x107 = Vb.c.x(p22, "trigger_max_content_delay");
                    int x108 = Vb.c.x(p22, "content_uri_triggers");
                    ArrayList arrayList4 = new ArrayList();
                    while (p22.l2()) {
                        String M19 = p22.M1(x76);
                        int i70 = x88;
                        int i71 = x89;
                        O4.J m14 = androidx.room.I.m1((int) p22.getLong(x77));
                        String M110 = p22.M1(x78);
                        String M111 = p22.M1(x79);
                        byte[] blob3 = p22.getBlob(x80);
                        C0641h c0641h3 = C0641h.f11128b;
                        C0641h Z06 = androidx.room.I.Z0(blob3);
                        C0641h Z07 = androidx.room.I.Z0(p22.getBlob(x81));
                        long j27 = p22.getLong(x82);
                        long j28 = p22.getLong(x83);
                        long j29 = p22.getLong(x84);
                        int i72 = (int) p22.getLong(x85);
                        int i73 = x79;
                        int i74 = x78;
                        EnumC0634a j111 = androidx.room.I.j1((int) p22.getLong(x86));
                        long j30 = p22.getLong(x87);
                        long j31 = p22.getLong(i70);
                        long j32 = p22.getLong(i71);
                        int i75 = x90;
                        long j33 = p22.getLong(i75);
                        int i76 = x77;
                        int i77 = x91;
                        boolean z17 = ((int) p22.getLong(i77)) != 0;
                        int i78 = x92;
                        int i79 = x76;
                        O4.H l14 = androidx.room.I.l1((int) p22.getLong(i78));
                        x91 = i77;
                        int i80 = x93;
                        int i81 = (int) p22.getLong(i80);
                        x93 = i80;
                        int i82 = x94;
                        int i83 = (int) p22.getLong(i82);
                        int i84 = x95;
                        long j34 = p22.getLong(i84);
                        int i85 = x96;
                        int i86 = (int) p22.getLong(i85);
                        x96 = i85;
                        int i87 = x97;
                        int i88 = (int) p22.getLong(i87);
                        int i89 = x98;
                        String M112 = p22.isNull(i89) ? null : p22.M1(i89);
                        int i90 = x99;
                        if (p22.isNull(i90)) {
                            x98 = i89;
                            x97 = i87;
                            valueOf3 = null;
                        } else {
                            x98 = i89;
                            x97 = i87;
                            valueOf3 = Integer.valueOf((int) p22.getLong(i90));
                        }
                        if (valueOf3 != null) {
                            bool3 = Boolean.valueOf(valueOf3.intValue() != 0);
                        } else {
                            bool3 = null;
                        }
                        int i91 = x100;
                        O4.z k14 = androidx.room.I.k1((int) p22.getLong(i91));
                        int i92 = x101;
                        X4.g S14 = androidx.room.I.S1(p22.getBlob(i92));
                        int i93 = x102;
                        boolean z18 = ((int) p22.getLong(i93)) != 0;
                        int i94 = x103;
                        boolean z19 = ((int) p22.getLong(i94)) != 0;
                        int i95 = x104;
                        boolean z20 = ((int) p22.getLong(i95)) != 0;
                        x104 = i95;
                        int i96 = x105;
                        int i97 = x106;
                        int i98 = x107;
                        x106 = i97;
                        int i99 = x108;
                        arrayList4.add(new W4.o(M19, m14, M110, M111, Z06, Z07, j27, j28, j29, new C0638e(S14, k14, z18, z19, z20, ((int) p22.getLong(i96)) != 0, p22.getLong(i97), p22.getLong(i98), androidx.room.I.N(p22.getBlob(i99))), i72, j111, j30, j31, j32, j33, z17, l14, i81, i83, j34, i86, i88, M112, bool3));
                        x103 = i94;
                        x76 = i79;
                        x92 = i78;
                        x94 = i82;
                        x95 = i84;
                        x99 = i90;
                        x100 = i91;
                        x101 = i92;
                        x102 = i93;
                        x108 = i99;
                        x107 = i98;
                        x105 = i96;
                        x88 = i70;
                        x78 = i74;
                        x79 = i73;
                        x77 = i76;
                        x90 = i75;
                        x89 = i71;
                    }
                    return arrayList4;
                } finally {
                }
            case 7:
                InterfaceC4643a _connection7 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection7, "_connection");
                p22 = _connection7.p2("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                try {
                    p22.l2();
                    int y6 = A0.y(_connection7);
                    p22.close();
                    return Integer.valueOf(y6);
                } finally {
                }
            case 8:
                return Boolean.valueOf(obj == null);
            case 9:
                InterfaceC4645c it = (InterfaceC4645c) obj;
                Intrinsics.d(it, "it");
                return Boolean.valueOf(it.l2());
            case 10:
                InterfaceC4645c statement = (InterfaceC4645c) obj;
                Intrinsics.d(statement, "statement");
                C5226j c5226j = new C5226j();
                while (statement.l2()) {
                    c5226j.add(Integer.valueOf((int) statement.getLong(0)));
                }
                return kotlin.collections.o.b(c5226j);
            case 11:
                registerServices$lambda$1 = Services.registerServices$lambda$1((ServiceLocator) obj);
                return registerServices$lambda$1;
            case 12:
                registerServices$lambda$21 = Services.registerServices$lambda$21((ServiceLocator) obj);
                return registerServices$lambda$21;
            case 13:
                registerServices$lambda$2 = Services.registerServices$lambda$2((ServiceLocator) obj);
                return registerServices$lambda$2;
            case 14:
                registerServices$lambda$22 = Services.registerServices$lambda$22((ServiceLocator) obj);
                return registerServices$lambda$22;
            case 15:
                registerServices$lambda$23 = Services.registerServices$lambda$23((ServiceLocator) obj);
                return registerServices$lambda$23;
            case 16:
                registerServices$lambda$24 = Services.registerServices$lambda$24((ServiceLocator) obj);
                return registerServices$lambda$24;
            case 17:
                registerServices$lambda$25 = Services.registerServices$lambda$25((ServiceLocator) obj);
                return registerServices$lambda$25;
            case 18:
                registerServices$lambda$26 = Services.registerServices$lambda$26((ServiceLocator) obj);
                return registerServices$lambda$26;
            case 19:
                registerServices$lambda$27 = Services.registerServices$lambda$27((ServiceLocator) obj);
                return registerServices$lambda$27;
            case 20:
                registerServices$lambda$28 = Services.registerServices$lambda$28((ServiceLocator) obj);
                return registerServices$lambda$28;
            case 21:
                registerServices$lambda$29 = Services.registerServices$lambda$29((ServiceLocator) obj);
                return registerServices$lambda$29;
            case 22:
                registerServices$lambda$11 = Services.registerServices$lambda$11((ServiceLocator) obj);
                return registerServices$lambda$11;
            case 23:
                registerServices$lambda$30 = Services.registerServices$lambda$30((ServiceLocator) obj);
                return registerServices$lambda$30;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                registerServices$lambda$31 = Services.registerServices$lambda$31((ServiceLocator) obj);
                return registerServices$lambda$31;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                registerServices$lambda$3 = Services.registerServices$lambda$3((ServiceLocator) obj);
                return registerServices$lambda$3;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                registerServices$lambda$32 = Services.registerServices$lambda$32((ServiceLocator) obj);
                return registerServices$lambda$32;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                registerServices$lambda$33 = Services.registerServices$lambda$33((ServiceLocator) obj);
                return registerServices$lambda$33;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                registerServices$lambda$34 = Services.registerServices$lambda$34((ServiceLocator) obj);
                return registerServices$lambda$34;
            default:
                registerServices$lambda$4 = Services.registerServices$lambda$4((ServiceLocator) obj);
                return registerServices$lambda$4;
        }
    }
}
