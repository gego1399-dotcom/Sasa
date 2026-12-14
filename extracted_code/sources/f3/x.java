package f3;

import I2.s0;
import P4.y;
import java.util.Objects;
import z2.Y;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f44535a;

    /* renamed from: b, reason: collision with root package name */
    public final s0[] f44536b;

    /* renamed from: c, reason: collision with root package name */
    public final t[] f44537c;

    /* renamed from: d, reason: collision with root package name */
    public final Y f44538d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f44539e;

    public x(s0[] s0VarArr, t[] tVarArr, Y y6, Object obj) {
        y.k(s0VarArr.length == tVarArr.length);
        this.f44536b = s0VarArr;
        this.f44537c = (t[]) tVarArr.clone();
        this.f44538d = y6;
        this.f44539e = obj;
        this.f44535a = s0VarArr.length;
    }

    public final boolean a(x xVar, int i10) {
        return xVar != null && Objects.equals(this.f44536b[i10], xVar.f44536b[i10]) && Objects.equals(this.f44537c[i10], xVar.f44537c[i10]);
    }

    public final boolean b(int i10) {
        return this.f44536b[i10] != null;
    }
}
