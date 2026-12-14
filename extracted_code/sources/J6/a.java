package J6;

import C6.h;
import C6.i;
import Fi.N;
import I6.g;
import I6.n;
import I6.o;
import I6.p;
import I6.q;
import com.bumptech.glide.load.data.k;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class a implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final h f8257b = h.b(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* renamed from: a, reason: collision with root package name */
    public final N f8258a;

    public a(N n) {
        this.f8258a = n;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, i iVar) {
        g gVar = (g) obj;
        N n = this.f8258a;
        if (n != null) {
            n nVar = (n) n.f5207b;
            o a2 = o.a(gVar);
            Object c2 = nVar.c(a2);
            ArrayDeque arrayDeque = o.f7549b;
            synchronized (arrayDeque) {
                arrayDeque.offer(a2);
            }
            g gVar2 = (g) c2;
            if (gVar2 == null) {
                nVar.f(o.a(gVar), gVar);
            } else {
                gVar = gVar2;
            }
        }
        return new p(gVar, new k(gVar, ((Integer) iVar.c(f8257b)).intValue()));
    }

    @Override // I6.q
    public final /* bridge */ /* synthetic */ boolean b(Object obj) {
        return true;
    }
}
