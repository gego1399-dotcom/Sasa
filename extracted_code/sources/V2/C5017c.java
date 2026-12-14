package v2;

import Rh.C;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nc.C4413s;

/* renamed from: v2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5017c {

    /* renamed from: a, reason: collision with root package name */
    public final C4413s f56610a = new C4413s(10);

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f56611b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f56612c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f56613d;

    public static void b(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                C.x(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void a(AutoCloseable closeable) {
        Intrinsics.d(closeable, "closeable");
        if (this.f56613d) {
            b(closeable);
            return;
        }
        synchronized (this.f56610a) {
            this.f56612c.add(closeable);
            Unit unit = Unit.INSTANCE;
        }
    }
}
