package l;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import de.C2959j;
import java.util.List;
import p.AbstractC4544b;
import p.AbstractC4553k;
import p.AbstractC4554l;
import p.AbstractC4555m;

/* renamed from: l.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class WindowCallbackC4116w implements Window.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Window.Callback f51133a;

    /* renamed from: b, reason: collision with root package name */
    public C4089H f51134b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f51135c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f51136d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f51137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C4082A f51138f;

    public WindowCallbackC4116w(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A, Window.Callback callback) {
        this.f51138f = layoutInflaterFactory2C4082A;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f51133a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f51135c = true;
            callback.onContentChanged();
        } finally {
            this.f51135c = false;
        }
    }

    public final boolean b(int i10, Menu menu) {
        return this.f51133a.onMenuOpened(i10, menu);
    }

    public final void c(int i10, Menu menu) {
        this.f51133a.onPanelClosed(i10, menu);
    }

    public final void d(List list, Menu menu, int i10) {
        AbstractC4554l.a(this.f51133a, list, menu, i10);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f51133a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z5 = this.f51136d;
        Window.Callback callback = this.f51133a;
        return z5 ? callback.dispatchKeyEvent(keyEvent) : this.f51138f.u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.f51133a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51138f;
            layoutInflaterFactory2C4082A.A();
            AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
            if (abstractC4094a == null || !abstractC4094a.k(keyCode, keyEvent)) {
                C4119z c4119z = layoutInflaterFactory2C4082A.f50972M;
                if (c4119z == null || !layoutInflaterFactory2C4082A.F(c4119z, keyEvent.getKeyCode(), keyEvent)) {
                    if (layoutInflaterFactory2C4082A.f50972M == null) {
                        C4119z z5 = layoutInflaterFactory2C4082A.z(0);
                        layoutInflaterFactory2C4082A.G(z5, keyEvent);
                        boolean F5 = layoutInflaterFactory2C4082A.F(z5, keyEvent.getKeyCode(), keyEvent);
                        z5.f51153k = false;
                        if (F5) {
                        }
                    }
                    return false;
                }
                C4119z c4119z2 = layoutInflaterFactory2C4082A.f50972M;
                if (c4119z2 != null) {
                    c4119z2.f51154l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f51133a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f51133a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f51133a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f51133a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f51133a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f51133a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f51135c) {
            this.f51133a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        if (i10 != 0 || (menu instanceof q.k)) {
            return this.f51133a.onCreatePanelMenu(i10, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i10) {
        C4089H c4089h = this.f51134b;
        if (c4089h != null) {
            View view = i10 == 0 ? new View(c4089h.f51022a.f51023a.f20532a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f51133a.onCreatePanelView(i10);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f51133a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        return this.f51133a.onMenuItemSelected(i10, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i10, Menu menu) {
        b(i10, menu);
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51138f;
        if (i10 == 108) {
            layoutInflaterFactory2C4082A.A();
            AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
            if (abstractC4094a != null) {
                abstractC4094a.c(true);
            }
        } else {
            layoutInflaterFactory2C4082A.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i10, Menu menu) {
        if (this.f51137e) {
            this.f51133a.onPanelClosed(i10, menu);
            return;
        }
        c(i10, menu);
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51138f;
        if (i10 == 108) {
            layoutInflaterFactory2C4082A.A();
            AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
            if (abstractC4094a != null) {
                abstractC4094a.c(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            C4119z z5 = layoutInflaterFactory2C4082A.z(i10);
            if (z5.m) {
                layoutInflaterFactory2C4082A.s(z5, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z5) {
        AbstractC4555m.a(this.f51133a, z5);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i10, View view, Menu menu) {
        q.k kVar = menu instanceof q.k ? (q.k) menu : null;
        if (i10 == 0 && kVar == null) {
            return false;
        }
        if (kVar != null) {
            kVar.f54163y = true;
        }
        C4089H c4089h = this.f51134b;
        if (c4089h != null && i10 == 0) {
            C4090I c4090i = c4089h.f51022a;
            if (!c4090i.f51026d) {
                c4090i.f51023a.f20543l = true;
                c4090i.f51026d = true;
            }
        }
        boolean onPreparePanel = this.f51133a.onPreparePanel(i10, view, menu);
        if (kVar != null) {
            kVar.f54163y = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
        q.k kVar = this.f51138f.z(0).f51150h;
        if (kVar != null) {
            d(list, kVar, i10);
        } else {
            d(list, menu, i10);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return AbstractC4553k.a(this.f51133a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f51133a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z5) {
        this.f51133a.onWindowFocusChanged(z5);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return AbstractC4553k.b(this.f51133a, callback, i10);
        }
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51138f;
        C2959j c2959j = new C2959j(layoutInflaterFactory2C4082A.f50993k, callback);
        AbstractC4544b m = layoutInflaterFactory2C4082A.m(c2959j);
        if (m != null) {
            return c2959j.E(m);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f51133a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
