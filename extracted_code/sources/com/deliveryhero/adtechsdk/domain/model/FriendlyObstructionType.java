package com.deliveryhero.adtechsdk.domain.model;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", "", "<init>", "(Ljava/lang/String;I)V", "MEDIA_CONTROLS", "CLOSE_AD", "NOT_VISIBLE", "OTHER", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FriendlyObstructionType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FriendlyObstructionType[] $VALUES;
    public static final FriendlyObstructionType MEDIA_CONTROLS = new FriendlyObstructionType("MEDIA_CONTROLS", 0);
    public static final FriendlyObstructionType CLOSE_AD = new FriendlyObstructionType("CLOSE_AD", 1);
    public static final FriendlyObstructionType NOT_VISIBLE = new FriendlyObstructionType("NOT_VISIBLE", 2);
    public static final FriendlyObstructionType OTHER = new FriendlyObstructionType("OTHER", 3);

    private static final /* synthetic */ FriendlyObstructionType[] $values() {
        return new FriendlyObstructionType[]{MEDIA_CONTROLS, CLOSE_AD, NOT_VISIBLE, OTHER};
    }

    static {
        FriendlyObstructionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private FriendlyObstructionType(String str, int i10) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static FriendlyObstructionType valueOf(String str) {
        return (FriendlyObstructionType) Enum.valueOf(FriendlyObstructionType.class, str);
    }

    public static FriendlyObstructionType[] values() {
        return (FriendlyObstructionType[]) $VALUES.clone();
    }
}
