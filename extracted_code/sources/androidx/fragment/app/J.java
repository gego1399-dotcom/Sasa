package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.EnumC1342p;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements m4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21448a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21449b;

    public /* synthetic */ J(int i10, Object obj) {
        this.f21448a = i10;
        this.f21449b = obj;
    }

    @Override // m4.c
    public final Bundle a() {
        switch (this.f21448a) {
            case 0:
                N n = (N) this.f21449b;
                n.markFragmentsCreated();
                n.mFragmentLifecycleRegistry.f(EnumC1342p.ON_STOP);
                return new Bundle();
            default:
                return ((k0) this.f21449b).X();
        }
    }
}
