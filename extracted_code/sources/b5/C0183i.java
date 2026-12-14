package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0183i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f1571b;

    public /* synthetic */ C0183i(Braze braze, int i10) {
        this.f1570a = i10;
        this.f1571b = braze;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit requestGeofencesInitialization$lambda$175;
        Unit requestSingleLocationUpdate$lambda$177;
        Unit handleInternalBannerRefresh$lambda$181;
        Unit requestContentCardsRefresh$lambda$74;
        Unit performPushDeliveryFlush$lambda$197;
        Unit requestImmediateDataFlush$lambda$100;
        switch (this.f1570a) {
            case 0:
                requestGeofencesInitialization$lambda$175 = Braze.requestGeofencesInitialization$lambda$175(this.f1571b);
                return requestGeofencesInitialization$lambda$175;
            case 1:
                requestSingleLocationUpdate$lambda$177 = Braze.requestSingleLocationUpdate$lambda$177(this.f1571b);
                return requestSingleLocationUpdate$lambda$177;
            case 2:
                handleInternalBannerRefresh$lambda$181 = Braze.handleInternalBannerRefresh$lambda$181(this.f1571b);
                return handleInternalBannerRefresh$lambda$181;
            case 3:
                requestContentCardsRefresh$lambda$74 = Braze.requestContentCardsRefresh$lambda$74(this.f1571b);
                return requestContentCardsRefresh$lambda$74;
            case 4:
                performPushDeliveryFlush$lambda$197 = Braze.performPushDeliveryFlush$lambda$197(this.f1571b);
                return performPushDeliveryFlush$lambda$197;
            default:
                requestImmediateDataFlush$lambda$100 = Braze.requestImmediateDataFlush$lambda$100(this.f1571b);
                return requestImmediateDataFlush$lambda$100;
        }
    }
}
