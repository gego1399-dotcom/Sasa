package com.braze.enums.inappmessage;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/braze/enums/inappmessage/DismissType;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO_DISMISS", "SWIPE", "MANUAL", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DismissType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ DismissType[] $VALUES;
    public static final DismissType AUTO_DISMISS = new DismissType("AUTO_DISMISS", 0);
    public static final DismissType SWIPE = new DismissType("SWIPE", 1);
    public static final DismissType MANUAL = new DismissType("MANUAL", 2);

    private static final /* synthetic */ DismissType[] $values() {
        return new DismissType[]{AUTO_DISMISS, SWIPE, MANUAL};
    }

    static {
        DismissType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private DismissType(String str, int i10) {
    }

    public static DismissType valueOf(String str) {
        return (DismissType) Enum.valueOf(DismissType.class, str);
    }

    public static DismissType[] values() {
        return (DismissType[]) $VALUES.clone();
    }
}
