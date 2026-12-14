package O4;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0644k implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0644k f11132a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC0644k[] f11133b;

    static {
        EnumC0644k enumC0644k = new EnumC0644k("INSTANCE", 0);
        f11132a = enumC0644k;
        EnumC0644k[] enumC0644kArr = {enumC0644k};
        f11133b = enumC0644kArr;
        P4.y.P(enumC0644kArr);
    }

    public static EnumC0644k valueOf(String str) {
        return (EnumC0644k) Enum.valueOf(EnumC0644k.class, str);
    }

    public static EnumC0644k[] values() {
        return (EnumC0644k[]) f11133b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        Intrinsics.d(command, "command");
        command.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
