package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import P4.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "P144", "P240", "P360", "P480", "P720", "P1080", "MAX", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class VideoResolution {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ VideoResolution[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final VideoResolution P144 = new VideoResolution("P144", 0, 0);
    public static final VideoResolution P240 = new VideoResolution("P240", 1, 1);
    public static final VideoResolution P360 = new VideoResolution("P360", 2, 2);
    public static final VideoResolution P480 = new VideoResolution("P480", 3, 3);
    public static final VideoResolution P720 = new VideoResolution("P720", 4, 4);
    public static final VideoResolution P1080 = new VideoResolution("P1080", 5, 5);
    public static final VideoResolution MAX = new VideoResolution("MAX", 6, 6);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution$Companion;", "", "<init>", "()V", "ofRaw", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;", "raw", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VideoResolution ofRaw(int raw) {
            for (VideoResolution videoResolution : VideoResolution.values()) {
                if (videoResolution.getRaw() == raw) {
                    return videoResolution;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ VideoResolution[] $values() {
        return new VideoResolution[]{P144, P240, P360, P480, P720, P1080, MAX};
    }

    static {
        VideoResolution[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private VideoResolution(String str, int i10, int i11) {
        this.raw = i11;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static VideoResolution valueOf(String str) {
        return (VideoResolution) Enum.valueOf(VideoResolution.class, str);
    }

    public static VideoResolution[] values() {
        return (VideoResolution[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
