package B5;

import com.braze.Braze;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes3.dex */
public final /* synthetic */ class I implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1505a;

    public /* synthetic */ I(int i10) {
        this.f1505a = i10;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String name) {
        boolean wipeData$lambda$37;
        boolean wipeData$lambda$41;
        switch (this.f1505a) {
            case 0:
                wipeData$lambda$37 = Braze.Companion.wipeData$lambda$37(file, name);
                return wipeData$lambda$37;
            case 1:
                wipeData$lambda$41 = Braze.Companion.wipeData$lambda$41(file, name);
                return wipeData$lambda$41;
            case 2:
                Intrinsics.c(name, "name");
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1))).c(name);
            default:
                return name.startsWith("event") && !name.endsWith("_");
        }
    }
}
