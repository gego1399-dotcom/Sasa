package com.deliveryhero.adtechsdk.data.model;

import Dj.a;
import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData;", "", "<init>", "(Ljava/lang/String;I)V", GrsBaseInfo.CountryCodeSource.UNKNOWN, "URL", "OMSDK", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdTrackerTagTypeData {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdTrackerTagTypeData[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AdTrackerTagTypeData UNKNOWN = new AdTrackerTagTypeData(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
    public static final AdTrackerTagTypeData URL = new AdTrackerTagTypeData("URL", 1);
    public static final AdTrackerTagTypeData OMSDK = new AdTrackerTagTypeData("OMSDK", 2);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData$Companion;", "", "<init>", "()V", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdTrackerTagTypeData[] $values() {
        return new AdTrackerTagTypeData[]{UNKNOWN, URL, OMSDK};
    }

    static {
        AdTrackerTagTypeData[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private AdTrackerTagTypeData(String str, int i10) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdTrackerTagTypeData valueOf(String str) {
        return (AdTrackerTagTypeData) Enum.valueOf(AdTrackerTagTypeData.class, str);
    }

    public static AdTrackerTagTypeData[] values() {
        return (AdTrackerTagTypeData[]) $VALUES.clone();
    }
}
