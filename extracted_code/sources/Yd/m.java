package Yd;

import de.AbstractC2955f;
import de.p;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2955f f18738b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A6.c f18739c;

    public /* synthetic */ m(A6.c cVar, AbstractC2955f abstractC2955f, int i10) {
        this.f18737a = i10;
        this.f18739c = cVar;
        this.f18738b = abstractC2955f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18737a) {
            case 0:
                ((p) this.f18739c.f655b).o(this.f18738b);
                break;
            default:
                ((p) this.f18739c.f655b).f(this.f18738b);
                break;
        }
    }
}
