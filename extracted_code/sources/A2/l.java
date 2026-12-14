package A2;

import P4.y;
import hd.J;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final J f562a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f563b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f564c = new ByteBuffer[0];

    /* renamed from: d, reason: collision with root package name */
    public boolean f565d;

    public l(J j10) {
        this.f562a = j10;
        m mVar = m.f566e;
        this.f565d = false;
    }

    public final m a(m mVar) {
        if (mVar.equals(m.f566e)) {
            throw new o(mVar);
        }
        int i10 = 0;
        while (true) {
            J j10 = this.f562a;
            if (i10 >= j10.size()) {
                return mVar;
            }
            p pVar = (p) j10.get(i10);
            m m = pVar.m(mVar);
            if (pVar.i()) {
                y.x(!m.equals(m.f566e));
                mVar = m;
            }
            i10++;
        }
    }

    public final void b() {
        n nVar = n.f571b;
        ArrayList arrayList = this.f563b;
        arrayList.clear();
        this.f565d = false;
        long j10 = nVar.f572a;
        int i10 = 0;
        while (true) {
            J j11 = this.f562a;
            if (i10 >= j11.size()) {
                break;
            }
            p pVar = (p) j11.get(i10);
            new n(j10);
            pVar.flush();
            if (pVar.i()) {
                j10 = pVar.o(j10);
                y.x(j10 >= 0);
                arrayList.add(pVar);
            }
            i10++;
        }
        this.f564c = new ByteBuffer[arrayList.size()];
        for (int i11 = 0; i11 <= c(); i11++) {
            this.f564c[i11] = ((p) arrayList.get(i11)).k();
        }
    }

    public final int c() {
        return this.f564c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return p.f573a;
        }
        ByteBuffer byteBuffer = this.f564c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(p.f573a);
        return this.f564c[c()];
    }

    public final boolean e() {
        return this.f565d && ((p) this.f563b.get(c())).j() && !this.f564c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        J j10 = ((l) obj).f562a;
        J j11 = this.f562a;
        if (j11.size() != j10.size()) {
            return false;
        }
        for (int i10 = 0; i10 < j11.size(); i10++) {
            if (j11.get(i10) != j10.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        return !this.f563b.isEmpty();
    }

    public final void g(ByteBuffer byteBuffer) {
        boolean z5;
        for (boolean z6 = true; z6; z6 = z5) {
            z5 = false;
            int i10 = 0;
            while (i10 <= c()) {
                if (!this.f564c[i10].hasRemaining()) {
                    ArrayList arrayList = this.f563b;
                    p pVar = (p) arrayList.get(i10);
                    if (!pVar.j()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f564c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : p.f573a;
                        long remaining = byteBuffer2.remaining();
                        pVar.l(byteBuffer2);
                        this.f564c[i10] = pVar.k();
                        z5 |= remaining - ((long) byteBuffer2.remaining()) > 0 || this.f564c[i10].hasRemaining();
                    } else if (!this.f564c[i10].hasRemaining() && i10 < c()) {
                        ((p) arrayList.get(i10 + 1)).n();
                    }
                }
                i10++;
            }
        }
    }

    public final void h() {
        if (!f() || this.f565d) {
            return;
        }
        this.f565d = true;
        ((p) this.f563b.get(0)).n();
    }

    public final int hashCode() {
        return this.f562a.hashCode();
    }

    public final void i(ByteBuffer byteBuffer) {
        if (!f() || this.f565d) {
            return;
        }
        g(byteBuffer);
    }

    public final void j() {
        int i10 = 0;
        while (true) {
            J j10 = this.f562a;
            if (i10 >= j10.size()) {
                this.f563b.clear();
                this.f564c = new ByteBuffer[0];
                m mVar = m.f566e;
                this.f565d = false;
                return;
            }
            p pVar = (p) j10.get(i10);
            n nVar = n.f571b;
            pVar.flush();
            pVar.reset();
            i10++;
        }
    }
}
