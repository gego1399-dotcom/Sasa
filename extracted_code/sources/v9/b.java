package V9;

import A0.M;
import aa.C1137c;
import aa.C1138d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class b implements L8.a {

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f16911c = LazyKt.lazy(new V5.f(20));

    /* renamed from: a, reason: collision with root package name */
    public final L8.a f16912a;

    /* renamed from: b, reason: collision with root package name */
    public final L8.a f16913b;

    public b(L8.a aVar, L8.a aVar2) {
        this.f16912a = aVar;
        this.f16913b = aVar2;
    }

    @Override // L8.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1137c a(Z9.a from) {
        Intrinsics.d(from, "from");
        return new C1137c(M.d(from.f19171a), M.d(from.f19172b), M.d(from.f19173c), M.d(from.f19174d), M.d(from.f19175e), (C1138d) this.f16913b.a(from.f19178h), Mj.a.U(from.f19176f, from.f19177g), (InterfaceC4837r) this.f16912a.a(from.f19179i));
    }
}
