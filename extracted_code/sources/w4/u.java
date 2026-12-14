package W4;

import O4.J;
import androidx.room.H;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final H f17614a;

    /* renamed from: b, reason: collision with root package name */
    public final b f17615b = new b(5);

    /* renamed from: c, reason: collision with root package name */
    public final t f17616c = new t();

    public u(H h6) {
        this.f17614a = h6;
    }

    public final void a(String id2) {
        Intrinsics.d(id2, "id");
        A2.k.O(this.f17614a, false, true, new C5.g(id2, 21));
    }

    public final J b(String id2) {
        Intrinsics.d(id2, "id");
        return (J) A2.k.O(this.f17614a, true, false, new C5.g(id2, 17));
    }

    public final o c(String id2) {
        Intrinsics.d(id2, "id");
        return (o) A2.k.O(this.f17614a, true, false, new C5.g(id2, 16));
    }

    public final List d(String name) {
        Intrinsics.d(name, "name");
        return (List) A2.k.O(this.f17614a, true, false, new C5.g(name, 22));
    }

    public final int e(long j10, String id2) {
        Intrinsics.d(id2, "id");
        return ((Number) A2.k.O(this.f17614a, false, true, new C5.c(1, j10, id2))).intValue();
    }

    public final void f(int i10, String id2) {
        Intrinsics.d(id2, "id");
        A2.k.O(this.f17614a, false, true, new s(id2, i10));
    }

    public final void g(long j10, String id2) {
        Intrinsics.d(id2, "id");
        A2.k.O(this.f17614a, false, true, new C5.c(2, j10, id2));
    }

    public final int h(J j10, String id2) {
        Intrinsics.d(id2, "id");
        return ((Number) A2.k.O(this.f17614a, false, true, new C5.q(7, id2, (Object) j10))).intValue();
    }

    public final void i(int i10, String id2) {
        Intrinsics.d(id2, "id");
        A2.k.O(this.f17614a, false, true, new C5.d(i10, id2));
    }
}
