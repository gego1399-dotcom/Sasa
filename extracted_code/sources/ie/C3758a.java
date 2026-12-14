package ie;

import de.AbstractC2955f;
import de.C2957h;

/* renamed from: ie.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3758a implements InterfaceC3761d {

    /* renamed from: a, reason: collision with root package name */
    public final C2957h f47135a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC2955f f47136b;

    /* renamed from: c, reason: collision with root package name */
    public final Yd.c f47137c;

    public C3758a(AbstractC2955f abstractC2955f, Yd.c cVar, C2957h c2957h) {
        this.f47136b = abstractC2955f;
        this.f47135a = c2957h;
        this.f47137c = cVar;
    }

    @Override // ie.InterfaceC3761d
    public final void a() {
        this.f47136b.c(this.f47137c);
    }

    @Override // ie.InterfaceC3761d
    public final String toString() {
        return this.f47135a + ":CANCEL";
    }
}
