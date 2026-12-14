package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import dc.C2912h0;
import j2.C3904b;
import j2.C3907e;
import j2.C3911i;
import j2.RunnableC3910h;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k.AbstractC3997a;

/* renamed from: androidx.appcompat.widget.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1261x {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f20614a;

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.plugin.platform.y f20615b;

    public C1261x(EditText editText) {
        this.f20614a = editText;
        this.f20615b = new io.flutter.plugin.platform.y(editText);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C2912h0) this.f20615b.f47495b).getClass();
        if (keyListener instanceof C3907e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C3907e(keyListener);
    }

    public final void b(AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f20614a.getContext().obtainStyledAttributes(attributeSet, AbstractC3997a.f50288i, i10, 0);
        try {
            boolean z5 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            d(z5);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final C3904b c(InputConnection inputConnection, EditorInfo editorInfo) {
        io.flutter.plugin.platform.y yVar = this.f20615b;
        if (inputConnection == null) {
            yVar.getClass();
            inputConnection = null;
        } else {
            C2912h0 c2912h0 = (C2912h0) yVar.f47495b;
            c2912h0.getClass();
            if (!(inputConnection instanceof C3904b)) {
                inputConnection = new C3904b((EditText) c2912h0.f42119b, inputConnection, editorInfo);
            }
        }
        return (C3904b) inputConnection;
    }

    public final void d(boolean z5) {
        C3911i c3911i = (C3911i) ((C2912h0) this.f20615b.f47495b).f42120c;
        if (c3911i.f49765c != z5) {
            if (c3911i.f49764b != null) {
                h2.j a2 = h2.j.a();
                RunnableC3910h runnableC3910h = c3911i.f49764b;
                a2.getClass();
                Rd.A0.k(runnableC3910h, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a2.f46086a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a2.f46087b.remove(runnableC3910h);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c3911i.f49765c = z5;
            if (z5) {
                C3911i.a(c3911i.f49763a, h2.j.a().c());
            }
        }
    }
}
