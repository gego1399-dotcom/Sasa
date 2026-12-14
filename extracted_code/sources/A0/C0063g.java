package A0;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.AndroidComposeView;
import com.talabat.R;
import kotlin.Unit;

/* renamed from: A0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0063g implements A {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f294f = true;

    /* renamed from: a, reason: collision with root package name */
    public final AndroidComposeView f295a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f296b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public E0.b f297c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f298d;

    /* renamed from: e, reason: collision with root package name */
    public final ComponentCallbacks2C0061e f299e;

    public C0063g(AndroidComposeView androidComposeView) {
        this.f295a = androidComposeView;
        ComponentCallbacks2C0061e componentCallbacks2C0061e = new ComponentCallbacks2C0061e(0, this);
        this.f299e = componentCallbacks2C0061e;
        if (androidComposeView.isAttachedToWindow()) {
            Context context = androidComposeView.getContext();
            if (!this.f298d) {
                context.getApplicationContext().registerComponentCallbacks(componentCallbacks2C0061e);
                this.f298d = true;
            }
        }
        androidComposeView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0062f(0, this));
    }

    @Override // A0.A
    public final D0.c a() {
        D0.e iVar;
        D0.c cVar;
        synchronized (this.f296b) {
            try {
                AndroidComposeView androidComposeView = this.f295a;
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 29) {
                    AbstractC0058b.b(androidComposeView);
                }
                if (i10 >= 29) {
                    iVar = new D0.g();
                } else if (f294f) {
                    try {
                        iVar = new D0.f(this.f295a, new C0075t(), new C0.b());
                    } catch (Throwable unused) {
                        f294f = false;
                        iVar = new D0.i(c(this.f295a));
                    }
                } else {
                    iVar = new D0.i(c(this.f295a));
                }
                cVar = new D0.c(iVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }

    @Override // A0.A
    public final void b(D0.c cVar) {
        synchronized (this.f296b) {
            if (!cVar.f3074s) {
                cVar.f3074s = true;
                cVar.b();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final E0.a c(AndroidComposeView androidComposeView) {
        E0.b bVar = this.f297c;
        if (bVar != null) {
            return bVar;
        }
        E0.b bVar2 = new E0.b(androidComposeView.getContext());
        bVar2.setClipChildren(false);
        bVar2.setClipToPadding(false);
        bVar2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        androidComposeView.addView(bVar2, -1);
        this.f297c = bVar2;
        return bVar2;
    }
}
