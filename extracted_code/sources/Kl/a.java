package Kl;

import Gl.A;
import Gl.I;
import Gl.u;
import Gl.v;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public static final a f9275a = new a();

    @Override // Gl.v
    public final I intercept(u uVar) {
        Ll.f fVar = (Ll.f) uVar;
        j jVar = fVar.f9899a;
        synchronized (jVar) {
            if (!jVar.n) {
                throw new IllegalStateException("released");
            }
            if (jVar.m) {
                throw new IllegalStateException("Check failed.");
            }
            if (jVar.f9320l) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.INSTANCE;
        }
        f fVar2 = jVar.f9316h;
        Intrinsics.checkNotNull(fVar2);
        A a2 = jVar.f9309a;
        fVar2.getClass();
        try {
            e eVar = new e(jVar, fVar2, fVar2.a(fVar.f9904f, fVar.f9905g, fVar.f9906h, a2.f5797f, !Intrinsics.areEqual(fVar.f9903e.f5830b, "GET")).j(a2, fVar));
            jVar.f9319k = eVar;
            jVar.f9322p = eVar;
            synchronized (jVar) {
                jVar.f9320l = true;
                jVar.m = true;
            }
            if (jVar.f9321o) {
                throw new IOException("Canceled");
            }
            return Ll.f.a(fVar, 0, eVar, null, 61).b(fVar.f9903e);
        } catch (p e10) {
            fVar2.c(e10.f9351b);
            throw e10;
        } catch (IOException e11) {
            fVar2.c(e11);
            throw new p(e11);
        }
    }
}
