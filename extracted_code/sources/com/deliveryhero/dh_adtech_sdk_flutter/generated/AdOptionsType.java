package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import P4.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptionsType;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "VIDEO", "STORY", "OPEN_MEASUREMENT", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdOptionsType {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ AdOptionsType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final AdOptionsType VIDEO = new AdOptionsType("VIDEO", 0, 0);
    public static final AdOptionsType STORY = new AdOptionsType("STORY", 1, 1);
    public static final AdOptionsType OPEN_MEASUREMENT = new AdOptionsType("OPEN_MEASUREMENT", 2, 2);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptionsType$Companion;", "", "<init>", "()V", "ofRaw", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptionsType;", "raw", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdOptionsType ofRaw(int raw) {
            for (AdOptionsType adOptionsType : AdOptionsType.values()) {
                if (adOptionsType.getRaw() == raw) {
                    return adOptionsType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdOptionsType[] $values() {
        return new AdOptionsType[]{VIDEO, STORY, OPEN_MEASUREMENT};
    }

    static {
        AdOptionsType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private AdOptionsType(String str, int i10, int i11) {
        this.raw = i11;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static AdOptionsType valueOf(String str) {
        return (AdOptionsType) Enum.valueOf(AdOptionsType.class, str);
    }

    public static AdOptionsType[] values() {
        return (AdOptionsType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
