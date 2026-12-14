package e0;

import B.C0128c;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.talabat.R;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.InterfaceC4633e;
import x8.AbstractC5192a;

/* renamed from: e0.w0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogC3145w0 extends e.p {

    /* renamed from: e, reason: collision with root package name */
    public Function0 f43784e;

    /* renamed from: f, reason: collision with root package name */
    public J0 f43785f;

    /* renamed from: g, reason: collision with root package name */
    public final View f43786g;

    /* renamed from: h, reason: collision with root package name */
    public final C3141u0 f43787h;

    public DialogC3145w0(Function0 function0, J0 j02, View view, q1.t tVar, InterfaceC4633e interfaceC4633e, UUID uuid, C0128c c0128c, dl.G g8, boolean z5) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.f43784e = function0;
        this.f43785f = j02;
        this.f43786g = view;
        float f6 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        Hf.c.Q(window, false);
        C3141u0 c3141u0 = new C3141u0(getContext(), this.f43785f.f43255b, this.f43784e, c0128c, g8);
        c3141u0.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c3141u0.setClipChildren(false);
        c3141u0.setElevation(interfaceC4633e.i0(f6));
        c3141u0.setOutlineProvider(new D0.m(2));
        this.f43787h = c3141u0;
        setContentView(c3141u0);
        androidx.lifecycle.Z.f(c3141u0, androidx.lifecycle.Z.c(view));
        androidx.lifecycle.Z.g(c3141u0, androidx.lifecycle.Z.d(view));
        A2.k.V(c3141u0, A2.k.q(view));
        c(this.f43784e, this.f43785f, tVar);
        C3.c cVar = new C3.c(window.getDecorView());
        int i10 = Build.VERSION.SDK_INT;
        A2.k l02 = i10 >= 35 ? new R1.L0(window, cVar) : i10 >= 30 ? new R1.J0(window, cVar) : new R1.I0(window, cVar);
        boolean z6 = !z5;
        l02.X(z6);
        l02.W(z6);
        AbstractC5192a.i(getOnBackPressedDispatcher(), this, new C3143v0(this, 0));
    }

    public final void c(Function0 function0, J0 j02, q1.t tVar) {
        this.f43784e = function0;
        this.f43785f = j02;
        u1.w wVar = j02.f43254a;
        ViewGroup.LayoutParams layoutParams = this.f43786g.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i10 = 1;
        boolean z5 = (layoutParams2 == null || (layoutParams2.flags & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 0) ? false : true;
        int ordinal = wVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                z5 = true;
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                z5 = false;
            }
        }
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(z5 ? 8192 : -8193, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        int ordinal2 = tVar.ordinal();
        if (ordinal2 == 0) {
            i10 = 0;
        } else if (ordinal2 != 1) {
            throw new NoWhenBranchMatchedException();
        }
        this.f43787h.setLayoutDirection(i10);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent) {
            this.f43784e.invoke();
        }
        return onTouchEvent;
    }
}
