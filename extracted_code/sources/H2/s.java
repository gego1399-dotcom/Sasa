package h2;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f46114a;

    /* renamed from: b, reason: collision with root package name */
    public v f46115b;

    public s(int i10) {
        this.f46114a = new SparseArray(i10);
    }

    public final void a(v vVar, int i10, int i11) {
        int a2 = vVar.a(i10);
        SparseArray sparseArray = this.f46114a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(a2);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(vVar.a(i10), sVar);
        }
        if (i11 > i10) {
            sVar.a(vVar, i10 + 1, i11);
        } else {
            sVar.f46115b = vVar;
        }
    }
}
