package Bd;

import A.B;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C1273g;
import com.google.android.gms.internal.measurement.Z8;
import com.google.android.gms.internal.measurement.b9;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public int f1952a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1953b;

    public f(b9 b9Var, int i10) {
        if (b9Var == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(B.j(i10, "invalid index: ", new StringBuilder(String.valueOf(i10).length() + 15)));
        }
        this.f1952a = i10;
        this.f1953b = b9Var;
    }

    public abstract void a(int i10);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int i10);

    public abstract int e(int i10);

    public abstract boolean f();

    public abstract C1273g g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int i10);

    public void y() {
        int u;
        do {
            u = u();
            if (u == 0) {
                return;
            }
            int i10 = this.f1952a;
            if (i10 >= 100) {
                throw new C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f1952a = i10 + 1;
            this.f1952a--;
        } while (x(u));
    }

    public abstract void z(Z8 z82, Object obj);
}
