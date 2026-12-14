package L6;

import Ak.C0104a;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;
import vi.C5066c;

/* renamed from: L6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0575a implements C6.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9737a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9738b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9739c;

    public /* synthetic */ C0575a(int i10, Object obj, Object obj2) {
        this.f9737a = i10;
        this.f9738b = obj;
        this.f9739c = obj2;
    }

    @Override // C6.k
    public final E6.E a(Object obj, int i10, int i11, C6.i iVar) {
        boolean z5;
        x xVar;
        Y6.f fVar;
        switch (this.f9737a) {
            case 0:
                E6.E a2 = ((C6.k) this.f9738b).a(obj, i10, i11, iVar);
                Resources resources = (Resources) this.f9739c;
                if (a2 == null) {
                    return null;
                }
                return new C0577c(resources, a2);
            case 1:
                E6.E c2 = ((N6.e) this.f9738b).c((Uri) obj, iVar);
                if (c2 == null) {
                    return null;
                }
                return q.a((F6.a) this.f9739c, (Drawable) ((N6.d) c2).get(), i10, i11);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof x) {
                    xVar = (x) inputStream;
                    z5 = false;
                } else {
                    z5 = true;
                    xVar = new x(inputStream, (F6.f) this.f9739c);
                }
                ArrayDeque arrayDeque = Y6.f.f18671c;
                synchronized (arrayDeque) {
                    fVar = (Y6.f) arrayDeque.poll();
                }
                if (fVar == null) {
                    fVar = new Y6.f();
                }
                Y6.f fVar2 = fVar;
                fVar2.f18672a = xVar;
                C0104a c0104a = new C0104a(fVar2);
                Y.i iVar2 = new Y.i(xVar, fVar2, false);
                try {
                    o oVar = (o) this.f9738b;
                    C0577c a10 = oVar.a(new C5066c(c0104a, oVar.f9773d, oVar.f9772c), i10, i11, iVar, iVar2);
                    fVar2.f18673b = null;
                    fVar2.f18672a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(fVar2);
                    }
                    if (z5) {
                        xVar.release();
                    }
                    return a10;
                } catch (Throwable th2) {
                    fVar2.f18673b = null;
                    fVar2.f18672a = null;
                    ArrayDeque arrayDeque2 = Y6.f.f18671c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(fVar2);
                        if (!z5) {
                            throw th2;
                        }
                        xVar.release();
                        throw th2;
                    }
                }
        }
    }

    @Override // C6.k
    public final boolean b(Object obj, C6.i iVar) {
        switch (this.f9737a) {
            case 0:
                return ((C6.k) this.f9738b).b(obj, iVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    public C0575a(Resources resources, C6.k kVar) {
        this.f9737a = 0;
        this.f9739c = resources;
        this.f9738b = kVar;
    }
}
