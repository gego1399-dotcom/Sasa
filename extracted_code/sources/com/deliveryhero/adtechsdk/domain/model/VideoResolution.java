package com.deliveryhero.adtechsdk.domain.model;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "", "rawValue", "", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()I", "P144", "P240", "P360", "P480", "P720", "P1080", "MAX", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VideoResolution {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ VideoResolution[] $VALUES;
    private final int rawValue;
    public static final VideoResolution P144 = new VideoResolution("P144", 0, 144);
    public static final VideoResolution P240 = new VideoResolution("P240", 1, 240);
    public static final VideoResolution P360 = new VideoResolution("P360", 2, 360);
    public static final VideoResolution P480 = new VideoResolution("P480", 3, 480);
    public static final VideoResolution P720 = new VideoResolution("P720", 4, 720);
    public static final VideoResolution P1080 = new VideoResolution("P1080", 5, 1080);
    public static final VideoResolution MAX = new VideoResolution("MAX", 6, Integer.MAX_VALUE);

    private static final /* synthetic */ VideoResolution[] $values() {
        return new VideoResolution[]{P144, P240, P360, P480, P720, P1080, MAX};
    }

    static {
        VideoResolution[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private VideoResolution(String str, int i10, int i11) {
        this.rawValue = i11;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static VideoResolution valueOf(String str) {
        return (VideoResolution) Enum.valueOf(VideoResolution.class, str);
    }

    public static VideoResolution[] values() {
        return (VideoResolution[]) $VALUES.clone();
    }

    public final int getRawValue() {
        return this.rawValue;
    }
}
