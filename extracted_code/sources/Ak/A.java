package Ak;

import com.google.android.recaptcha.internal.C2571w0;
import dc.j1;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* loaded from: classes4.dex */
public final class A implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f844a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f845b;

    /* renamed from: c, reason: collision with root package name */
    public Object f846c;

    public A(ae.j jVar, Iterator it) {
        this.f844a = 2;
        this.f845b = jVar;
        this.f846c = it;
    }

    public x a() {
        x xVar;
        Stack stack = (Stack) this.f845b;
        x xVar2 = (x) this.f846c;
        if (xVar2 == null) {
            throw new NoSuchElementException();
        }
        while (true) {
            if (!stack.isEmpty()) {
                AbstractC0108e abstractC0108e = ((C) stack.pop()).f853d;
                while (abstractC0108e instanceof C) {
                    C c2 = (C) abstractC0108e;
                    stack.push(c2);
                    abstractC0108e = c2.f852c;
                }
                x xVar3 = (x) abstractC0108e;
                if (xVar3.f951b.length != 0) {
                    xVar = xVar3;
                    break;
                }
            } else {
                xVar = null;
                break;
            }
        }
        this.f846c = xVar;
        return xVar2;
    }

    public com.google.android.recaptcha.internal.B b() {
        com.google.android.recaptcha.internal.B b7;
        ArrayDeque arrayDeque = (ArrayDeque) this.f845b;
        com.google.android.recaptcha.internal.B b8 = (com.google.android.recaptcha.internal.B) this.f846c;
        if (b8 == null) {
            throw new NoSuchElementException();
        }
        do {
            b7 = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            com.google.android.recaptcha.internal.E e10 = ((C2571w0) arrayDeque.pop()).f32709e;
            while (e10 instanceof C2571w0) {
                C2571w0 c2571w0 = (C2571w0) e10;
                arrayDeque.push(c2571w0);
                e10 = c2571w0.f32708d;
            }
            b7 = (com.google.android.recaptcha.internal.B) e10;
        } while (b7.s() == 0);
        this.f846c = b7;
        return b8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f844a) {
            case 0:
                return ((x) this.f846c) != null;
            case 1:
                return ((com.google.android.recaptcha.internal.B) this.f846c) != null;
            case 2:
                return ((ae.j) this.f845b).hasNext() || ((Iterator) this.f846c).hasNext();
            default:
                return ((io.sentry.cache.tape.g) this.f845b).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f844a) {
            case 0:
                return a();
            case 1:
                return b();
            case 2:
                ae.j jVar = (ae.j) this.f845b;
                return jVar.hasNext() ? (j1) jVar.next() : (j1) ((Iterator) this.f846c).next();
            default:
                return ((io.sentry.cache.tape.c) this.f846c).f49031c.e((byte[]) ((io.sentry.cache.tape.g) this.f845b).next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f844a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                ((io.sentry.cache.tape.g) this.f845b).remove();
                return;
        }
    }

    public A(com.google.android.recaptcha.internal.E e10) {
        this.f844a = 1;
        if (!(e10 instanceof C2571w0)) {
            this.f845b = null;
            this.f846c = (com.google.android.recaptcha.internal.B) e10;
            return;
        }
        C2571w0 c2571w0 = (C2571w0) e10;
        ArrayDeque arrayDeque = new ArrayDeque(c2571w0.f32711g);
        this.f845b = arrayDeque;
        arrayDeque.push(c2571w0);
        com.google.android.recaptcha.internal.E e11 = c2571w0.f32708d;
        while (e11 instanceof C2571w0) {
            C2571w0 c2571w02 = (C2571w0) e11;
            ((ArrayDeque) this.f845b).push(c2571w02);
            e11 = c2571w02.f32708d;
        }
        this.f846c = (com.google.android.recaptcha.internal.B) e11;
    }

    public A(io.sentry.cache.tape.c cVar, io.sentry.cache.tape.g gVar) {
        this.f844a = 3;
        this.f846c = cVar;
        this.f845b = gVar;
    }

    public A(AbstractC0108e abstractC0108e) {
        this.f844a = 0;
        this.f845b = new Stack();
        while (abstractC0108e instanceof C) {
            C c2 = (C) abstractC0108e;
            ((Stack) this.f845b).push(c2);
            abstractC0108e = c2.f852c;
        }
        this.f846c = (x) abstractC0108e;
    }
}
