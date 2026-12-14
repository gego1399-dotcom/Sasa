package Ia;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f7741a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f7742b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f7743c;

    static {
        c cVar = new c("MTML_INTEGRITY_DETECT", 0);
        f7741a = cVar;
        c cVar2 = new c("MTML_APP_EVENT_PREDICTION", 1);
        f7742b = cVar2;
        f7743c = new c[]{cVar, cVar2};
    }

    public static c valueOf(String value) {
        Intrinsics.d(value, "value");
        return (c) Enum.valueOf(c.class, value);
    }

    public static c[] values() {
        return (c[]) Arrays.copyOf(f7743c, 2);
    }

    public final String a() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "integrity_detect";
        }
        if (ordinal == 1) {
            return "app_event_pred";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String b() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "MTML_INTEGRITY_DETECT";
        }
        if (ordinal == 1) {
            return "MTML_APP_EVENT_PRED";
        }
        throw new NoWhenBranchMatchedException();
    }
}
