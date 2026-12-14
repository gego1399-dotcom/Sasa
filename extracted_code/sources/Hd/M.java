package hd;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes3.dex */
public final class M implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f46234a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f46235b;

    public M(N n) {
        int i10 = ((q0) n).f46324f;
        Object[] objArr = new Object[i10];
        Object[] objArr2 = new Object[i10];
        cc.i it = n.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objArr[i11] = entry.getKey();
            objArr2[i11] = entry.getValue();
            i11++;
        }
        this.f46234a = objArr;
        this.f46235b = objArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object readResolve() {
        Object[] objArr = this.f46234a;
        boolean z5 = objArr instanceof S;
        Object[] objArr2 = this.f46235b;
        if (!z5) {
            Ll.g gVar = new Ll.g(objArr.length, 2);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                gVar.g(objArr[i10], objArr2[i10]);
            }
            return gVar.d(true);
        }
        S s6 = (S) objArr;
        Ll.g gVar2 = new Ll.g(s6.size(), 2);
        cc.i it = s6.iterator();
        cc.i it2 = ((C) objArr2).iterator();
        while (it.hasNext()) {
            gVar2.g(it.next(), it2.next());
        }
        return gVar2.d(true);
    }
}
