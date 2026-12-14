package y4;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import de.C2959j;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: y4.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C5306A extends u {

    /* renamed from: G, reason: collision with root package name */
    public int f58242G;

    /* renamed from: E, reason: collision with root package name */
    public ArrayList f58240E = new ArrayList();

    /* renamed from: F, reason: collision with root package name */
    public boolean f58241F = true;

    /* renamed from: H, reason: collision with root package name */
    public boolean f58243H = false;

    /* renamed from: I, reason: collision with root package name */
    public int f58244I = 0;

    @Override // y4.u
    public final u B(s sVar) {
        super.B(sVar);
        return this;
    }

    @Override // y4.u
    public final void C(View view) {
        for (int i10 = 0; i10 < this.f58240E.size(); i10++) {
            ((u) this.f58240E.get(i10)).C(view);
        }
        this.f58328f.remove(view);
    }

    @Override // y4.u
    public final void D(View view) {
        super.D(view);
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).D(view);
        }
    }

    @Override // y4.u
    public final void E() {
        if (this.f58240E.isEmpty()) {
            M();
            m();
            return;
        }
        z zVar = new z();
        zVar.f58354b = this;
        Iterator it = this.f58240E.iterator();
        while (it.hasNext()) {
            ((u) it.next()).a(zVar);
        }
        this.f58242G = this.f58240E.size();
        if (this.f58241F) {
            Iterator it2 = this.f58240E.iterator();
            while (it2.hasNext()) {
                ((u) it2.next()).E();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f58240E.size(); i10++) {
            ((u) this.f58240E.get(i10 - 1)).a(new z((u) this.f58240E.get(i10), 2));
        }
        u uVar = (u) this.f58240E.get(0);
        if (uVar != null) {
            uVar.E();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // y4.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(long r20, long r22) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.C5306A.F(long, long):void");
    }

    @Override // y4.u
    public final void G(long j10) {
        ArrayList arrayList;
        this.f58325c = j10;
        if (j10 < 0 || (arrayList = this.f58240E) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).G(j10);
        }
    }

    @Override // y4.u
    public final void H(C5316i c5316i) {
        this.f58341v = c5316i;
        this.f58244I |= 8;
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).H(c5316i);
        }
    }

    @Override // y4.u
    public final void I(TimeInterpolator timeInterpolator) {
        this.f58244I |= 1;
        ArrayList arrayList = this.f58240E;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((u) this.f58240E.get(i10)).I(timeInterpolator);
            }
        }
        this.f58326d = timeInterpolator;
    }

    @Override // y4.u
    public final void J(tj.c cVar) {
        super.J(cVar);
        this.f58244I |= 4;
        if (this.f58240E != null) {
            for (int i10 = 0; i10 < this.f58240E.size(); i10++) {
                ((u) this.f58240E.get(i10)).J(cVar);
            }
        }
    }

    @Override // y4.u
    public final void K() {
        this.f58244I |= 2;
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).K();
        }
    }

    @Override // y4.u
    public final void L(long j10) {
        this.f58324b = j10;
    }

    @Override // y4.u
    public final String N(String str) {
        String N4 = super.N(str);
        for (int i10 = 0; i10 < this.f58240E.size(); i10++) {
            StringBuilder o3 = j0.f.o(N4, "\n");
            o3.append(((u) this.f58240E.get(i10)).N(str + "  "));
            N4 = o3.toString();
        }
        return N4;
    }

    public final void O(u uVar) {
        this.f58240E.add(uVar);
        uVar.f58331i = this;
        long j10 = this.f58325c;
        if (j10 >= 0) {
            uVar.G(j10);
        }
        if ((this.f58244I & 1) != 0) {
            uVar.I(this.f58326d);
        }
        if ((this.f58244I & 2) != 0) {
            uVar.K();
        }
        if ((this.f58244I & 4) != 0) {
            uVar.J(this.f58342w);
        }
        if ((this.f58244I & 8) != 0) {
            uVar.H(this.f58341v);
        }
    }

    public final u P(int i10) {
        if (i10 < 0 || i10 >= this.f58240E.size()) {
            return null;
        }
        return (u) this.f58240E.get(i10);
    }

    @Override // y4.u
    public final void b(View view) {
        for (int i10 = 0; i10 < this.f58240E.size(); i10++) {
            ((u) this.f58240E.get(i10)).b(view);
        }
        this.f58328f.add(view);
    }

    @Override // y4.u
    public final void cancel() {
        super.cancel();
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).cancel();
        }
    }

    @Override // y4.u
    public final void d(D d7) {
        View view = d7.f58247b;
        if (v(view)) {
            Iterator it = this.f58240E.iterator();
            while (it.hasNext()) {
                u uVar = (u) it.next();
                if (uVar.v(view)) {
                    uVar.d(d7);
                    d7.f58248c.add(uVar);
                }
            }
        }
    }

    @Override // y4.u
    public final void f(D d7) {
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).f(d7);
        }
    }

    @Override // y4.u
    public final void g(D d7) {
        View view = d7.f58247b;
        if (v(view)) {
            Iterator it = this.f58240E.iterator();
            while (it.hasNext()) {
                u uVar = (u) it.next();
                if (uVar.v(view)) {
                    uVar.g(d7);
                    d7.f58248c.add(uVar);
                }
            }
        }
    }

    @Override // y4.u
    /* renamed from: j */
    public final u clone() {
        C5306A c5306a = (C5306A) super.clone();
        c5306a.f58240E = new ArrayList();
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            u clone = ((u) this.f58240E.get(i10)).clone();
            c5306a.f58240E.add(clone);
            clone.f58331i = c5306a;
        }
        return c5306a;
    }

    @Override // y4.u
    public final void l(ViewGroup viewGroup, C2959j c2959j, C2959j c2959j2, ArrayList arrayList, ArrayList arrayList2) {
        long j10 = this.f58324b;
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            u uVar = (u) this.f58240E.get(i10);
            if (j10 > 0 && (this.f58241F || i10 == 0)) {
                long j11 = uVar.f58324b;
                if (j11 > 0) {
                    uVar.L(j11 + j10);
                } else {
                    uVar.L(j10);
                }
            }
            uVar.l(viewGroup, c2959j, c2959j2, arrayList, arrayList2);
        }
    }

    @Override // y4.u
    public final boolean s() {
        for (int i10 = 0; i10 < this.f58240E.size(); i10++) {
            if (((u) this.f58240E.get(i10)).s()) {
                return true;
            }
        }
        return false;
    }

    @Override // y4.u
    public final boolean t() {
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((u) this.f58240E.get(i10)).t()) {
                return false;
            }
        }
        return true;
    }

    @Override // y4.u
    public final void y(View view) {
        super.y(view);
        int size = this.f58240E.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) this.f58240E.get(i10)).y(view);
        }
    }

    @Override // y4.u
    public final void z() {
        this.f58343x = 0L;
        int i10 = 0;
        z zVar = new z(this, i10);
        while (i10 < this.f58240E.size()) {
            u uVar = (u) this.f58240E.get(i10);
            uVar.a(zVar);
            uVar.z();
            long j10 = uVar.f58343x;
            if (this.f58241F) {
                this.f58343x = Math.max(this.f58343x, j10);
            } else {
                long j11 = this.f58343x;
                uVar.f58345z = j11;
                this.f58343x = j11 + j10;
            }
            i10++;
        }
    }
}
