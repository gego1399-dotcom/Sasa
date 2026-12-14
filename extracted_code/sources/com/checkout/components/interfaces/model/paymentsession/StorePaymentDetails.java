package com.checkout.components.interfaces.model.paymentsession;

import Dj.a;
import P4.y;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/StorePaymentDetails;", "", "Companion", "ENABLED", "DISABLED", "COLLECT_CONSENT", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StorePaymentDetails {
    public static final StorePaymentDetails COLLECT_CONSENT;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final StorePaymentDetails DISABLED;
    public static final StorePaymentDetails ENABLED;

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ StorePaymentDetails[] f26225b;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ a f26226c;

    /* renamed from: a, reason: collision with root package name */
    private final String f26227a;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/StorePaymentDetails$Companion;", "", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/checkout/components/interfaces/model/paymentsession/StorePaymentDetails;", RemoteMessageConst.FROM, "(Ljava/lang/String;)Lcom/checkout/components/interfaces/model/paymentsession/StorePaymentDetails;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final StorePaymentDetails from(String value) {
            Object obj;
            Iterator<E> it = StorePaymentDetails.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((StorePaymentDetails) obj).f26227a, value)) {
                    break;
                }
            }
            return (StorePaymentDetails) obj;
        }
    }

    static {
        StorePaymentDetails storePaymentDetails = new StorePaymentDetails("ENABLED", 0, "enabled");
        ENABLED = storePaymentDetails;
        StorePaymentDetails storePaymentDetails2 = new StorePaymentDetails("DISABLED", 1, "disabled");
        DISABLED = storePaymentDetails2;
        StorePaymentDetails storePaymentDetails3 = new StorePaymentDetails("COLLECT_CONSENT", 2, "collect_consent");
        COLLECT_CONSENT = storePaymentDetails3;
        StorePaymentDetails[] storePaymentDetailsArr = {storePaymentDetails, storePaymentDetails2, storePaymentDetails3};
        f26225b = storePaymentDetailsArr;
        f26226c = y.P(storePaymentDetailsArr);
        INSTANCE = new Companion(null);
    }

    private StorePaymentDetails(String str, int i10, String str2) {
        this.f26227a = str2;
    }

    public static a getEntries() {
        return f26226c;
    }

    public static StorePaymentDetails valueOf(String str) {
        return (StorePaymentDetails) Enum.valueOf(StorePaymentDetails.class, str);
    }

    public static StorePaymentDetails[] values() {
        return (StorePaymentDetails[]) f26225b.clone();
    }
}
