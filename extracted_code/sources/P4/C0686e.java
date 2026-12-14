package P4;

import O4.C0635b;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: P4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0686e implements V4.a {

    /* renamed from: l, reason: collision with root package name */
    public static final String f12276l = O4.y.d("Processor");

    /* renamed from: b, reason: collision with root package name */
    public final Context f12278b;

    /* renamed from: c, reason: collision with root package name */
    public final C0635b f12279c;

    /* renamed from: d, reason: collision with root package name */
    public final Y4.b f12280d;

    /* renamed from: e, reason: collision with root package name */
    public final WorkDatabase f12281e;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f12283g = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f12282f = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f12285i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f12286j = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f12277a = null;

    /* renamed from: k, reason: collision with root package name */
    public final Object f12287k = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f12284h = new HashMap();

    public C0686e(Context context, C0635b c0635b, Y4.b bVar, WorkDatabase workDatabase) {
        this.f12278b = context;
        this.f12279c = c0635b;
        this.f12280d = bVar;
        this.f12281e = workDatabase;
    }

    public static boolean d(K k10, int i10) {
        if (k10 == null) {
            O4.y.c().getClass();
            return false;
        }
        k10.n.C(new z(i10));
        O4.y.c().getClass();
        return true;
    }

    public final void a(InterfaceC0683b interfaceC0683b) {
        synchronized (this.f12287k) {
            this.f12286j.add(interfaceC0683b);
        }
    }

    public final K b(String str) {
        K k10 = (K) this.f12282f.remove(str);
        boolean z5 = k10 != null;
        if (!z5) {
            k10 = (K) this.f12283g.remove(str);
        }
        this.f12284h.remove(str);
        if (z5) {
            synchronized (this.f12287k) {
                try {
                    if (this.f12282f.isEmpty()) {
                        try {
                            this.f12278b.startService(V4.b.c(this.f12278b));
                        } catch (Throwable th2) {
                            O4.y.c().b(f12276l, "Unable to stop foreground service", th2);
                        }
                        PowerManager.WakeLock wakeLock = this.f12277a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f12277a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return k10;
    }

    public final K c(String str) {
        K k10 = (K) this.f12282f.get(str);
        return k10 == null ? (K) this.f12283g.get(str) : k10;
    }

    public final void e(W4.i iVar) {
        this.f12280d.f18635d.execute(new A2.j(16, this, iVar));
    }
}
