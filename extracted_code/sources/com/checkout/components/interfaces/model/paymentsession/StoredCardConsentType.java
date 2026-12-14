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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/StoredCardConsentType;", "", "Companion", "IMPLICIT", "EXPLICIT", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoredCardConsentType {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final StoredCardConsentType EXPLICIT;
    public static final StoredCardConsentType IMPLICIT;

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ StoredCardConsentType[] f26228b;

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ a f26229c;

    /* renamed from: a, reason: collision with root package name */
    private final String f26230a;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/StoredCardConsentType$Companion;", "", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/checkout/components/interfaces/model/paymentsession/StoredCardConsentType;", RemoteMessageConst.FROM, "(Ljava/lang/String;)Lcom/checkout/components/interfaces/model/paymentsession/StoredCardConsentType;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final StoredCardConsentType from(String value) {
            Object obj;
            Iterator<E> it = StoredCardConsentType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((StoredCardConsentType) obj).f26230a, value)) {
                    break;
                }
            }
            StoredCardConsentType storedCardConsentType = (StoredCardConsentType) obj;
            return storedCardConsentType == null ? StoredCardConsentType.EXPLICIT : storedCardConsentType;
        }
    }

    static {
        StoredCardConsentType storedCardConsentType = new StoredCardConsentType("IMPLICIT", 0, "implicit");
        IMPLICIT = storedCardConsentType;
        StoredCardConsentType storedCardConsentType2 = new StoredCardConsentType("EXPLICIT", 1, "explicit");
        EXPLICIT = storedCardConsentType2;
        StoredCardConsentType[] storedCardConsentTypeArr = {storedCardConsentType, storedCardConsentType2};
        f26228b = storedCardConsentTypeArr;
        f26229c = y.P(storedCardConsentTypeArr);
        INSTANCE = new Companion(null);
    }

    private StoredCardConsentType(String str, int i10, String str2) {
        this.f26230a = str2;
    }

    public static a getEntries() {
        return f26229c;
    }

    public static StoredCardConsentType valueOf(String str) {
        return (StoredCardConsentType) Enum.valueOf(StoredCardConsentType.class, str);
    }

    public static StoredCardConsentType[] values() {
        return (StoredCardConsentType[]) f26228b.clone();
    }
}
