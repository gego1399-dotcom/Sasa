package Qc;

import Fi.N;
import android.graphics.Typeface;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class a extends k {

    /* renamed from: a, reason: collision with root package name */
    public final Typeface f12810a;

    /* renamed from: b, reason: collision with root package name */
    public final N f12811b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12812c;

    public a(N n, Typeface typeface) {
        this.f12810a = typeface;
        this.f12811b = n;
    }

    @Override // kotlin.jvm.internal.k
    public final void M(int i10) {
        if (this.f12812c) {
            return;
        }
        Nc.a aVar = (Nc.a) this.f12811b.f5207b;
        if (aVar.j(this.f12810a)) {
            aVar.h(false);
        }
    }

    @Override // kotlin.jvm.internal.k
    public final void N(Typeface typeface, boolean z5) {
        if (this.f12812c) {
            return;
        }
        Nc.a aVar = (Nc.a) this.f12811b.f5207b;
        if (aVar.j(typeface)) {
            aVar.h(false);
        }
    }
}
