package D4;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* loaded from: classes3.dex */
public final class l extends C4.e {

    /* renamed from: a, reason: collision with root package name */
    public ProxyControllerBoundaryInterface f3312a;

    @Override // C4.e
    public final void a(Runnable runnable, Executor executor) {
        if (!z.f3370z.b()) {
            throw z.a();
        }
        if (this.f3312a == null) {
            this.f3312a = B.f3292a.getProxyController();
        }
        this.f3312a.clearProxyOverride(runnable, executor);
    }

    @Override // C4.e
    public final void c(C4.c cVar, Executor executor, Runnable runnable) {
        C0254b c0254b = z.f3370z;
        C0254b c0254b2 = z.f3342F;
        List unmodifiableList = Collections.unmodifiableList(cVar.f2548a);
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, unmodifiableList.size(), 2);
        for (int i10 = 0; i10 < unmodifiableList.size(); i10++) {
            strArr[i10][0] = ((C4.b) unmodifiableList.get(i10)).f2546a;
            strArr[i10][1] = ((C4.b) unmodifiableList.get(i10)).f2547b;
        }
        String[] strArr2 = (String[]) Collections.unmodifiableList(cVar.f2549b).toArray(new String[0]);
        if (c0254b.b() && !cVar.f2550c) {
            if (this.f3312a == null) {
                this.f3312a = B.f3292a.getProxyController();
            }
            this.f3312a.setProxyOverride(strArr, strArr2, runnable, executor);
        } else {
            if (!c0254b.b() || !c0254b2.b()) {
                throw z.a();
            }
            if (this.f3312a == null) {
                this.f3312a = B.f3292a.getProxyController();
            }
            this.f3312a.setProxyOverride(strArr, strArr2, runnable, executor, cVar.f2550c);
        }
    }
}
