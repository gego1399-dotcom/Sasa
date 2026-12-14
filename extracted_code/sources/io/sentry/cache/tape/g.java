package io.sentry.cache.tape;

import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public final class g implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f49035a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f49036b;

    /* renamed from: c, reason: collision with root package name */
    public int f49037c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f49038d;

    public g(h hVar) {
        this.f49038d = hVar;
        this.f49036b = hVar.f49044e.f49033a;
        this.f49037c = hVar.f49047h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        h hVar = this.f49038d;
        if (hVar.f49050k) {
            throw new IllegalStateException("closed");
        }
        if (hVar.f49047h == this.f49037c) {
            return this.f49035a != hVar.f49043d;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte[] bArr = h.f49039l;
        h hVar = this.f49038d;
        if (hVar.f49050k) {
            throw new IllegalStateException("closed");
        }
        if (hVar.f49047h != this.f49037c) {
            throw new ConcurrentModificationException();
        }
        int i10 = hVar.f49043d;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        if (this.f49035a >= i10) {
            throw new NoSuchElementException();
        }
        try {
            f R5 = hVar.R(this.f49036b);
            int i11 = R5.f49034b;
            long j10 = R5.f49033a;
            byte[] bArr2 = new byte[i11];
            long j11 = j10 + 4;
            long R02 = hVar.R0(j11);
            this.f49036b = R02;
            if (!hVar.O0(i11, R02, bArr2)) {
                this.f49035a = hVar.f49043d;
                return bArr;
            }
            this.f49036b = hVar.R0(j11 + i11);
            this.f49035a++;
            return bArr2;
        } catch (IOException e10) {
            throw e10;
        } catch (OutOfMemoryError unused) {
            hVar.M0();
            this.f49035a = hVar.f49043d;
            return bArr;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        h hVar = this.f49038d;
        if (hVar.f49047h != this.f49037c) {
            throw new ConcurrentModificationException();
        }
        if (hVar.f49043d == 0) {
            throw new NoSuchElementException();
        }
        if (this.f49035a != 1) {
            throw new UnsupportedOperationException("Removal is only permitted from the head.");
        }
        hVar.L0(1);
        this.f49037c = hVar.f49047h;
        this.f49035a--;
    }
}
