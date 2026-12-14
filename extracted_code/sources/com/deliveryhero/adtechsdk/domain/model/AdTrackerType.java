package com.deliveryhero.adtechsdk.domain.model;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;", "", "baseType", "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "<init>", "(Ljava/lang/String;ILcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;)V", "getBaseType$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "CLICK", "S2S_CONVERSION", "VIDEO_MUTE", "VIDEO_UNMUTE", "VIDEO_PAUSE", "VIDEO_START", "VIDEO_FIRST_QUARTILE", "VIDEO_MIDPOINT", "VIDEO_THIRD_QUARTILE", "VIDEO_COMPLETE", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdTrackerType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdTrackerType[] $VALUES;
    private final InternalAdTrackerType baseType;
    public static final AdTrackerType CLICK = new AdTrackerType("CLICK", 0, InternalAdTrackerType.CLICK);
    public static final AdTrackerType S2S_CONVERSION = new AdTrackerType("S2S_CONVERSION", 1, InternalAdTrackerType.S2S_CONVERSION);
    public static final AdTrackerType VIDEO_MUTE = new AdTrackerType("VIDEO_MUTE", 2, InternalAdTrackerType.VIDEO_MUTE);
    public static final AdTrackerType VIDEO_UNMUTE = new AdTrackerType("VIDEO_UNMUTE", 3, InternalAdTrackerType.VIDEO_UNMUTE);
    public static final AdTrackerType VIDEO_PAUSE = new AdTrackerType("VIDEO_PAUSE", 4, InternalAdTrackerType.VIDEO_PAUSE);
    public static final AdTrackerType VIDEO_START = new AdTrackerType("VIDEO_START", 5, InternalAdTrackerType.VIDEO_START);
    public static final AdTrackerType VIDEO_FIRST_QUARTILE = new AdTrackerType("VIDEO_FIRST_QUARTILE", 6, InternalAdTrackerType.VIDEO_FIRST_QUARTILE);
    public static final AdTrackerType VIDEO_MIDPOINT = new AdTrackerType("VIDEO_MIDPOINT", 7, InternalAdTrackerType.VIDEO_MIDPOINT);
    public static final AdTrackerType VIDEO_THIRD_QUARTILE = new AdTrackerType("VIDEO_THIRD_QUARTILE", 8, InternalAdTrackerType.VIDEO_THIRD_QUARTILE);
    public static final AdTrackerType VIDEO_COMPLETE = new AdTrackerType("VIDEO_COMPLETE", 9, InternalAdTrackerType.VIDEO_COMPLETE);

    private static final /* synthetic */ AdTrackerType[] $values() {
        return new AdTrackerType[]{CLICK, S2S_CONVERSION, VIDEO_MUTE, VIDEO_UNMUTE, VIDEO_PAUSE, VIDEO_START, VIDEO_FIRST_QUARTILE, VIDEO_MIDPOINT, VIDEO_THIRD_QUARTILE, VIDEO_COMPLETE};
    }

    static {
        AdTrackerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private AdTrackerType(String str, int i10, InternalAdTrackerType internalAdTrackerType) {
        this.baseType = internalAdTrackerType;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdTrackerType valueOf(String str) {
        return (AdTrackerType) Enum.valueOf(AdTrackerType.class, str);
    }

    public static AdTrackerType[] values() {
        return (AdTrackerType[]) $VALUES.clone();
    }

    /* renamed from: getBaseType$adtechsdk_core_release, reason: from getter */
    public final InternalAdTrackerType getBaseType() {
        return this.baseType;
    }
}
