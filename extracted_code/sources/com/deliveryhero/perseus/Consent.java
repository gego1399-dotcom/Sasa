package com.deliveryhero.perseus;

import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/deliveryhero/perseus/Consent;", "", "stringRepresentation", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringRepresentation", "()Ljava/lang/String;", "ESSENTIAL", "ESSENTIAL_FUNCTIONAL", "ESSENTIAL_MARKETING", "ESSENTIAL_FUNCTIONAL_MARKETING", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Consent {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ Consent[] $VALUES;
    private final String stringRepresentation;
    public static final Consent ESSENTIAL = new Consent("ESSENTIAL", 0, "essential");
    public static final Consent ESSENTIAL_FUNCTIONAL = new Consent("ESSENTIAL_FUNCTIONAL", 1, "essential_functional");
    public static final Consent ESSENTIAL_MARKETING = new Consent("ESSENTIAL_MARKETING", 2, "essential_marketing");
    public static final Consent ESSENTIAL_FUNCTIONAL_MARKETING = new Consent("ESSENTIAL_FUNCTIONAL_MARKETING", 3, "essential_functional_marketing");

    private static final /* synthetic */ Consent[] $values() {
        return new Consent[]{ESSENTIAL, ESSENTIAL_FUNCTIONAL, ESSENTIAL_MARKETING, ESSENTIAL_FUNCTIONAL_MARKETING};
    }

    static {
        Consent[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private Consent(String str, int i10, String str2) {
        this.stringRepresentation = str2;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static Consent valueOf(String str) {
        return (Consent) Enum.valueOf(Consent.class, str);
    }

    public static Consent[] values() {
        return (Consent[]) $VALUES.clone();
    }

    public final String getStringRepresentation() {
        return this.stringRepresentation;
    }
}
