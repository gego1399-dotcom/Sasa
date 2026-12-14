package j2;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* renamed from: j2.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3909g extends Qb.a {

    /* renamed from: b, reason: collision with root package name */
    public final C3908f f49761b;

    public C3909g(TextView textView) {
        this.f49761b = new C3908f(textView);
    }

    @Override // Qb.a
    public final void B(boolean z5) {
        if (h2.j.d()) {
            this.f49761b.B(z5);
        }
    }

    @Override // Qb.a
    public final void C(boolean z5) {
        boolean d7 = h2.j.d();
        C3908f c3908f = this.f49761b;
        if (d7) {
            c3908f.C(z5);
        } else {
            c3908f.f49760d = z5;
        }
    }

    @Override // Qb.a
    public final TransformationMethod G(TransformationMethod transformationMethod) {
        return !h2.j.d() ? transformationMethod : this.f49761b.G(transformationMethod);
    }

    @Override // Qb.a
    public final InputFilter[] q(InputFilter[] inputFilterArr) {
        return !h2.j.d() ? inputFilterArr : this.f49761b.q(inputFilterArr);
    }

    @Override // Qb.a
    public final boolean t() {
        return this.f49761b.f49760d;
    }
}
