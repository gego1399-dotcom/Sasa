package com.deliveryhero.perseus;

import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.c
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/deliveryhero/perseus/PerseusEnvironment;", "", "perseusEnviroment", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPerseusEnviroment", "()Ljava/lang/String;", "STAGING", "PRODUCTION", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PerseusEnvironment {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ PerseusEnvironment[] $VALUES;
    private final String perseusEnviroment;
    public static final PerseusEnvironment STAGING = new PerseusEnvironment("STAGING", 0, "https://perseus-stg.deliveryhero.net");
    public static final PerseusEnvironment PRODUCTION = new PerseusEnvironment("PRODUCTION", 1, "https://perseus-productanalytics.deliveryhero.net");

    private static final /* synthetic */ PerseusEnvironment[] $values() {
        return new PerseusEnvironment[]{STAGING, PRODUCTION};
    }

    static {
        PerseusEnvironment[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private PerseusEnvironment(String str, int i10, String str2) {
        this.perseusEnviroment = str2;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static PerseusEnvironment valueOf(String str) {
        return (PerseusEnvironment) Enum.valueOf(PerseusEnvironment.class, str);
    }

    public static PerseusEnvironment[] values() {
        return (PerseusEnvironment[]) $VALUES.clone();
    }

    public final String getPerseusEnviroment() {
        return this.perseusEnviroment;
    }
}
