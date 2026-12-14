package hd;

import java.util.Objects;

/* loaded from: classes.dex */
public class P extends B {
    @Override // hd.B
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public P a(Object obj) {
        obj.getClass();
        b(obj);
        return this;
    }

    public S h() {
        int i10 = this.f46214b;
        if (i10 == 0) {
            int i11 = S.f46242c;
            return s0.f46331j;
        }
        if (i10 != 1) {
            S z5 = S.z(i10, this.f46213a);
            this.f46214b = z5.size();
            this.f46215c = true;
            return z5;
        }
        Object obj = this.f46213a[0];
        Objects.requireNonNull(obj);
        int i12 = S.f46242c;
        return new A0(obj);
    }
}
