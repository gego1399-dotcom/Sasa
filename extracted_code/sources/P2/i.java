package P2;

import C2.P;
import F2.F;
import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import Fi.N;
import android.net.Uri;
import android.util.Pair;
import androidx.room.I;
import c3.C1558b;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import z2.S;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final c f12050a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0375h f12051b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0375h f12052c;

    /* renamed from: d, reason: collision with root package name */
    public final u f12053d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri[] f12054e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.b[] f12055f;

    /* renamed from: g, reason: collision with root package name */
    public final R2.c f12056g;

    /* renamed from: h, reason: collision with root package name */
    public final S f12057h;

    /* renamed from: i, reason: collision with root package name */
    public final List f12058i;

    /* renamed from: k, reason: collision with root package name */
    public final J2.i f12060k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12061l;
    public C1558b n;

    /* renamed from: o, reason: collision with root package name */
    public Uri f12062o;

    /* renamed from: p, reason: collision with root package name */
    public Uri f12063p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f12064q;

    /* renamed from: r, reason: collision with root package name */
    public f3.t f12065r;

    /* renamed from: j, reason: collision with root package name */
    public final N f12059j = new N(28, (byte) 0);
    public byte[] m = P.f2294b;

    /* renamed from: s, reason: collision with root package name */
    public long f12066s = -9223372036854775807L;

    public i(c cVar, R2.c cVar2, Uri[] uriArr, androidx.media3.common.b[] bVarArr, N n, F f6, u uVar, List list, J2.i iVar) {
        this.f12050a = cVar;
        this.f12056g = cVar2;
        this.f12054e = uriArr;
        this.f12055f = bVarArr;
        this.f12053d = uVar;
        this.f12058i = list;
        this.f12060k = iVar;
        InterfaceC0375h a2 = ((InterfaceC0374g) n.f5207b).a();
        this.f12051b = a2;
        if (f6 != null) {
            a2.o(f6);
        }
        this.f12052c = ((InterfaceC0374g) n.f5207b).a();
        this.f12057h = new S("", bVarArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((bVarArr[i10].f21802f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        S s6 = this.f12057h;
        int[] P12 = I.P1(arrayList);
        g gVar = new g(0, s6, P12);
        gVar.f12045g = gVar.c(s6.f58810d[P12[0]]);
        this.f12065r = gVar;
    }

    public static h d(R2.l lVar, long j10, int i10) {
        long j11 = lVar.f13327k;
        J j12 = lVar.f13333s;
        int i11 = (int) (j10 - j11);
        J j13 = lVar.f13332r;
        if (i11 == j13.size()) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < j12.size()) {
                return new h((R2.j) j12.get(i10), j10, i10);
            }
            return null;
        }
        R2.i iVar = (R2.i) j13.get(i11);
        if (i10 == -1) {
            return new h(iVar, j10, -1);
        }
        if (i10 < iVar.m.size()) {
            return new h((R2.j) iVar.m.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < j13.size()) {
            return new h((R2.j) j13.get(i12), j10 + 1, -1);
        }
        if (j12.isEmpty()) {
            return null;
        }
        return new h((R2.j) j12.get(0), j10 + 1, 0);
    }

    public final d3.n[] a(j jVar, long j10) {
        List list;
        i iVar = this;
        j jVar2 = jVar;
        int a2 = jVar2 == null ? -1 : iVar.f12057h.a(jVar2.f41767d);
        int length = iVar.f12065r.length();
        d3.n[] nVarArr = new d3.n[length];
        boolean z5 = false;
        int i10 = 0;
        while (i10 < length) {
            int f6 = iVar.f12065r.f(i10);
            Uri uri = iVar.f12054e[f6];
            R2.c cVar = iVar.f12056g;
            if (cVar.c(uri)) {
                R2.l a10 = cVar.a(z5, uri);
                a10.getClass();
                long j11 = a10.f13324h - cVar.n;
                Pair c2 = iVar.c(jVar2, f6 != a2 ? true : z5, a10, j11, j10);
                long longValue = ((Long) c2.first).longValue();
                int intValue = ((Integer) c2.second).intValue();
                long j12 = a10.f13327k;
                J j13 = a10.f13333s;
                J j14 = a10.f13332r;
                int i11 = (int) (longValue - j12);
                if (i11 < 0 || j14.size() < i11) {
                    hd.F f10 = J.f46228b;
                    list = l0.f46302e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i11 < j14.size()) {
                        if (intValue != -1) {
                            R2.i iVar2 = (R2.i) j14.get(i11);
                            if (intValue == 0) {
                                arrayList.add(iVar2);
                            } else if (intValue < iVar2.m.size()) {
                                J j15 = iVar2.m;
                                arrayList.addAll(j15.subList(intValue, j15.size()));
                            }
                            i11++;
                        }
                        arrayList.addAll(j14.subList(i11, j14.size()));
                        intValue = 0;
                    }
                    if (a10.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < j13.size()) {
                            arrayList.addAll(j13.subList(intValue, j13.size()));
                        }
                    }
                    list = Collections.unmodifiableList(arrayList);
                }
                nVarArr[i10] = new f(j11, list);
            } else {
                nVarArr[i10] = d3.n.f41810v0;
            }
            i10++;
            iVar = this;
            jVar2 = jVar;
            z5 = false;
        }
        return nVarArr;
    }

    public final int b(j jVar) {
        int i10 = jVar.f12082o;
        if (i10 == -1) {
            return 1;
        }
        R2.l a2 = this.f12056g.a(false, this.f12054e[this.f12057h.a(jVar.f41767d)]);
        a2.getClass();
        J j10 = a2.f13332r;
        int i11 = (int) (jVar.f41809j - a2.f13327k);
        if (i11 < 0) {
            return 1;
        }
        J j11 = i11 < j10.size() ? ((R2.i) j10.get(i11)).m : a2.f13333s;
        if (i10 >= j11.size()) {
            return 2;
        }
        R2.g gVar = (R2.g) j11.get(i10);
        if (gVar.m) {
            return 0;
        }
        return Objects.equals(Uri.parse(AbstractC2205j0.E(a2.f13355a, gVar.f13304a)), jVar.f41765b.f4842a) ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00da A[EDGE_INSN: B:58:0x00da->B:60:0x00da BREAK  A[LOOP:0: B:44:0x00ae->B:48:0x00d7], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair c(P2.j r17, boolean r18, R2.l r19, long r20, long r22) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.i.c(P2.j, boolean, R2.l, long, long):android.util.Pair");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e e(int i10, Uri uri, boolean z5) {
        if (uri == null) {
            return null;
        }
        N n = this.f12059j;
        byte[] bArr = (byte[]) ((d) n.f5207b).remove(uri);
        if (bArr != null) {
            return null;
        }
        F2.l lVar = new F2.l(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        androidx.media3.common.b bVar = this.f12055f[i10];
        int t9 = this.f12065r.t();
        Object j10 = this.f12065r.j();
        byte[] bArr2 = this.m;
        e eVar = new e(this.f12052c, lVar, 3, bVar, t9, j10, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = P.f2294b;
        }
        eVar.f12040j = bArr2;
        return eVar;
    }
}
