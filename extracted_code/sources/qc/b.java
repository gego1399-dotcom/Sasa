package Qc;

import android.graphics.Typeface;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class b extends H1.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f12813h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f12814i;

    public b(d dVar, k kVar) {
        this.f12814i = dVar;
        this.f12813h = kVar;
    }

    @Override // H1.b
    public final void k(int i10) {
        this.f12814i.m = true;
        this.f12813h.M(i10);
    }

    @Override // H1.b
    public final void l(Typeface typeface) {
        d dVar = this.f12814i;
        dVar.n = Typeface.create(typeface, dVar.f12821c);
        dVar.m = true;
        this.f12813h.N(dVar.n, false);
    }
}
