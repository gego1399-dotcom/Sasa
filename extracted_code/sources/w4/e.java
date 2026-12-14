package W4;

import androidx.room.H;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final H f17549a;

    /* renamed from: b, reason: collision with root package name */
    public final b f17550b = new b(1);

    public e(H h6) {
        this.f17549a = h6;
    }

    public final Long a(String str) {
        return (Long) A2.k.O(this.f17549a, true, false, new C5.g(str, 13));
    }

    public final void b(d dVar) {
        A2.k.O(this.f17549a, false, true, new C5.q(4, this, dVar));
    }
}
