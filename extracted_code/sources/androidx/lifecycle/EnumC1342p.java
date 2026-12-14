package androidx.lifecycle;

import kotlin.NoWhenBranchMatchedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1342p {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ EnumC1342p[] $VALUES;
    public static final C1340n Companion;
    public static final EnumC1342p ON_ANY;
    public static final EnumC1342p ON_CREATE;
    public static final EnumC1342p ON_DESTROY;
    public static final EnumC1342p ON_PAUSE;
    public static final EnumC1342p ON_RESUME;
    public static final EnumC1342p ON_START;
    public static final EnumC1342p ON_STOP;

    static {
        EnumC1342p enumC1342p = new EnumC1342p("ON_CREATE", 0);
        ON_CREATE = enumC1342p;
        EnumC1342p enumC1342p2 = new EnumC1342p("ON_START", 1);
        ON_START = enumC1342p2;
        EnumC1342p enumC1342p3 = new EnumC1342p("ON_RESUME", 2);
        ON_RESUME = enumC1342p3;
        EnumC1342p enumC1342p4 = new EnumC1342p("ON_PAUSE", 3);
        ON_PAUSE = enumC1342p4;
        EnumC1342p enumC1342p5 = new EnumC1342p("ON_STOP", 4);
        ON_STOP = enumC1342p5;
        EnumC1342p enumC1342p6 = new EnumC1342p("ON_DESTROY", 5);
        ON_DESTROY = enumC1342p6;
        EnumC1342p enumC1342p7 = new EnumC1342p("ON_ANY", 6);
        ON_ANY = enumC1342p7;
        EnumC1342p[] enumC1342pArr = {enumC1342p, enumC1342p2, enumC1342p3, enumC1342p4, enumC1342p5, enumC1342p6, enumC1342p7};
        $VALUES = enumC1342pArr;
        $ENTRIES = P4.y.P(enumC1342pArr);
        Companion = new C1340n();
    }

    public static EnumC1342p valueOf(String str) {
        return (EnumC1342p) Enum.valueOf(EnumC1342p.class, str);
    }

    public static EnumC1342p[] values() {
        return (EnumC1342p[]) $VALUES.clone();
    }

    public final EnumC1343q a() {
        switch (AbstractC1341o.f21739a[ordinal()]) {
            case 1:
            case 2:
                return EnumC1343q.f21742c;
            case 3:
            case 4:
                return EnumC1343q.f21743d;
            case 5:
                return EnumC1343q.f21744e;
            case 6:
                return EnumC1343q.f21740a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
