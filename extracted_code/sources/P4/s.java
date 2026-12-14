package P4;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final String f12321a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f12322b;

    static {
        String d7 = O4.y.d("WrkDbPathHelper");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f12321a = d7;
        f12322b = new String[]{"-journal", "-shm", "-wal"};
    }
}
