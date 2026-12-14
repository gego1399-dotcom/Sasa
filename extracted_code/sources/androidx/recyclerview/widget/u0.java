package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.Set;

/* loaded from: classes3.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public SparseArray f22316a;

    /* renamed from: b, reason: collision with root package name */
    public int f22317b;

    /* renamed from: c, reason: collision with root package name */
    public Set f22318c;

    public final t0 a(int i10) {
        SparseArray sparseArray = this.f22316a;
        t0 t0Var = (t0) sparseArray.get(i10);
        if (t0Var != null) {
            return t0Var;
        }
        t0 t0Var2 = new t0();
        sparseArray.put(i10, t0Var2);
        return t0Var2;
    }
}
