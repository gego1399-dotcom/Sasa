package com.deliveryhero.adtechsdk.presentation;

import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdPlayerProgress;", "", "<init>", "(Ljava/lang/String;I)V", "VIDEO_START", "VIDEO_FIRST_QUARTILE", "VIDEO_MIDPOINT", "VIDEO_THIRD_QUARTILE", "VIDEO_COMPLETE", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayerProgress {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ AdPlayerProgress[] $VALUES;
    public static final AdPlayerProgress VIDEO_START = new AdPlayerProgress("VIDEO_START", 0);
    public static final AdPlayerProgress VIDEO_FIRST_QUARTILE = new AdPlayerProgress("VIDEO_FIRST_QUARTILE", 1);
    public static final AdPlayerProgress VIDEO_MIDPOINT = new AdPlayerProgress("VIDEO_MIDPOINT", 2);
    public static final AdPlayerProgress VIDEO_THIRD_QUARTILE = new AdPlayerProgress("VIDEO_THIRD_QUARTILE", 3);
    public static final AdPlayerProgress VIDEO_COMPLETE = new AdPlayerProgress("VIDEO_COMPLETE", 4);

    private static final /* synthetic */ AdPlayerProgress[] $values() {
        return new AdPlayerProgress[]{VIDEO_START, VIDEO_FIRST_QUARTILE, VIDEO_MIDPOINT, VIDEO_THIRD_QUARTILE, VIDEO_COMPLETE};
    }

    static {
        AdPlayerProgress[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private AdPlayerProgress(String str, int i10) {
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static AdPlayerProgress valueOf(String str) {
        return (AdPlayerProgress) Enum.valueOf(AdPlayerProgress.class, str);
    }

    public static AdPlayerProgress[] values() {
        return (AdPlayerProgress[]) $VALUES.clone();
    }
}
