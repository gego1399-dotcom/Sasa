package D;

import Rd.A0;
import a1.InterfaceC1098A;
import com.braze.BrazeUser;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.brazeactions.steps.AddToSubscriptionGroupStep;
import com.braze.ui.actions.brazeactions.steps.RemoveFromSubscriptionGroupStep;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes3.dex */
public final /* synthetic */ class U implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2863b;

    public /* synthetic */ U(String str, int i10) {
        this.f2862a = i10;
        this.f2863b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC4645c p22;
        Unit adjustId$lambda$0;
        Unit firebaseInstanceId$lambda$0;
        Unit countryCode$lambda$0;
        Unit globalEntityId$lambda$0;
        Unit countryCode$lambda$02;
        Unit firebaseInstanceId$lambda$02;
        Unit userId$lambda$0;
        Unit advertisingId$lambda$0;
        Unit globalEntityId$lambda$02;
        Unit adjustId$lambda$02;
        Unit language$lambda$10;
        Unit addToSubscriptionGroup$lambda$29;
        Unit removeFromSubscriptionGroup$lambda$30;
        Unit country$lambda$9;
        Unit firstName$lambda$0;
        Unit homeCity$lambda$11;
        Unit phoneNumber$lambda$16;
        Unit email$lambda$2;
        Unit lineId$lambda$17;
        Unit lastName$lambda$1;
        Unit run$lambda$1;
        Unit run$lambda$12;
        switch (this.f2862a) {
            case 0:
                InterfaceC1098A interfaceC1098A = (InterfaceC1098A) obj;
                a1.x.b(interfaceC1098A, this.f2863b);
                a1.x.c(interfaceC1098A, 5);
                return Unit.INSTANCE;
            case 1:
                return this.f2863b;
            case 2:
                String str = this.f2863b;
                InterfaceC4643a _connection = (InterfaceC4643a) obj;
                Intrinsics.d(_connection, "_connection");
                p22 = _connection.p2("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    p22.Z(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (p22.l2()) {
                        arrayList.add(p22.M1(0));
                    }
                    return arrayList;
                } finally {
                }
            case 3:
                String str2 = this.f2863b;
                InterfaceC4643a _connection2 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection2, "_connection");
                p22 = _connection2.p2("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    p22.Z(1, str2);
                    p22.l2();
                    int y6 = A0.y(_connection2);
                    p22.close();
                    return Integer.valueOf(y6);
                } finally {
                }
            case 4:
                String str3 = this.f2863b;
                InterfaceC4643a _connection3 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection3, "_connection");
                p22 = _connection3.p2("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    p22.Z(1, str3);
                    p22.l2();
                    int y10 = A0.y(_connection3);
                    p22.close();
                    return Integer.valueOf(y10);
                } finally {
                }
            case 5:
                String str4 = this.f2863b;
                InterfaceC4643a _connection4 = (InterfaceC4643a) obj;
                Intrinsics.d(_connection4, "_connection");
                p22 = _connection4.p2("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    p22.Z(1, str4);
                    p22.l2();
                    p22.close();
                    return Unit.INSTANCE;
                } finally {
                }
            case 6:
                adjustId$lambda$0 = PerseusApp.setAdjustId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return adjustId$lambda$0;
            case 7:
                firebaseInstanceId$lambda$0 = PerseusApp.setFirebaseInstanceId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return firebaseInstanceId$lambda$0;
            case 8:
                countryCode$lambda$0 = PerseusApp.setCountryCode$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return countryCode$lambda$0;
            case 9:
                globalEntityId$lambda$0 = PerseusApp.setGlobalEntityId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return globalEntityId$lambda$0;
            case 10:
                countryCode$lambda$02 = DefaultPerseusConfigProvider.setCountryCode$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return countryCode$lambda$02;
            case 11:
                firebaseInstanceId$lambda$02 = DefaultPerseusConfigProvider.setFirebaseInstanceId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return firebaseInstanceId$lambda$02;
            case 12:
                userId$lambda$0 = DefaultPerseusConfigProvider.setUserId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return userId$lambda$0;
            case 13:
                advertisingId$lambda$0 = DefaultPerseusConfigProvider.setAdvertisingId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return advertisingId$lambda$0;
            case 14:
                globalEntityId$lambda$02 = DefaultPerseusConfigProvider.setGlobalEntityId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return globalEntityId$lambda$02;
            case 15:
                adjustId$lambda$02 = DefaultPerseusConfigProvider.setAdjustId$lambda$0(this.f2863b, (PerseusParamsConfig) obj);
                return adjustId$lambda$02;
            case 16:
                language$lambda$10 = UserJavascriptInterfaceBase.setLanguage$lambda$10(this.f2863b, (BrazeUser) obj);
                return language$lambda$10;
            case 17:
                addToSubscriptionGroup$lambda$29 = UserJavascriptInterfaceBase.addToSubscriptionGroup$lambda$29(this.f2863b, (BrazeUser) obj);
                return addToSubscriptionGroup$lambda$29;
            case 18:
                removeFromSubscriptionGroup$lambda$30 = UserJavascriptInterfaceBase.removeFromSubscriptionGroup$lambda$30(this.f2863b, (BrazeUser) obj);
                return removeFromSubscriptionGroup$lambda$30;
            case 19:
                country$lambda$9 = UserJavascriptInterfaceBase.setCountry$lambda$9(this.f2863b, (BrazeUser) obj);
                return country$lambda$9;
            case 20:
                firstName$lambda$0 = UserJavascriptInterfaceBase.setFirstName$lambda$0(this.f2863b, (BrazeUser) obj);
                return firstName$lambda$0;
            case 21:
                homeCity$lambda$11 = UserJavascriptInterfaceBase.setHomeCity$lambda$11(this.f2863b, (BrazeUser) obj);
                return homeCity$lambda$11;
            case 22:
                phoneNumber$lambda$16 = UserJavascriptInterfaceBase.setPhoneNumber$lambda$16(this.f2863b, (BrazeUser) obj);
                return phoneNumber$lambda$16;
            case 23:
                email$lambda$2 = UserJavascriptInterfaceBase.setEmail$lambda$2(this.f2863b, (BrazeUser) obj);
                return email$lambda$2;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                lineId$lambda$17 = UserJavascriptInterfaceBase.setLineId$lambda$17(this.f2863b, (BrazeUser) obj);
                return lineId$lambda$17;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                lastName$lambda$1 = UserJavascriptInterfaceBase.setLastName$lambda$1(this.f2863b, (BrazeUser) obj);
                return lastName$lambda$1;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                run$lambda$1 = AddToSubscriptionGroupStep.run$lambda$1(this.f2863b, (BrazeUser) obj);
                return run$lambda$1;
            default:
                run$lambda$12 = RemoveFromSubscriptionGroupStep.run$lambda$1(this.f2863b, (BrazeUser) obj);
                return run$lambda$12;
        }
    }
}
