package C3;

import java.util.ArrayDeque;
import k3.o;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f2411a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f2412b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final i f2413c = new i();

    /* renamed from: d, reason: collision with root package name */
    public c f2414d;

    /* renamed from: e, reason: collision with root package name */
    public int f2415e;

    /* renamed from: f, reason: collision with root package name */
    public int f2416f;

    /* renamed from: g, reason: collision with root package name */
    public long f2417g;

    public final long a(o oVar, int i10) {
        oVar.readFully(this.f2411a, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | (r0[i11] & 255);
        }
        return j10;
    }
}
