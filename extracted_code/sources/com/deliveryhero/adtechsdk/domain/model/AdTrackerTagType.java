package com.deliveryhero.adtechsdk.domain.model;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;", "", "<init>", "(Ljava/lang/String;I)V", "URL", "OMSDK", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdTrackerTagType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdTrackerTagType[] $VALUES;
    public static final AdTrackerTagType URL = new AdTrackerTagType("URL", 0);
    public static final AdTrackerTagType OMSDK = new AdTrackerTagType("OMSDK", 1);

    private static final /* synthetic */ AdTrackerTagType[] $values() {
        return new AdTrackerTagType[]{URL, OMSDK};
    }

    static {
        AdTrackerTagType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private AdTrackerTagType(String str, int i10) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdTrackerTagType valueOf(String str) {
        return (AdTrackerTagType) Enum.valueOf(AdTrackerTagType.class, str);
    }

    public static AdTrackerTagType[] values() {
        return (AdTrackerTagType[]) $VALUES.clone();
    }
}
