package W4;

import B.C0154p;
import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import O4.H;
import O4.J;
import O4.z;
import a0.AbstractC1052F;
import androidx.room.I;
import com.checkout.components.interfaces.model.paymentsession.CardParameters;
import com.checkout.components.interfaces.model.paymentsession.PaymentMethod;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.protocol.User;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17605a;

    public /* synthetic */ p(int i10) {
        this.f17605a = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC4645c p22;
        int i10;
        int i11;
        Integer valueOf;
        Boolean bool;
        switch (this.f17605a) {
            case 0:
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                p22 = _connection.p2("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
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
                    ArrayList arrayList = new ArrayList();
                    while (p22.l2()) {
                        String M1 = p22.M1(x10);
                        int i12 = x10;
                        ArrayList arrayList2 = arrayList;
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
                        int i13 = (int) p22.getLong(x19);
                        EnumC0634a j13 = I.j1((int) p22.getLong(x20));
                        long j14 = p22.getLong(x21);
                        long j15 = p22.getLong(x22);
                        long j16 = p22.getLong(x23);
                        int i14 = x24;
                        long j17 = p22.getLong(i14);
                        int i15 = x11;
                        int i16 = x25;
                        int i17 = x21;
                        boolean z5 = ((int) p22.getLong(i16)) != 0;
                        int i18 = x26;
                        H l12 = I.l1((int) p22.getLong(i18));
                        int i19 = x27;
                        int i20 = (int) p22.getLong(i19);
                        int i21 = x28;
                        int i22 = (int) p22.getLong(i21);
                        int i23 = x29;
                        long j18 = p22.getLong(i23);
                        int i24 = x30;
                        int i25 = (int) p22.getLong(i24);
                        int i26 = x31;
                        int i27 = (int) p22.getLong(i26);
                        int i28 = x32;
                        String M14 = p22.isNull(i28) ? null : p22.M1(i28);
                        int i29 = x33;
                        if (p22.isNull(i29)) {
                            i10 = i25;
                            i11 = i26;
                            valueOf = null;
                        } else {
                            i10 = i25;
                            i11 = i26;
                            valueOf = Integer.valueOf((int) p22.getLong(i29));
                        }
                        if (valueOf != null) {
                            bool = Boolean.valueOf(valueOf.intValue() != 0);
                        } else {
                            bool = null;
                        }
                        x33 = i29;
                        int i30 = x34;
                        z k12 = I.k1((int) p22.getLong(i30));
                        int i31 = x35;
                        X4.g S12 = I.S1(p22.getBlob(i31));
                        x34 = i30;
                        int i32 = x36;
                        boolean z6 = ((int) p22.getLong(i32)) != 0;
                        x36 = i32;
                        int i33 = x37;
                        boolean z10 = ((int) p22.getLong(i33)) != 0;
                        x37 = i33;
                        int i34 = x38;
                        boolean z11 = ((int) p22.getLong(i34)) != 0;
                        x38 = i34;
                        int i35 = x39;
                        int i36 = x40;
                        int i37 = x41;
                        x40 = i36;
                        int i38 = x42;
                        o oVar = new o(M1, m12, M12, M13, Z02, Z03, j10, j11, j12, new C0638e(S12, k12, z6, z10, z11, ((int) p22.getLong(i35)) != 0, p22.getLong(i36), p22.getLong(i37), I.N(p22.getBlob(i38))), i13, j13, j14, j15, j16, j17, z5, l12, i20, i22, j18, i10, i27, M14, bool);
                        x42 = i38;
                        x41 = i37;
                        arrayList = arrayList2;
                        arrayList.add(oVar);
                        x11 = i15;
                        x24 = i14;
                        x27 = i19;
                        x28 = i21;
                        x29 = i23;
                        x30 = i24;
                        x31 = i11;
                        x32 = i28;
                        x35 = i31;
                        x39 = i35;
                        x21 = i17;
                        x25 = i16;
                        x10 = i12;
                        x26 = i18;
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    throw th2;
                }
            case 1:
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                p22 = _connection2.p2("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                try {
                    int i39 = p22.l2() ? (int) p22.getLong(0) : 0;
                    p22.close();
                    return Integer.valueOf(i39);
                } finally {
                    p22.close();
                }
            case 2:
                PaymentMethod getSupportedCardSchemes = (PaymentMethod) obj;
                Intrinsics.d(getSupportedCardSchemes, "$this$getSupportedCardSchemes");
                CardParameters cardParameters = getSupportedCardSchemes.getCardParameters();
                if (cardParameters != null) {
                    return cardParameters.getAllowedCardNetworks();
                }
                return null;
            case 3:
                PaymentMethod getSupportedCardSchemes2 = (PaymentMethod) obj;
                Intrinsics.d(getSupportedCardSchemes2, "$this$getSupportedCardSchemes");
                return getSupportedCardSchemes2.getCardSchemes();
            case 4:
                PaymentMethod getSupportedCardSchemes3 = (PaymentMethod) obj;
                Intrinsics.d(getSupportedCardSchemes3, "$this$getSupportedCardSchemes");
                return getSupportedCardSchemes3.getCardSchemes();
            case 5:
                PaymentMethod getSupportedCardSchemes4 = (PaymentMethod) obj;
                Intrinsics.d(getSupportedCardSchemes4, "$this$getSupportedCardSchemes");
                return getSupportedCardSchemes4.getCardSchemes();
            case 6:
                ((Long) obj).longValue();
                return Unit.INSTANCE;
            case 7:
                return Unit.INSTANCE;
            case 8:
                return Unit.INSTANCE;
            case 9:
                C5364b c5364b = (C5364b) obj;
                long j19 = c5364b.f58658a;
                return (9223372034707292159L & j19) != 9205357640488583168L ? new C0154p(Float.intBitsToFloat((int) (j19 >> 32)), Float.intBitsToFloat((int) (c5364b.f58658a & 4294967295L))) : AbstractC1052F.f19434a;
            case 10:
                C0154p c0154p = (C0154p) obj;
                return new C5364b((Float.floatToRawIntBits(c0154p.f1245a) << 32) | (4294967295L & Float.floatToRawIntBits(c0154p.f1246b)));
            case 11:
                return Unit.INSTANCE;
            case 12:
                Intrinsics.d((d1.J) obj, "it");
                return Unit.INSTANCE;
            case 13:
                al.k it = (al.k) obj;
                Intrinsics.d(it, "it");
                return it.iterator();
            case 14:
                return obj;
            case 15:
                Intrinsics.d((byte[]) obj, "<this>");
                throw new IllegalStateException("Android platform doesn't support SVG format.");
            case 16:
                am.r it2 = (am.r) obj;
                Intrinsics.d(it2, "it");
                return it2.f20152b;
            case 17:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 18:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 19:
                char charValue = ((Character) obj).charValue();
                return Boolean.valueOf(charValue == 'T' || charValue == 't');
            case 20:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 21:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 22:
                char charValue2 = ((Character) obj).charValue();
                return Boolean.valueOf('0' <= charValue2 && charValue2 < ':');
            case 23:
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return Unit.INSTANCE;
            default:
                return Unit.INSTANCE;
        }
    }
}
