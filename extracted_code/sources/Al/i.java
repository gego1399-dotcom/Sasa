package al;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public Object f20077a;

    /* renamed from: b, reason: collision with root package name */
    public int f20078b = -2;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f20079c;

    public i(j jVar) {
        this.f20079c = jVar;
    }

    public final void a() {
        Object invoke;
        int i10 = this.f20078b;
        j jVar = this.f20079c;
        if (i10 == -2) {
            invoke = jVar.f20080a.invoke();
        } else {
            Function1 function1 = jVar.f20081b;
            Object obj = this.f20077a;
            Intrinsics.checkNotNull(obj);
            invoke = function1.invoke(obj);
        }
        this.f20077a = invoke;
        this.f20078b = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f20078b < 0) {
            a();
        }
        return this.f20078b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f20078b < 0) {
            a();
        }
        if (this.f20078b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f20077a;
        Intrinsics.b(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f20078b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
