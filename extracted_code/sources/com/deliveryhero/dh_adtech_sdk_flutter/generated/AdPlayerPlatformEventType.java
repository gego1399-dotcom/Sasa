package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import P4.y;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventType;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "READY", "PLAYING", "BUFFERING", "PAUSED", "COMPLETED", "PROGRESS_UPDATE", "VOLUME_CHANGE", "SIZE_CHANGE", Param.ERROR, "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayerPlatformEventType {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ AdPlayerPlatformEventType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final AdPlayerPlatformEventType READY = new AdPlayerPlatformEventType("READY", 0, 0);
    public static final AdPlayerPlatformEventType PLAYING = new AdPlayerPlatformEventType("PLAYING", 1, 1);
    public static final AdPlayerPlatformEventType BUFFERING = new AdPlayerPlatformEventType("BUFFERING", 2, 2);
    public static final AdPlayerPlatformEventType PAUSED = new AdPlayerPlatformEventType("PAUSED", 3, 3);
    public static final AdPlayerPlatformEventType COMPLETED = new AdPlayerPlatformEventType("COMPLETED", 4, 4);
    public static final AdPlayerPlatformEventType PROGRESS_UPDATE = new AdPlayerPlatformEventType("PROGRESS_UPDATE", 5, 5);
    public static final AdPlayerPlatformEventType VOLUME_CHANGE = new AdPlayerPlatformEventType("VOLUME_CHANGE", 6, 6);
    public static final AdPlayerPlatformEventType SIZE_CHANGE = new AdPlayerPlatformEventType("SIZE_CHANGE", 7, 7);
    public static final AdPlayerPlatformEventType ERROR = new AdPlayerPlatformEventType(Param.ERROR, 8, 8);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventType$Companion;", "", "<init>", "()V", "ofRaw", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventType;", "raw", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdPlayerPlatformEventType ofRaw(int raw) {
            for (AdPlayerPlatformEventType adPlayerPlatformEventType : AdPlayerPlatformEventType.values()) {
                if (adPlayerPlatformEventType.getRaw() == raw) {
                    return adPlayerPlatformEventType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdPlayerPlatformEventType[] $values() {
        return new AdPlayerPlatformEventType[]{READY, PLAYING, BUFFERING, PAUSED, COMPLETED, PROGRESS_UPDATE, VOLUME_CHANGE, SIZE_CHANGE, ERROR};
    }

    static {
        AdPlayerPlatformEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private AdPlayerPlatformEventType(String str, int i10, int i11) {
        this.raw = i11;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static AdPlayerPlatformEventType valueOf(String str) {
        return (AdPlayerPlatformEventType) Enum.valueOf(AdPlayerPlatformEventType.class, str);
    }

    public static AdPlayerPlatformEventType[] values() {
        return (AdPlayerPlatformEventType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
