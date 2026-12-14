package X4;

import O4.y;
import P4.C0686e;
import P4.C0692k;
import P4.K;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final C0686e f18286a;

    /* renamed from: b, reason: collision with root package name */
    public final C0692k f18287b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f18288c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18289d;

    public l(C0686e processor, C0692k token, boolean z5, int i10) {
        Intrinsics.d(processor, "processor");
        Intrinsics.d(token, "token");
        this.f18286a = processor;
        this.f18287b = token;
        this.f18288c = z5;
        this.f18289d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K b7;
        if (this.f18288c) {
            C0686e c0686e = this.f18286a;
            C0692k c0692k = this.f18287b;
            int i10 = this.f18289d;
            c0686e.getClass();
            String str = c0692k.f12300a.f17570a;
            synchronized (c0686e.f12287k) {
                b7 = c0686e.b(str);
            }
            C0686e.d(b7, i10);
        } else {
            C0686e c0686e2 = this.f18286a;
            C0692k c0692k2 = this.f18287b;
            int i11 = this.f18289d;
            c0686e2.getClass();
            String str2 = c0692k2.f12300a.f17570a;
            synchronized (c0686e2.f12287k) {
                try {
                    if (c0686e2.f12282f.get(str2) != null) {
                        y.c().getClass();
                    } else {
                        Set set = (Set) c0686e2.f12284h.get(str2);
                        if (set != null && set.contains(c0692k2)) {
                            C0686e.d(c0686e2.b(str2), i11);
                        }
                    }
                } finally {
                }
            }
        }
        y c2 = y.c();
        y.d("StopWorkRunnable");
        String str3 = this.f18287b.f12300a.f17570a;
        c2.getClass();
    }
}
