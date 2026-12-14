package e;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.Z;
import com.talabat.R;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o4.C4488a;

/* loaded from: classes3.dex */
public class p extends Dialog implements InterfaceC1349x, InterfaceC3078D, Y3.d, m4.f {

    /* renamed from: a, reason: collision with root package name */
    public C1351z f43087a;

    /* renamed from: b, reason: collision with root package name */
    public final m4.e f43088b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f43089c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f43090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, int i10) {
        super(context, i10);
        Intrinsics.d(context, "context");
        this.f43088b = new m4.e(new C4488a(this, new i4.q(2, this)));
        final int i11 = 0;
        this.f43089c = LazyKt.lazy(new Function0(this) { // from class: e.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p f43086b;

            {
                this.f43086b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        Y3.a aVar = new Y3.a();
                        this.f43086b.getNavigationEventDispatcher().b(aVar);
                        return aVar;
                    default:
                        return new C3077C(new Ye.p(13, this.f43086b));
                }
            }
        });
        final int i12 = 1;
        this.f43090d = LazyKt.lazy(new Function0(this) { // from class: e.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p f43086b;

            {
                this.f43086b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        Y3.a aVar = new Y3.a();
                        this.f43086b.getNavigationEventDispatcher().b(aVar);
                        return aVar;
                    default:
                        return new C3077C(new Ye.p(13, this.f43086b));
                }
            }
        });
    }

    public static void a(p pVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.d(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        View decorView = window.getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        Z.f(decorView, this);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.c(decorView2, "getDecorView(...)");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        Intrinsics.checkNotNull(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.c(decorView3, "getDecorView(...)");
        A2.k.V(decorView3, this);
        Window window4 = getWindow();
        Intrinsics.checkNotNull(window4);
        View decorView4 = window4.getDecorView();
        Intrinsics.c(decorView4, "getDecorView(...)");
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final androidx.lifecycle.r getLifecycle() {
        C1351z c1351z = this.f43087a;
        if (c1351z != null) {
            return c1351z;
        }
        C1351z c1351z2 = new C1351z(this, true);
        this.f43087a = c1351z2;
        return c1351z2;
    }

    @Override // Y3.d
    public final Y3.c getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().b().f43051c;
    }

    @Override // e.InterfaceC3078D
    public final C3077C getOnBackPressedDispatcher() {
        return (C3077C) this.f43090d.getValue();
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.f43088b.f51642b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((Y3.a) this.f43089c.getValue()).a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            C3077C onBackPressedDispatcher = getOnBackPressedDispatcher();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            Intrinsics.c(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            onBackPressedDispatcher.c(onBackInvokedDispatcher);
        }
        this.f43088b.b(bundle);
        C1351z c1351z = this.f43087a;
        if (c1351z == null) {
            c1351z = new C1351z(this, true);
            this.f43087a = c1351z;
        }
        c1351z.f(EnumC1342p.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.c(onSaveInstanceState, "onSaveInstanceState(...)");
        this.f43088b.c(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        C1351z c1351z = this.f43087a;
        if (c1351z == null) {
            c1351z = new C1351z(this, true);
            this.f43087a = c1351z;
        }
        c1351z.f(EnumC1342p.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        C1351z c1351z = this.f43087a;
        if (c1351z == null) {
            c1351z = new C1351z(this, true);
            this.f43087a = c1351z;
        }
        c1351z.f(EnumC1342p.ON_DESTROY);
        this.f43087a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        b();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.d(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.d(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}
