package io.sentry.android.replay.util;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e SOC_MODEL = new e("SOC_MODEL", 0);
    public static final e SOC_MANUFACTURER = new e("SOC_MANUFACTURER", 1);

    private static final /* synthetic */ e[] $values() {
        return new e[]{SOC_MODEL, SOC_MANUFACTURER};
    }

    static {
        e[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private e(String str, int i10) {
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
