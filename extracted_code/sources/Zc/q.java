package Zc;

import ed.C3200c;
import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class q extends ed.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f19278b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, C4874j c4874j) {
        super(c4874j);
        this.f19278b = rVar;
    }

    @Override // ed.y
    public final void a(Exception exc) {
        if (!(exc instanceof C3200c)) {
            super.a(exc);
        } else if (r.d(this.f19278b)) {
            super.a(new b(-2, exc));
        } else {
            super.a(new b(-9, exc));
        }
    }
}
