package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import md.InterfaceC4223A;

/* loaded from: classes3.dex */
public final /* synthetic */ class A6 implements InterfaceC4223A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29594b;

    public /* synthetic */ A6(int i10, Object obj) {
        this.f29593a = i10;
        this.f29594b = obj;
    }

    @Override // md.InterfaceC4223A
    public final ListenableFuture apply(Object obj) {
        switch (this.f29593a) {
            case 0:
                G6 g62 = (G6) this.f29594b;
                int i10 = ((S5) obj).f29960a;
                if ((i10 == 29501 || i10 == 29537 || i10 == 29538 || i10 == 29539 || i10 == 29540 || i10 == 29541 || i10 == 29542 || i10 == 29543 || i10 == 29544) && !g62.f29698h.b()) {
                    g62.b();
                }
                return md.P.f51802b;
            case 1:
                final C2142c7 c2142c7 = (C2142c7) this.f29594b;
                final C2162e7 c2162e7 = (C2162e7) obj;
                c2142c7.getClass();
                Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.a7
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C2162e7 c2162e72 = c2162e7;
                        C2142c7 c2142c72 = C2142c7.this;
                        C2369z5 c2369z5 = c2142c72.f30172a;
                        M2 m22 = new M2(2);
                        try {
                            C2282q7 c2282q7 = (C2282q7) c2369z5.f30527f.get();
                            Uri uri = c2142c72.f30173b;
                            M2 m23 = new M2(c2162e72);
                            m23.f29821c = new M2[]{m22};
                            return null;
                        } catch (IOException | RuntimeException e10) {
                            AbstractC2339w5.e(Level.WARNING, c2369z5.a(), e10, "Failed to update snapshot for %s flags may be stale.", c2142c72.f30174c);
                            return null;
                        }
                    }
                };
                md.U a2 = c2142c7.f30172a.a();
                md.c0 c0Var = new md.c0(callable);
                ((md.X) a2).execute(c0Var);
                return c0Var;
            case 2:
                return md.M.b(((D6) this.f29594b).apply(obj));
            case 3:
                return ((K7) this.f29594b).f29790e.Y();
            default:
                IOException iOException = (IOException) this.f29594b;
                iOException.addSuppressed((IOException) obj);
                throw iOException;
        }
    }
}
