package q;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import l.DialogInterfaceC4101h;

/* loaded from: classes3.dex */
public final class l implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, v {

    /* renamed from: a, reason: collision with root package name */
    public SubMenuC4614C f54164a;

    /* renamed from: b, reason: collision with root package name */
    public DialogInterfaceC4101h f54165b;

    /* renamed from: c, reason: collision with root package name */
    public g f54166c;

    @Override // q.v
    public final void c(k kVar, boolean z5) {
        DialogInterfaceC4101h dialogInterfaceC4101h;
        if ((z5 || kVar == this.f54164a) && (dialogInterfaceC4101h = this.f54165b) != null) {
            dialogInterfaceC4101h.dismiss();
        }
    }

    @Override // q.v
    public final boolean f(k kVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        SubMenuC4614C subMenuC4614C = this.f54164a;
        g gVar = this.f54166c;
        if (gVar.f54134f == null) {
            gVar.f54134f = new f(gVar);
        }
        subMenuC4614C.q(gVar.f54134f.getItem(i10), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f54166c.c(this.f54164a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC4614C subMenuC4614C = this.f54164a;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f54165b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f54165b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC4614C.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC4614C.performShortcut(i10, keyEvent, 0);
    }
}
