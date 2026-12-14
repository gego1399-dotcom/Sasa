package Ak;

/* renamed from: Ak.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0118o implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final int f935a;

    /* renamed from: b, reason: collision with root package name */
    public final T f936b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f937c;

    public C0118o(int i10, T t9, boolean z5) {
        this.f935a = i10;
        this.f936b = t9;
        this.f937c = z5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f935a - ((C0118o) obj).f935a;
    }
}
