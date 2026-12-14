package hd;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class T extends P {

    /* renamed from: d, reason: collision with root package name */
    public final Comparator f46244d;

    public T(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f46244d = comparator;
    }

    @Override // hd.P, hd.B
    public final B a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // hd.P
    /* renamed from: g */
    public final P a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // hd.P
    public final /* bridge */ /* synthetic */ S h() {
        throw null;
    }

    public final t0 i() {
        t0 t0Var;
        Object[] objArr = this.f46213a;
        int i10 = this.f46214b;
        Comparator comparator = this.f46244d;
        if (i10 == 0) {
            t0Var = V.E(comparator);
        } else {
            int i11 = V.f46247f;
            P4.y.o(i10, objArr);
            Arrays.sort(objArr, 0, i10, comparator);
            int i12 = 1;
            for (int i13 = 1; i13 < i10; i13++) {
                Object obj = objArr[i13];
                if (comparator.compare(obj, objArr[i12 - 1]) != 0) {
                    objArr[i12] = obj;
                    i12++;
                }
            }
            Arrays.fill(objArr, i12, i10, (Object) null);
            if (i12 < objArr.length / 2) {
                objArr = Arrays.copyOf(objArr, i12);
            }
            t0Var = new t0(J.y(i12, objArr), comparator);
        }
        this.f46214b = t0Var.f46348g.size();
        this.f46215c = true;
        return t0Var;
    }
}
