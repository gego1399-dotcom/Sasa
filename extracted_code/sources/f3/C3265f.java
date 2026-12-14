package f3;

import android.text.TextUtils;
import hd.AbstractC3592y;
import hd.k0;
import hd.u0;
import java.util.Objects;

/* renamed from: f3.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3265f extends o implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public final int f44442e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f44443f;

    /* renamed from: g, reason: collision with root package name */
    public final String f44444g;

    /* renamed from: h, reason: collision with root package name */
    public final C3269j f44445h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f44446i;

    /* renamed from: j, reason: collision with root package name */
    public final int f44447j;

    /* renamed from: k, reason: collision with root package name */
    public final int f44448k;

    /* renamed from: l, reason: collision with root package name */
    public final int f44449l;
    public final int m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f44450o;

    /* renamed from: p, reason: collision with root package name */
    public final int f44451p;

    /* renamed from: q, reason: collision with root package name */
    public final int f44452q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f44453r;

    /* renamed from: s, reason: collision with root package name */
    public final int f44454s;

    /* renamed from: t, reason: collision with root package name */
    public final int f44455t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final int f44456v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f44457w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f44458x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f44459y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0 A[LOOP:1: B:36:0x00ed->B:38:0x00f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3265f(int r8, z2.S r9, int r10, f3.C3269j r11, int r12, boolean r13, f3.C3264e r14, int r15) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.C3265f.<init>(int, z2.S, int, f3.j, int, boolean, f3.e, int):void");
    }

    @Override // f3.o
    public final int a() {
        return this.f44442e;
    }

    @Override // f3.o
    public final boolean b(o oVar) {
        int i10;
        String str;
        C3265f c3265f = (C3265f) oVar;
        androidx.media3.common.b bVar = c3265f.f44499d;
        this.f44445h.getClass();
        androidx.media3.common.b bVar2 = this.f44499d;
        int i11 = bVar2.f21786F;
        if (i11 == -1 || i11 != bVar.f21786F) {
            return false;
        }
        return (this.n || ((str = bVar2.n) != null && TextUtils.equals(str, bVar.n))) && (i10 = bVar2.f21787G) != -1 && i10 == bVar.f21787G && this.f44457w == c3265f.f44457w && this.f44458x == c3265f.f44458x;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C3265f c3265f) {
        boolean z5 = this.f44446i;
        boolean z6 = this.f44443f;
        k0 a2 = (z6 && z5) ? q.f44516k : q.f44516k.a();
        boolean z10 = c3265f.f44446i;
        int i10 = c3265f.u;
        AbstractC3592y c2 = AbstractC3592y.f46357a.c(z5, z10);
        Integer valueOf = Integer.valueOf(this.f44448k);
        Integer valueOf2 = Integer.valueOf(c3265f.f44448k);
        u0 u0Var = u0.f46349a;
        AbstractC3592y b7 = c2.b(valueOf, valueOf2, u0Var).a(this.f44447j, c3265f.f44447j).a(this.f44449l, c3265f.f44449l).b(Integer.valueOf(this.m), Integer.valueOf(c3265f.m), u0Var).c(this.f44453r, c3265f.f44453r).c(this.f44450o, c3265f.f44450o).b(Integer.valueOf(this.f44451p), Integer.valueOf(c3265f.f44451p), u0Var).a(this.f44452q, c3265f.f44452q).c(z6, c3265f.f44443f).b(Integer.valueOf(this.f44456v), Integer.valueOf(c3265f.f44456v), u0Var);
        this.f44445h.getClass();
        AbstractC3592y b8 = b7.c(this.f44457w, c3265f.f44457w).c(this.f44458x, c3265f.f44458x).c(this.f44459y, c3265f.f44459y).b(Integer.valueOf(this.f44454s), Integer.valueOf(c3265f.f44454s), a2).b(Integer.valueOf(this.f44455t), Integer.valueOf(c3265f.f44455t), a2);
        if (Objects.equals(this.f44444g, c3265f.f44444g)) {
            b8 = b8.b(Integer.valueOf(this.u), Integer.valueOf(i10), a2);
        }
        return b8.e();
    }
}
