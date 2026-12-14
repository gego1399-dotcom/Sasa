package R2;

import androidx.media3.common.DrmInitData;
import hd.AbstractC3588u;
import hd.J;
import hd.N;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class l extends p {

    /* renamed from: d, reason: collision with root package name */
    public final int f13320d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13321e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f13322f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f13323g;

    /* renamed from: h, reason: collision with root package name */
    public final long f13324h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f13325i;

    /* renamed from: j, reason: collision with root package name */
    public final int f13326j;

    /* renamed from: k, reason: collision with root package name */
    public final long f13327k;

    /* renamed from: l, reason: collision with root package name */
    public final int f13328l;
    public final long m;
    public final long n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f13329o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f13330p;

    /* renamed from: q, reason: collision with root package name */
    public final DrmInitData f13331q;

    /* renamed from: r, reason: collision with root package name */
    public final J f13332r;

    /* renamed from: s, reason: collision with root package name */
    public final J f13333s;

    /* renamed from: t, reason: collision with root package name */
    public final N f13334t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final k f13335v;

    /* renamed from: w, reason: collision with root package name */
    public final J f13336w;

    public l(int i10, String str, List list, long j10, boolean z5, long j11, boolean z6, int i11, long j12, int i12, long j13, long j14, boolean z10, boolean z11, boolean z12, DrmInitData drmInitData, List list2, List list3, k kVar, Map map, List list4) {
        super(str, list, z10);
        this.f13320d = i10;
        this.f13324h = j11;
        this.f13323g = z5;
        this.f13325i = z6;
        this.f13326j = i11;
        this.f13327k = j12;
        this.f13328l = i12;
        this.m = j13;
        this.n = j14;
        this.f13329o = z11;
        this.f13330p = z12;
        this.f13331q = drmInitData;
        this.f13332r = J.D(list2);
        this.f13333s = J.D(list3);
        this.f13334t = N.b(map);
        this.f13336w = J.D(list4);
        if (!list3.isEmpty()) {
            g gVar = (g) AbstractC3588u.i(list3);
            this.u = gVar.f13308e + gVar.f13306c;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            i iVar = (i) AbstractC3588u.i(list2);
            this.u = iVar.f13308e + iVar.f13306c;
        }
        this.f13321e = j10 != -9223372036854775807L ? j10 >= 0 ? Math.min(this.u, j10) : Math.max(0L, this.u + j10) : -9223372036854775807L;
        this.f13322f = j10 >= 0;
        this.f13335v = kVar;
    }

    @Override // V2.q
    public final Object a(List list) {
        return this;
    }
}
