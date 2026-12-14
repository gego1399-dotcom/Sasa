package io.sentry;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: io.sentry.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3851e extends AbstractCollection implements Queue, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public transient Object[] f49078a;

    /* renamed from: b, reason: collision with root package name */
    public transient int f49079b = 0;

    /* renamed from: c, reason: collision with root package name */
    public transient int f49080c = 0;

    /* renamed from: d, reason: collision with root package name */
    public transient boolean f49081d = false;

    /* renamed from: e, reason: collision with root package name */
    public final int f49082e;

    public C3851e(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        Object[] objArr = new Object[i10];
        this.f49078a = objArr;
        this.f49082e = objArr.length;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int i10 = this.f49082e;
        this.f49078a = new Object[i10];
        int readInt = objectInputStream.readInt();
        for (int i11 = 0; i11 < readInt; i11++) {
            this.f49078a[i11] = objectInputStream.readObject();
        }
        this.f49079b = 0;
        boolean z5 = readInt == i10;
        this.f49081d = z5;
        if (z5) {
            this.f49080c = 0;
        } else {
            this.f49080c = readInt;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        C3848d c3848d = new C3848d(this);
        while (c3848d.hasNext()) {
            objectOutputStream.writeObject(c3848d.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public final boolean add(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Attempted to add null object to queue");
        }
        int size = size();
        int i10 = this.f49082e;
        if (size == i10) {
            remove();
        }
        Object[] objArr = this.f49078a;
        int i11 = this.f49080c;
        int i12 = i11 + 1;
        this.f49080c = i12;
        objArr[i11] = obj;
        if (i12 >= i10) {
            this.f49080c = 0;
        }
        if (this.f49080c == this.f49079b) {
            this.f49081d = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f49081d = false;
        this.f49079b = 0;
        this.f49080c = 0;
        Arrays.fill(this.f49078a, (Object) null);
    }

    @Override // java.util.Queue
    public final Object element() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return peek();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C3848d(this);
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        add(obj);
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f49078a[this.f49079b];
    }

    @Override // java.util.Queue
    public final Object poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    @Override // java.util.Queue
    public final Object remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        Object[] objArr = this.f49078a;
        int i10 = this.f49079b;
        Object obj = objArr[i10];
        if (obj != null) {
            int i11 = i10 + 1;
            this.f49079b = i11;
            objArr[i10] = null;
            if (i11 >= this.f49082e) {
                this.f49079b = 0;
            }
            this.f49081d = false;
        }
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        int i10 = this.f49080c;
        int i11 = this.f49079b;
        int i12 = this.f49082e;
        if (i10 < i11) {
            return (i12 - i11) + i10;
        }
        if (i10 != i11) {
            return i10 - i11;
        }
        if (this.f49081d) {
            return i12;
        }
        return 0;
    }
}
