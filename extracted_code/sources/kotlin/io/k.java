package kotlin.io;

import al.r;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public String f50880a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f50881b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f50882c;

    public k(r rVar) {
        this.f50882c = rVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f50880a == null && !this.f50881b) {
            String readLine = ((BufferedReader) this.f50882c.f20093b).readLine();
            this.f50880a = readLine;
            if (readLine == null) {
                this.f50881b = true;
            }
        }
        return this.f50880a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f50880a;
        this.f50880a = null;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
