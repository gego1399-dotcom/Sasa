package D4;

import android.webkit.TracingController;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutorService;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

/* loaded from: classes3.dex */
public final class q extends C4.m {

    /* renamed from: a, reason: collision with root package name */
    public TracingController f3323a;

    /* renamed from: b, reason: collision with root package name */
    public TracingControllerBoundaryInterface f3324b;

    @Override // C4.m
    public final boolean b() {
        C0254b c0254b = z.u;
        if (c0254b.a()) {
            if (this.f3323a == null) {
                this.f3323a = D0.o.n();
            }
            return D0.o.t(this.f3323a);
        }
        if (!c0254b.b()) {
            throw z.a();
        }
        if (this.f3324b == null) {
            this.f3324b = B.f3292a.getTracingController();
        }
        return this.f3324b.isTracing();
    }

    @Override // C4.m
    public final void c(C4.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Tracing config must be non null");
        }
        C0254b c0254b = z.u;
        if (c0254b.a()) {
            if (this.f3323a == null) {
                this.f3323a = D0.o.n();
            }
            D0.o.H(this.f3323a, kVar);
        } else {
            if (!c0254b.b()) {
                throw z.a();
            }
            if (this.f3324b == null) {
                this.f3324b = B.f3292a.getTracingController();
            }
            this.f3324b.start(kVar.f2553a, kVar.f2554b, kVar.f2555c);
        }
    }

    @Override // C4.m
    public final boolean d(FileOutputStream fileOutputStream, ExecutorService executorService) {
        C0254b c0254b = z.u;
        if (c0254b.a()) {
            if (this.f3323a == null) {
                this.f3323a = D0.o.n();
            }
            return D0.o.I(this.f3323a, fileOutputStream, executorService);
        }
        if (!c0254b.b()) {
            throw z.a();
        }
        if (this.f3324b == null) {
            this.f3324b = B.f3292a.getTracingController();
        }
        return this.f3324b.stop(fileOutputStream, executorService);
    }
}
