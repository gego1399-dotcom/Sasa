package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import P4.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerStoryMediaSelector;", "", "raw", "", "<init>", "(Ljava/lang/String;II)V", "getRaw", "()I", "PREVIEW", "FULLSCREEN", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayerStoryMediaSelector {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ AdPlayerStoryMediaSelector[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final AdPlayerStoryMediaSelector PREVIEW = new AdPlayerStoryMediaSelector("PREVIEW", 0, 0);
    public static final AdPlayerStoryMediaSelector FULLSCREEN = new AdPlayerStoryMediaSelector("FULLSCREEN", 1, 1);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerStoryMediaSelector$Companion;", "", "<init>", "()V", "ofRaw", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerStoryMediaSelector;", "raw", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdPlayerStoryMediaSelector ofRaw(int raw) {
            for (AdPlayerStoryMediaSelector adPlayerStoryMediaSelector : AdPlayerStoryMediaSelector.values()) {
                if (adPlayerStoryMediaSelector.getRaw() == raw) {
                    return adPlayerStoryMediaSelector;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AdPlayerStoryMediaSelector[] $values() {
        return new AdPlayerStoryMediaSelector[]{PREVIEW, FULLSCREEN};
    }

    static {
        AdPlayerStoryMediaSelector[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        INSTANCE = new Companion(null);
    }

    private AdPlayerStoryMediaSelector(String str, int i10, int i11) {
        this.raw = i11;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static AdPlayerStoryMediaSelector valueOf(String str) {
        return (AdPlayerStoryMediaSelector) Enum.valueOf(AdPlayerStoryMediaSelector.class, str);
    }

    public static AdPlayerStoryMediaSelector[] values() {
        return (AdPlayerStoryMediaSelector[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
