package l;

import android.view.LayoutInflater;
import h.InterfaceC3469b;

/* renamed from: l.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4103j implements InterfaceC3469b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC4104k f51113a;

    public C4103j(AbstractActivityC4104k abstractActivityC4104k) {
        this.f51113a = abstractActivityC4104k;
    }

    @Override // h.InterfaceC3469b
    public final void a(e.n nVar) {
        AbstractActivityC4104k abstractActivityC4104k = this.f51113a;
        AbstractC4109p delegate = abstractActivityC4104k.getDelegate();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) delegate;
        LayoutInflater from = LayoutInflater.from(layoutInflaterFactory2C4082A.f50993k);
        if (from.getFactory() == null) {
            from.setFactory2(layoutInflaterFactory2C4082A);
        } else {
            from.getFactory2();
        }
        abstractActivityC4104k.getSavedStateRegistry().a("androidx:appcompat");
        delegate.e();
    }
}
