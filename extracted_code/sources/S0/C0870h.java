package S0;

import mi.AbstractC4307q;

/* renamed from: S0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0870h implements y0.m {

    /* renamed from: a, reason: collision with root package name */
    public static final C0870h f14812a = new C0870h();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f14813b;

    @Override // y0.m
    public final void a(boolean z5) {
        f14813b = Boolean.valueOf(z5);
    }

    @Override // y0.m
    public final boolean c() {
        Boolean bool = f14813b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw AbstractC4307q.j("canFocus is read before it is written");
    }
}
