package Tc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class m extends s {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f15789c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f15790d;

    public m(ArrayList arrayList, Matrix matrix) {
        this.f15789c = arrayList;
        this.f15790d = matrix;
    }

    @Override // Tc.s
    public final void a(Matrix matrix, Sc.a aVar, int i10, Canvas canvas) {
        Iterator it = this.f15789c.iterator();
        while (it.hasNext()) {
            ((s) it.next()).a(this.f15790d, aVar, i10, canvas);
        }
    }
}
