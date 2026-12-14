package f3;

import hd.AbstractC3592y;
import hd.u0;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class p extends o {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f44500e;

    /* renamed from: f, reason: collision with root package name */
    public final C3269j f44501f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f44502g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f44503h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f44504i;

    /* renamed from: j, reason: collision with root package name */
    public final int f44505j;

    /* renamed from: k, reason: collision with root package name */
    public final int f44506k;

    /* renamed from: l, reason: collision with root package name */
    public final int f44507l;
    public final int m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final int f44508o;

    /* renamed from: p, reason: collision with root package name */
    public final int f44509p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f44510q;

    /* renamed from: r, reason: collision with root package name */
    public final int f44511r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f44512s;

    /* renamed from: t, reason: collision with root package name */
    public final int f44513t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f44514v;

    /* renamed from: w, reason: collision with root package name */
    public final int f44515w;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0108 A[EDGE_INSN: B:137:0x0108->B:77:0x0108 BREAK  A[LOOP:1: B:69:0x00ed->B:135:0x0105], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(int r7, z2.S r8, int r9, f3.C3269j r10, int r11, java.lang.String r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.p.<init>(int, z2.S, int, f3.j, int, java.lang.String, int, boolean):void");
    }

    public static int c(p pVar, p pVar2) {
        AbstractC3592y c2 = AbstractC3592y.f46357a.c(pVar.f44503h, pVar2.f44503h);
        Integer valueOf = Integer.valueOf(pVar.m);
        Integer valueOf2 = Integer.valueOf(pVar2.m);
        u0 u0Var = u0.f46349a;
        AbstractC3592y b7 = c2.b(valueOf, valueOf2, u0Var).a(pVar.n, pVar2.n).a(pVar.f44508o, pVar2.f44508o).b(Integer.valueOf(pVar.f44509p), Integer.valueOf(pVar2.f44509p), u0Var).c(pVar.f44510q, pVar2.f44510q).a(pVar.f44511r, pVar2.f44511r).c(pVar.f44504i, pVar2.f44504i).c(pVar.f44500e, pVar2.f44500e).c(pVar.f44502g, pVar2.f44502g).b(Integer.valueOf(pVar.f44507l), Integer.valueOf(pVar2.f44507l), u0Var);
        boolean z5 = pVar.u;
        AbstractC3592y c4 = b7.c(z5, pVar2.u);
        boolean z6 = pVar.f44514v;
        AbstractC3592y c10 = c4.c(z6, pVar2.f44514v);
        if (z5 && z6) {
            c10 = c10.a(pVar.f44515w, pVar2.f44515w);
        }
        return c10.e();
    }

    @Override // f3.o
    public final int a() {
        return this.f44513t;
    }

    @Override // f3.o
    public final boolean b(o oVar) {
        p pVar = (p) oVar;
        if (!this.f44512s && !Objects.equals(this.f44499d.n, pVar.f44499d.n)) {
            return false;
        }
        this.f44501f.getClass();
        return this.u == pVar.u && this.f44514v == pVar.f44514v;
    }
}
