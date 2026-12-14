package com.deliveryhero.adtechsdk.presentation;

import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "", "<init>", "(Ljava/lang/String;I)V", "PREVIEW", "FULLSCREEN", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoryMediaSelector {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ StoryMediaSelector[] $VALUES;
    public static final StoryMediaSelector PREVIEW = new StoryMediaSelector("PREVIEW", 0);
    public static final StoryMediaSelector FULLSCREEN = new StoryMediaSelector("FULLSCREEN", 1);

    private static final /* synthetic */ StoryMediaSelector[] $values() {
        return new StoryMediaSelector[]{PREVIEW, FULLSCREEN};
    }

    static {
        StoryMediaSelector[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private StoryMediaSelector(String str, int i10) {
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static StoryMediaSelector valueOf(String str) {
        return (StoryMediaSelector) Enum.valueOf(StoryMediaSelector.class, str);
    }

    public static StoryMediaSelector[] values() {
        return (StoryMediaSelector[]) $VALUES.clone();
    }
}
