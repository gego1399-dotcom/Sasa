package j2;

import Bd.o;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* renamed from: j2.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3907e implements KeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final KeyListener f49756a;

    /* renamed from: b, reason: collision with root package name */
    public final ie.i f49757b;

    public C3907e(KeyListener keyListener) {
        ie.i iVar = new ie.i(6);
        this.f49756a = keyListener;
        this.f49757b = iVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f49756a.clearMetaKeyState(view, editable, i10);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f49756a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        boolean z5;
        this.f49757b.getClass();
        if (i10 != 67 ? i10 != 112 ? false : o.B(editable, keyEvent, true) : o.B(editable, keyEvent, false)) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z5 = true;
        } else {
            z5 = false;
        }
        return z5 || this.f49756a.onKeyDown(view, editable, i10, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f49756a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f49756a.onKeyUp(view, editable, i10, keyEvent);
    }
}
