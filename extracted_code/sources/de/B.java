package de;

import com.google.android.recaptcha.internal.I7;
import ee.AbstractC3206d;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class B extends com.bumptech.glide.d {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ le.r f42325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I7 f42326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC3206d f42327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f42328h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F f42329i;

    public B(F f6, le.r rVar, I7 i72, AbstractC3206d abstractC3206d, ArrayList arrayList) {
        this.f42329i = f6;
        this.f42325e = rVar;
        this.f42326f = i72;
        this.f42327g = abstractC3206d;
        this.f42328h = arrayList;
    }

    @Override // com.bumptech.glide.d
    public final void Q(Object obj, Object obj2) {
        le.c cVar = (le.c) obj;
        ge.d dVar = (ge.d) obj2;
        le.r rVar = this.f42325e;
        le.r B02 = rVar != null ? rVar.B0(cVar) : null;
        I7 i72 = this.f42326f;
        I7 i73 = new I7(((C2957h) i72.f31782a).r(cVar), (M) i72.f31783b);
        AbstractC3206d a2 = this.f42327g.a(cVar);
        if (a2 != null) {
            this.f42328h.addAll(this.f42329i.e(a2, dVar, B02, i73));
        }
    }
}
