package E6;

import Fi.N;
import java.io.File;

/* loaded from: classes3.dex */
public final class n implements Y6.h {

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f4073a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4074b;

    public /* synthetic */ n(Object obj) {
        this.f4074b = obj;
    }

    public G6.a a() {
        if (((G6.a) this.f4073a) == null) {
            synchronized (this) {
                try {
                    if (((G6.a) this.f4073a) == null) {
                        File cacheDir = ((G6.e) ((N) this.f4074b).f5207b).f5566b.getCacheDir();
                        G6.d dVar = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            dVar = new G6.d();
                            dVar.f5563d = new io.sentry.internal.debugmeta.b(8);
                            dVar.f5562c = file;
                            dVar.f5560a = 262144000L;
                            dVar.f5561b = new Y.i(10);
                        }
                        this.f4073a = dVar;
                    }
                    if (((G6.a) this.f4073a) == null) {
                        this.f4073a = new v(9);
                    }
                } finally {
                }
            }
        }
        return (G6.a) this.f4073a;
    }

    @Override // Y6.h
    public Object get() {
        if (this.f4073a == null) {
            synchronized (this) {
                try {
                    if (this.f4073a == null) {
                        Object obj = ((Y6.h) this.f4074b).get();
                        Y6.g.c(obj, "Argument must not be null");
                        this.f4073a = obj;
                    }
                } finally {
                }
            }
        }
        return this.f4073a;
    }
}
