package D7;

import A.s0;
import Y.i;
import kotlin.jvm.internal.Intrinsics;
import s7.C4787d;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final c f3402a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f3403b;

    /* renamed from: c, reason: collision with root package name */
    public final i f3404c;

    public a(c cVar, s0 s0Var, i iVar) {
        this.f3402a = cVar;
        this.f3403b = s0Var;
        this.f3404c = iVar;
    }

    public final N8.c a(String cardNumber, String str, String str2) {
        Intrinsics.d(cardNumber, "cardNumber");
        return this.f3404c.W0(new C4787d(cardNumber, false, str != null ? za.i.q0(str) : null, str2 != null ? za.i.q0(str2) : null));
    }
}
