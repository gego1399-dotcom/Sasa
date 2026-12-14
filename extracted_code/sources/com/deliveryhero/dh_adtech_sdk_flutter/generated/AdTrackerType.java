package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import P4.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "CLICK", "S2S_CONVERSION", "VIDEO_MUTE", "VIDEO_UNMUTE", "VIDEO_PAUSE", "VIDEO_START", "VIDEO_FIRST_QUARTILE", "VIDEO_MIDPOINT", "VIDEO_THIRD_QUARTILE", "VIDEO_COMPLETE", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdTrackerType {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ AdTrackerType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final AdTrackerType CLICK = new AdTrackerType("CLICK", 0, 0);
    public static final AdTrackerType S2S_CONVERSION = new AdTrackerType("S2S_CONVERSION", 1, 1);
    public static final AdTrackerType VIDEO_MUTE = new AdTrackerType("VIDEO_MUTE", 2, 2);
    public static final AdTrackerType VIDEO_UNMUTE = new AdTrackerType("VIDEO_UNMUTE", 3, 3);
    public static final AdTrackerType VIDEO_PAUSE = new AdTrackerType("VIDEO_PAUSE", 4, 4);
    public static final AdTrackerType VIDEO_START = new AdTrackerType("VIDEO_START", 5, 5);
    public static final AdTrackerType VIDEO_FIRST_QUARTILE = new AdTrackerType("VIDEO_FIRST_QUARTILE", 6, 6);
    public static final AdTrackerType VIDEO_MIDPOINT = new AdTrackerType("VIDEO_MIDPOINT", 7, 7);
    public static final AdTrackerType VIDEO_THIRD_QUARTILE = new AdTrackerType("VIDEO_THIRD_QUARTILE", 8, 8);
    public static final AdTrackerType VIDEO_COMPLETE = new AdTrackerType("VIDEO_COMPLETE", 9, 9);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType$Companion;", "", "<init>", "()V", "ofRaw", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;", "raw", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdTrackerType ofRaw(int raw) {
            for (AdTrackerType adTrackerType : AdTrackerType.values()) {
                if (adTrackerType.getRaw() == raw) {
                    return adTrackerType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdTrackerType[] $values() {
        return new AdTrackerType[]{CLICK, S2S_CONVERSION, VIDEO_MUTE, VIDEO_UNMUTE, VIDEO_PAUSE, VIDEO_START, VIDEO_FIRST_QUARTILE, VIDEO_MIDPOINT, VIDEO_THIRD_QUARTILE, VIDEO_COMPLETE};
    }

    static {
        AdTrackerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private AdTrackerType(String str, int i10, int i11) {
        this.raw = i11;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static AdTrackerType valueOf(String str) {
        return (AdTrackerType) Enum.valueOf(AdTrackerType.class, str);
    }

    public static AdTrackerType[] values() {
        return (AdTrackerType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
