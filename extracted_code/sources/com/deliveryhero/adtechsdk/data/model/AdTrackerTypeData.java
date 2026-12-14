package com.deliveryhero.adtechsdk.data.model;

import Dj.a;
import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0087\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTypeData;", "", "<init>", "(Ljava/lang/String;I)V", GrsBaseInfo.CountryCodeSource.UNKNOWN, "CLICK", "PREVIEW_CLICK", "FULLSCREEN_CLICK", "IMPRESSION", "VIEWABLE_IMPRESSION", "PREVIEW_VIEWABLE_IMPRESSION", "FULLSCREEN_VIEWABLE_IMPRESSION", "S2S_CONVERSION", "VIDEO_MUTE", "VIDEO_UNMUTE", "VIDEO_PAUSE", "VIDEO_START", "VIDEO_FIRST_QUARTILE", "VIDEO_MIDPOINT", "VIDEO_THIRD_QUARTILE", "VIDEO_COMPLETE", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdTrackerTypeData {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdTrackerTypeData[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AdTrackerTypeData UNKNOWN = new AdTrackerTypeData(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
    public static final AdTrackerTypeData CLICK = new AdTrackerTypeData("CLICK", 1);
    public static final AdTrackerTypeData PREVIEW_CLICK = new AdTrackerTypeData("PREVIEW_CLICK", 2);
    public static final AdTrackerTypeData FULLSCREEN_CLICK = new AdTrackerTypeData("FULLSCREEN_CLICK", 3);
    public static final AdTrackerTypeData IMPRESSION = new AdTrackerTypeData("IMPRESSION", 4);
    public static final AdTrackerTypeData VIEWABLE_IMPRESSION = new AdTrackerTypeData("VIEWABLE_IMPRESSION", 5);
    public static final AdTrackerTypeData PREVIEW_VIEWABLE_IMPRESSION = new AdTrackerTypeData("PREVIEW_VIEWABLE_IMPRESSION", 6);
    public static final AdTrackerTypeData FULLSCREEN_VIEWABLE_IMPRESSION = new AdTrackerTypeData("FULLSCREEN_VIEWABLE_IMPRESSION", 7);
    public static final AdTrackerTypeData S2S_CONVERSION = new AdTrackerTypeData("S2S_CONVERSION", 8);
    public static final AdTrackerTypeData VIDEO_MUTE = new AdTrackerTypeData("VIDEO_MUTE", 9);
    public static final AdTrackerTypeData VIDEO_UNMUTE = new AdTrackerTypeData("VIDEO_UNMUTE", 10);
    public static final AdTrackerTypeData VIDEO_PAUSE = new AdTrackerTypeData("VIDEO_PAUSE", 11);
    public static final AdTrackerTypeData VIDEO_START = new AdTrackerTypeData("VIDEO_START", 12);
    public static final AdTrackerTypeData VIDEO_FIRST_QUARTILE = new AdTrackerTypeData("VIDEO_FIRST_QUARTILE", 13);
    public static final AdTrackerTypeData VIDEO_MIDPOINT = new AdTrackerTypeData("VIDEO_MIDPOINT", 14);
    public static final AdTrackerTypeData VIDEO_THIRD_QUARTILE = new AdTrackerTypeData("VIDEO_THIRD_QUARTILE", 15);
    public static final AdTrackerTypeData VIDEO_COMPLETE = new AdTrackerTypeData("VIDEO_COMPLETE", 16);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTypeData$Companion;", "", "<init>", "()V", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdTrackerTypeData[] $values() {
        return new AdTrackerTypeData[]{UNKNOWN, CLICK, PREVIEW_CLICK, FULLSCREEN_CLICK, IMPRESSION, VIEWABLE_IMPRESSION, PREVIEW_VIEWABLE_IMPRESSION, FULLSCREEN_VIEWABLE_IMPRESSION, S2S_CONVERSION, VIDEO_MUTE, VIDEO_UNMUTE, VIDEO_PAUSE, VIDEO_START, VIDEO_FIRST_QUARTILE, VIDEO_MIDPOINT, VIDEO_THIRD_QUARTILE, VIDEO_COMPLETE};
    }

    static {
        AdTrackerTypeData[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private AdTrackerTypeData(String str, int i10) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdTrackerTypeData valueOf(String str) {
        return (AdTrackerTypeData) Enum.valueOf(AdTrackerTypeData.class, str);
    }

    public static AdTrackerTypeData[] values() {
        return (AdTrackerTypeData[]) $VALUES.clone();
    }
}
