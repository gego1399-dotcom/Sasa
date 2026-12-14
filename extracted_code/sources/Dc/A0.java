package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class A0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f41887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I7 f41888b;

    public A0(n1 n1Var, I7 i72) {
        this.f41887a = n1Var;
        this.f41888b = i72;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        j1 j1Var = (j1) obj;
        j1 j1Var2 = (j1) obj2;
        if (j1Var == null) {
            return j1Var2 != null ? 1 : 0;
        }
        if (j1Var2 == null) {
            return -1;
        }
        j1 a2 = this.f41887a.f42188b.a(this.f41888b, j1Var, j1Var2);
        Preconditions.checkState(a2 instanceof m1);
        return (int) ((m1) a2).f42179b.doubleValue();
    }
}
