package Kl;

import C2.C0210c;
import Gl.C0404a;
import Gl.M;
import Gl.t;
import Nl.C0629a;
import Nl.E;
import Nl.EnumC0630b;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final o f9296a;

    /* renamed from: b, reason: collision with root package name */
    public final C0404a f9297b;

    /* renamed from: c, reason: collision with root package name */
    public final j f9298c;

    /* renamed from: d, reason: collision with root package name */
    public q f9299d;

    /* renamed from: e, reason: collision with root package name */
    public C0210c f9300e;

    /* renamed from: f, reason: collision with root package name */
    public int f9301f;

    /* renamed from: g, reason: collision with root package name */
    public int f9302g;

    /* renamed from: h, reason: collision with root package name */
    public int f9303h;

    /* renamed from: i, reason: collision with root package name */
    public M f9304i;

    public f(o connectionPool, C0404a c0404a, j jVar) {
        Intrinsics.d(connectionPool, "connectionPool");
        this.f9296a = connectionPool;
        this.f9297b = c0404a;
        this.f9298c = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Kl.n a(int r13, int r14, int r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Kl.f.a(int, int, int, boolean, boolean):Kl.n");
    }

    public final boolean b(t url) {
        Intrinsics.d(url, "url");
        t tVar = this.f9297b.f5890h;
        return url.f5985e == tVar.f5985e && Intrinsics.areEqual(url.f5984d, tVar.f5984d);
    }

    public final void c(IOException e10) {
        Intrinsics.d(e10, "e");
        this.f9304i = null;
        if ((e10 instanceof E) && ((E) e10).f10868a == EnumC0630b.REFUSED_STREAM) {
            this.f9301f++;
        } else if (e10 instanceof C0629a) {
            this.f9302g++;
        } else {
            this.f9303h++;
        }
    }
}
