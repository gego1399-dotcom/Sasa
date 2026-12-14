package e;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import o4.C4488a;

/* renamed from: e.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3084e implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43070a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43071b;

    public /* synthetic */ C3084e(int i10, Object obj) {
        this.f43070a = i10;
        this.f43071b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        Window window;
        View peekDecorView;
        switch (this.f43070a) {
            case 0:
                n nVar = (n) this.f43071b;
                if (enumC1342p == EnumC1342p.ON_STOP && (window = nVar.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                n.f((n) this.f43071b, interfaceC1349x, enumC1342p);
                break;
            default:
                C4488a c4488a = (C4488a) this.f43071b;
                if (enumC1342p != EnumC1342p.ON_START) {
                    if (enumC1342p == EnumC1342p.ON_STOP) {
                        c4488a.f53399h = false;
                        break;
                    }
                } else {
                    c4488a.f53399h = true;
                    break;
                }
                break;
        }
    }
}
