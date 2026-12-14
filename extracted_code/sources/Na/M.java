package Na;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10620a;

    public /* synthetic */ M(int i10) {
        this.f10620a = i10;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String name) {
        switch (this.f10620a) {
            case 0:
                return Pattern.matches("cpu[0-9]+", name);
            case 1:
                return name.startsWith("aqs.");
            case 2:
                return name.startsWith(".ae");
            case 3:
                Intrinsics.c(name, "name");
                return new Regex(String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3))).c(name);
            case 4:
                Intrinsics.c(name, "name");
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1))).c(name);
            case 5:
                Intrinsics.c(name, "name");
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1))).c(name);
            case 6:
                return name.startsWith("event");
            default:
                return name.endsWith(".envelope");
        }
    }
}
