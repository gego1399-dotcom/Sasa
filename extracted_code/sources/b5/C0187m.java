package B5;

import com.braze.Braze;
import com.braze.push.BrazeNotificationUtils;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0187m implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1581b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1582c;

    public /* synthetic */ C0187m(int i10, String str, boolean z5) {
        this.f1580a = i10;
        this.f1581b = str;
        this.f1582c = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String googleAdvertisingId$lambda$155$lambda$154;
        String googleAdvertisingId$lambda$153;
        String routeUserWithNotificationOpenedIntent$lambda$8;
        switch (this.f1580a) {
            case 0:
                googleAdvertisingId$lambda$155$lambda$154 = Braze.setGoogleAdvertisingId$lambda$155$lambda$154(this.f1581b, this.f1582c);
                return googleAdvertisingId$lambda$155$lambda$154;
            case 1:
                googleAdvertisingId$lambda$153 = Braze.setGoogleAdvertisingId$lambda$153(this.f1581b, this.f1582c);
                return googleAdvertisingId$lambda$153;
            default:
                routeUserWithNotificationOpenedIntent$lambda$8 = BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$8(this.f1581b, this.f1582c);
                return routeUserWithNotificationOpenedIntent$lambda$8;
        }
    }
}
