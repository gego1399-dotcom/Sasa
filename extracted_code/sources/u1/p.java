package u1;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Z;
import com.talabat.R;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.InterfaceC4633e;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class p extends e.p {

    /* renamed from: e, reason: collision with root package name */
    public Function0 f55344e;

    /* renamed from: f, reason: collision with root package name */
    public o f55345f;

    /* renamed from: g, reason: collision with root package name */
    public final View f55346g;

    /* renamed from: h, reason: collision with root package name */
    public final n f55347h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f55348i;

    public p(Function0 function0, o oVar, View view, q1.t tVar, InterfaceC4633e interfaceC4633e, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), oVar.f55342e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f55344e = function0;
        this.f55345f = oVar;
        this.f55346g = view;
        float f6 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        Hf.c.Q(window, this.f55345f.f55342e);
        window.setGravity(17);
        if (!this.f55345f.f55342e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                i.f55327a.a(attributes);
            }
            if (i10 >= 30) {
                j jVar = j.f55328a;
                jVar.a(attributes, 0);
                jVar.b(attributes, 0);
            }
            window.setAttributes(attributes);
        }
        n nVar = new n(getContext(), window);
        setTitle(this.f55345f.f55343f);
        nVar.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        nVar.setClipChildren(false);
        nVar.setElevation(interfaceC4633e.i0(f6));
        nVar.setOutlineProvider(new D0.m(3));
        this.f55347h = nVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            c(viewGroup);
        }
        setContentView(nVar);
        Z.f(nVar, Z.c(view));
        Z.g(nVar, Z.d(view));
        A2.k.V(nVar, A2.k.q(view));
        d(this.f55344e, this.f55345f, tVar);
        AbstractC5192a.i(getOnBackPressedDispatcher(), this, new C4895a(this, 1));
    }

    public static final void c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof n) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                c(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void d(Function0 function0, o oVar, q1.t tVar) {
        int i10;
        this.f55344e = function0;
        this.f55345f = oVar;
        w wVar = oVar.f55340c;
        boolean b7 = h.b(this.f55346g);
        int ordinal = wVar.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                b7 = true;
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                b7 = false;
            }
        }
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(b7 ? 8192 : -8193, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        int ordinal2 = tVar.ordinal();
        if (ordinal2 == 0) {
            i10 = 0;
        } else {
            if (ordinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = 1;
        }
        n nVar = this.f55347h;
        nVar.setLayoutDirection(i10);
        boolean z5 = oVar.f55342e;
        boolean z6 = oVar.f55341d;
        Window window2 = nVar.f55334i;
        boolean z10 = (nVar.m && z6 == nVar.f55336k && z5 == nVar.f55337l) ? false : true;
        nVar.f55336k = z6;
        nVar.f55337l = z5;
        if (z10) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i11 = z6 ? -2 : -1;
            if (i11 != attributes.width || !nVar.m) {
                window2.setLayout(i11, -2);
                nVar.m = true;
            }
        }
        setCanceledOnTouchOutside(oVar.f55339b);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(z5 ? 0 : Build.VERSION.SDK_INT < 31 ? 16 : 48);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (!this.f55345f.f55338a || !keyEvent.isTracking() || keyEvent.isCanceled() || i10 != 111) {
            return super.onKeyUp(i10, keyEvent);
        }
        this.f55344e.invoke();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        if (r5 <= r1) goto L35;
     */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = super.onTouchEvent(r10)
            u1.o r1 = r9.f55345f
            boolean r1 = r1.f55339b
            r2 = 3
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L8b
            u1.n r1 = r9.f55347h
            r1.getClass()
            float r5 = r10.getX()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            float r5 = r10.getY()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            android.view.View r5 = r1.getChildAt(r3)
            if (r5 != 0) goto L39
            goto L6e
        L39:
            int r6 = r1.getLeft()
            int r7 = r5.getLeft()
            int r7 = r7 + r6
            int r6 = r5.getWidth()
            int r6 = r6 + r7
            int r1 = r1.getTop()
            int r8 = r5.getTop()
            int r8 = r8 + r1
            int r1 = r5.getHeight()
            int r1 = r1 + r8
            float r5 = r10.getX()
            int r5 = Mj.a.R(r5)
            if (r7 > r5) goto L6e
            if (r5 > r6) goto L6e
            float r5 = r10.getY()
            int r5 = Mj.a.R(r5)
            if (r8 > r5) goto L6e
            if (r5 > r1) goto L6e
            goto L8b
        L6e:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L88
            if (r10 == r4) goto L7c
            if (r10 == r2) goto L79
            goto L95
        L79:
            r9.f55348i = r3
            return r0
        L7c:
            boolean r10 = r9.f55348i
            if (r10 == 0) goto L95
            kotlin.jvm.functions.Function0 r10 = r9.f55344e
            r10.invoke()
            r9.f55348i = r3
            return r4
        L88:
            r9.f55348i = r4
            return r4
        L8b:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L96
            if (r10 == r4) goto L96
            if (r10 == r2) goto L96
        L95:
            return r0
        L96:
            r9.f55348i = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.p.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
