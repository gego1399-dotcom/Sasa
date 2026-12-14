package P4;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final String f12308a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f12309b;

    static {
        String d7 = O4.y.d("UnfinishedWorkListener");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f12308a = d7;
        f12309b = TimeUnit.HOURS.toMillis(1L);
    }
}
