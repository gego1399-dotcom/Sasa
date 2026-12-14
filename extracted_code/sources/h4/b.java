package h4;

import dc.C2912h0;
import de.C2960k;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final C2960k f46141c = new C2960k(26);

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f46142d = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f46143a;

    /* renamed from: b, reason: collision with root package name */
    public final C2912h0 f46144b;

    public b(String filename, boolean z5) {
        ReentrantLock reentrantLock;
        Intrinsics.d(filename, "filename");
        synchronized (f46141c) {
            try {
                LinkedHashMap linkedHashMap = f46142d;
                Object obj = linkedHashMap.get(filename);
                if (obj == null) {
                    obj = new ReentrantLock();
                    linkedHashMap.put(filename, obj);
                }
                reentrantLock = (ReentrantLock) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f46143a = reentrantLock;
        this.f46144b = z5 ? new C2912h0(filename, 7) : null;
    }
}
