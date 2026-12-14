package f3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import z2.V;
import z2.W;

/* renamed from: f3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3268i extends V {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f44464A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f44465B;

    /* renamed from: C, reason: collision with root package name */
    public final boolean f44466C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f44467D;

    /* renamed from: E, reason: collision with root package name */
    public final SparseArray f44468E;

    /* renamed from: F, reason: collision with root package name */
    public final SparseBooleanArray f44469F;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f44470x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f44471y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f44472z;

    public C3268i(C3269j c3269j) {
        b(c3269j);
        this.f44470x = c3269j.f44480x;
        this.f44471y = c3269j.f44481y;
        this.f44472z = c3269j.f44482z;
        this.f44464A = c3269j.f44474A;
        this.f44465B = c3269j.f44475B;
        this.f44466C = c3269j.f44476C;
        this.f44467D = c3269j.f44477D;
        SparseArray sparseArray = c3269j.f44478E;
        SparseArray sparseArray2 = new SparseArray();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
        }
        this.f44468E = sparseArray2;
        this.f44469F = c3269j.f44479F.clone();
    }

    @Override // z2.V
    public final W a() {
        return new C3269j(this);
    }

    public final void d(Set set) {
        this.f58834w.clear();
        this.f58834w.addAll(set);
    }

    public C3268i() {
        this.f44468E = new SparseArray();
        this.f44469F = new SparseBooleanArray();
        this.f44470x = true;
        this.f44471y = true;
        this.f44472z = true;
        this.f44464A = true;
        this.f44465B = true;
        this.f44466C = true;
        this.f44467D = true;
    }
}
