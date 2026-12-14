package hd;

import com.google.android.recaptcha.internal.AbstractC2388b5;

/* renamed from: hd.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3585q extends AbstractC2388b5 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f46319f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3587t f46320g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3585q(C3587t c3587t, int i10) {
        super(c3587t);
        this.f46319f = i10;
        this.f46320g = c3587t;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2388b5
    public final Object a(int i10) {
        switch (this.f46319f) {
            case 0:
                return this.f46320g.k()[i10];
            case 1:
                return new C3586s(this.f46320g, i10);
            default:
                return this.f46320g.l()[i10];
        }
    }
}
