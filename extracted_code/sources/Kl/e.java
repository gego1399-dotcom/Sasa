package Kl;

import Gl.H;
import Nl.C0629a;
import Nl.EnumC0630b;
import Vl.C;
import Vl.E;
import com.google.android.gms.internal.measurement.C2132b7;
import com.google.android.gms.internal.measurement.C2141c6;
import com.google.android.gms.internal.measurement.C2162e7;
import com.google.android.gms.internal.measurement.C2182g7;
import com.google.android.gms.internal.measurement.R5;
import com.google.android.gms.internal.measurement.W5;
import com.google.android.gms.internal.measurement.Z5;
import hd.N;
import hd.S;
import hd.q0;
import hd.s0;
import java.io.IOException;
import java.net.Socket;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f9291a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9292b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9293c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9294d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f9295e;

    public e(C2141c6 c2141c6, C2132b7 c2132b7) {
        q0 d7;
        this.f9291a = true;
        Z5 z5 = c2141c6.f30169a;
        W5 w52 = c2141c6.f30170b;
        if (z5.e().isEmpty()) {
            W5.z().equals(w52);
        }
        this.f9292b = w52.s();
        this.f9293c = w52.t();
        w52.getClass();
        w52.getClass();
        Map x10 = w52.w() == 0 ? null : w52.x();
        if (x10 != null) {
            S.A(x10.keySet());
        } else {
            Object[] objArr = s0.f46330i;
        }
        Z5 z52 = c2141c6.f30169a;
        if (w52.w() > 0) {
            Collection<R5> values = w52.x().values();
            if (values == null) {
                d7 = q0.f46321g;
            } else {
                Ll.g a2 = N.a();
                for (R5 r5 : values) {
                    int G5 = r5.G();
                    int i10 = G5 - 1;
                    if (G5 == 0) {
                        throw null;
                    }
                    if (i10 == 0) {
                        a2.g(r5.s(), Long.valueOf(r5.t()));
                    } else if (i10 == 1) {
                        a2.g(r5.s(), Boolean.valueOf(r5.u()));
                    } else if (i10 == 2) {
                        a2.g(r5.s(), Double.valueOf(r5.v()));
                    } else if (i10 == 3) {
                        a2.g(r5.s(), r5.w());
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(r5.s())));
                        }
                        a2.g(r5.s(), r5.x().A());
                    }
                }
                d7 = a2.d(false);
            }
            z52 = Z5.a(z52, d7);
        }
        int f6 = z52.f() + 3;
        Vb.c.i(f6, "expectedSize");
        Ll.g gVar = new Ll.g(f6, 2);
        z52.c(gVar);
        gVar.g("__phenotype_server_token", w52.u());
        gVar.g("__phenotype_snapshot_token", w52.s());
        gVar.g("__phenotype_configuration_version", Long.valueOf(w52.v()));
        this.f9294d = gVar.d(false);
        this.f9295e = c2132b7;
    }

    public IOException a(boolean z5, boolean z6, IOException iOException) {
        j jVar = (j) this.f9292b;
        if (iOException != null) {
            d(iOException);
        }
        return jVar.h(this, z6, z5, iOException);
    }

    public m b() {
        j jVar = (j) this.f9292b;
        if (jVar.f9318j) {
            throw new IllegalStateException("Check failed.");
        }
        jVar.f9318j = true;
        jVar.f9313e.j();
        n b7 = ((Ll.d) this.f9294d).b();
        b7.getClass();
        Socket socket = b7.f9334d;
        Intrinsics.checkNotNull(socket);
        E e10 = b7.f9338h;
        Intrinsics.checkNotNull(e10);
        C c2 = b7.f9339i;
        Intrinsics.checkNotNull(c2);
        socket.setSoTimeout(0);
        b7.k();
        return new m(e10, c2, this);
    }

    public H c(boolean z5) {
        try {
            H f6 = ((Ll.d) this.f9294d).f(z5);
            if (f6 == null) {
                return f6;
            }
            f6.m = this;
            return f6;
        } catch (IOException e10) {
            d(e10);
            throw e10;
        }
    }

    public void d(IOException iOException) {
        this.f9291a = true;
        ((f) this.f9293c).c(iOException);
        n b7 = ((Ll.d) this.f9294d).b();
        j jVar = (j) this.f9292b;
        synchronized (b7) {
            try {
                if (!(iOException instanceof Nl.E)) {
                    if (!(b7.f9337g != null) || (iOException instanceof C0629a)) {
                        b7.f9340j = true;
                        if (b7.m == 0) {
                            n.d(jVar.f9309a, b7.f9332b, iOException);
                            b7.f9342l++;
                        }
                    }
                } else if (((Nl.E) iOException).f10868a == EnumC0630b.REFUSED_STREAM) {
                    int i10 = b7.n + 1;
                    b7.n = i10;
                    if (i10 > 1) {
                        b7.f9340j = true;
                        b7.f9342l++;
                    }
                } else if (((Nl.E) iOException).f10868a != EnumC0630b.CANCEL || !jVar.f9321o) {
                    b7.f9340j = true;
                    b7.f9342l++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public e(C2162e7 c2162e7, C2132b7 c2132b7) {
        this.f9291a = false;
        C2162e7.z().equals(c2162e7);
        this.f9292b = c2162e7.s();
        this.f9293c = c2162e7.t();
        int i10 = S.f46242c;
        Object[] objArr = s0.f46330i;
        int x10 = c2162e7.x() + 3;
        Vb.c.i(x10, "expectedSize");
        Ll.g gVar = new Ll.g(x10, 2);
        for (C2182g7 c2182g7 : c2162e7.w()) {
            int F5 = c2182g7.F();
            int i11 = F5 - 1;
            if (F5 == 0) {
                throw null;
            }
            if (i11 == 0) {
                gVar.g(c2182g7.s(), Long.valueOf(c2182g7.t()));
            } else if (i11 == 1) {
                gVar.g(c2182g7.s(), Boolean.valueOf(c2182g7.u()));
            } else if (i11 == 2) {
                gVar.g(c2182g7.s(), Double.valueOf(c2182g7.v()));
            } else if (i11 == 3) {
                gVar.g(c2182g7.s(), c2182g7.w());
            } else if (i11 == 4) {
                gVar.g(c2182g7.s(), c2182g7.x().A());
            }
        }
        gVar.g("__phenotype_server_token", c2162e7.u());
        gVar.g("__phenotype_snapshot_token", c2162e7.s());
        gVar.g("__phenotype_configuration_version", Long.valueOf(c2162e7.v()));
        this.f9294d = gVar.d(false);
        this.f9295e = c2132b7;
    }

    public e(String str, String str2, String str3, String str4, boolean z5) {
        this.f9292b = str == null ? "libapp.so" : str;
        this.f9293c = str2 == null ? "flutter_assets" : str2;
        this.f9295e = str4;
        this.f9294d = str3 == null ? "" : str3;
        this.f9291a = z5;
    }

    public e(j jVar, f finder, Ll.d dVar) {
        Intrinsics.d(finder, "finder");
        this.f9292b = jVar;
        this.f9293c = finder;
        this.f9294d = dVar;
        this.f9295e = dVar.b();
    }
}
