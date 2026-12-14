package com.deliveryhero.adtechsdk.domain.model;

import Dj.a;
import P4.y;
import j0.f;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0018"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "", "<init>", "(Ljava/lang/String;I)V", "CLICK", "PREVIEW_CLICK", "FULLSCREEN_CLICK", "IMPRESSION", "VIEWABLE_IMPRESSION", "PREVIEW_VIEWABLE_IMPRESSION", "FULLSCREEN_VIEWABLE_IMPRESSION", "S2S_CONVERSION", "VIDEO_MUTE", "VIDEO_UNMUTE", "VIDEO_PAUSE", "VIDEO_START", "VIDEO_FIRST_QUARTILE", "VIDEO_MIDPOINT", "VIDEO_THIRD_QUARTILE", "VIDEO_COMPLETE", "errorName", "", "getErrorName", "()Ljava/lang/String;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InternalAdTrackerType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InternalAdTrackerType[] $VALUES;
    private final String errorName = f.h(name(), "_ERROR");
    public static final InternalAdTrackerType CLICK = new InternalAdTrackerType("CLICK", 0);
    public static final InternalAdTrackerType PREVIEW_CLICK = new InternalAdTrackerType("PREVIEW_CLICK", 1);
    public static final InternalAdTrackerType FULLSCREEN_CLICK = new InternalAdTrackerType("FULLSCREEN_CLICK", 2);
    public static final InternalAdTrackerType IMPRESSION = new InternalAdTrackerType("IMPRESSION", 3);
    public static final InternalAdTrackerType VIEWABLE_IMPRESSION = new InternalAdTrackerType("VIEWABLE_IMPRESSION", 4);
    public static final InternalAdTrackerType PREVIEW_VIEWABLE_IMPRESSION = new InternalAdTrackerType("PREVIEW_VIEWABLE_IMPRESSION", 5);
    public static final InternalAdTrackerType FULLSCREEN_VIEWABLE_IMPRESSION = new InternalAdTrackerType("FULLSCREEN_VIEWABLE_IMPRESSION", 6);
    public static final InternalAdTrackerType S2S_CONVERSION = new InternalAdTrackerType("S2S_CONVERSION", 7);
    public static final InternalAdTrackerType VIDEO_MUTE = new InternalAdTrackerType("VIDEO_MUTE", 8);
    public static final InternalAdTrackerType VIDEO_UNMUTE = new InternalAdTrackerType("VIDEO_UNMUTE", 9);
    public static final InternalAdTrackerType VIDEO_PAUSE = new InternalAdTrackerType("VIDEO_PAUSE", 10);
    public static final InternalAdTrackerType VIDEO_START = new InternalAdTrackerType("VIDEO_START", 11);
    public static final InternalAdTrackerType VIDEO_FIRST_QUARTILE = new InternalAdTrackerType("VIDEO_FIRST_QUARTILE", 12);
    public static final InternalAdTrackerType VIDEO_MIDPOINT = new InternalAdTrackerType("VIDEO_MIDPOINT", 13);
    public static final InternalAdTrackerType VIDEO_THIRD_QUARTILE = new InternalAdTrackerType("VIDEO_THIRD_QUARTILE", 14);
    public static final InternalAdTrackerType VIDEO_COMPLETE = new InternalAdTrackerType("VIDEO_COMPLETE", 15);

    private static final /* synthetic */ InternalAdTrackerType[] $values() {
        return new InternalAdTrackerType[]{CLICK, PREVIEW_CLICK, FULLSCREEN_CLICK, IMPRESSION, VIEWABLE_IMPRESSION, PREVIEW_VIEWABLE_IMPRESSION, FULLSCREEN_VIEWABLE_IMPRESSION, S2S_CONVERSION, VIDEO_MUTE, VIDEO_UNMUTE, VIDEO_PAUSE, VIDEO_START, VIDEO_FIRST_QUARTILE, VIDEO_MIDPOINT, VIDEO_THIRD_QUARTILE, VIDEO_COMPLETE};
    }

    static {
        InternalAdTrackerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private InternalAdTrackerType(String str, int i10) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static InternalAdTrackerType valueOf(String str) {
        return (InternalAdTrackerType) Enum.valueOf(InternalAdTrackerType.class, str);
    }

    public static InternalAdTrackerType[] values() {
        return (InternalAdTrackerType[]) $VALUES.clone();
    }

    public final String getErrorName() {
        return this.errorName;
    }
}
