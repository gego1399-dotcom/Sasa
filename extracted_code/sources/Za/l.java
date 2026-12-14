package za;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f59119a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f59120b;

    /* renamed from: c, reason: collision with root package name */
    public static final l f59121c;

    /* renamed from: d, reason: collision with root package name */
    public static final l f59122d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ l[] f59123e;

    static {
        l lVar = new l("EXPLICIT", 0);
        f59119a = lVar;
        l lVar2 = new l("TIMER", 1);
        f59120b = lVar2;
        l lVar3 = new l("SESSION_CHANGE", 2);
        l lVar4 = new l("PERSISTED_EVENTS", 3);
        l lVar5 = new l("EVENT_THRESHOLD", 4);
        f59121c = lVar5;
        l lVar6 = new l("EAGER_FLUSHING_EVENT", 5);
        f59122d = lVar6;
        f59123e = new l[]{lVar, lVar2, lVar3, lVar4, lVar5, lVar6};
    }

    public static l valueOf(String value) {
        Intrinsics.d(value, "value");
        return (l) Enum.valueOf(l.class, value);
    }

    public static l[] values() {
        return (l[]) Arrays.copyOf(f59123e, 6);
    }
}
