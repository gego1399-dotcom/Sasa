package T0;

import A.C0038g;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import com.talabat.R;
import h0.C3513y;
import h0.InterfaceC3509u;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class r1 implements InterfaceC3509u, InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final AndroidComposeView f15447a;

    /* renamed from: b, reason: collision with root package name */
    public final C3513y f15448b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15449c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.r f15450d;

    /* renamed from: e, reason: collision with root package name */
    public Function2 f15451e = AbstractC0927s0.f15454a;

    public r1(AndroidComposeView androidComposeView, C3513y c3513y) {
        this.f15447a = androidComposeView;
        this.f15448b = c3513y;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        if (enumC1342p == EnumC1342p.ON_DESTROY) {
            b();
        } else {
            if (enumC1342p != EnumC1342p.ON_CREATE || this.f15449c) {
                return;
            }
            c(this.f15451e);
        }
    }

    public final void b() {
        if (!this.f15449c) {
            this.f15449c = true;
            this.f15447a.getView().setTag(R.id.wrapped_composition_tag, null);
            androidx.lifecycle.r rVar = this.f15450d;
            if (rVar != null) {
                rVar.c(this);
            }
        }
        this.f15448b.m();
    }

    public final void c(Function2 function2) {
        this.f15447a.setOnViewTreeOwnersAvailable(new C0038g(13, this, function2));
    }
}
