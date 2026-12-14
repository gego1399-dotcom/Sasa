package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* loaded from: classes.dex */
public final class C1 implements Queue, Collection, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final C3851e f47751a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f47752b = new AutoClosableReentrantLock();

    public C1(C3851e c3851e) {
        this.f47751a = c3851e;
    }

    @Override // java.util.Queue, java.util.Collection
    public final boolean add(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean add = this.f47751a.add(obj);
            autoClosableReentrantLock.close();
            return add;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean addAll = this.f47751a.addAll(collection);
            autoClosableReentrantLock.close();
            return addAll;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            this.f47751a.clear();
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean contains = this.f47751a.contains(obj);
            autoClosableReentrantLock.close();
            return contains;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean containsAll = this.f47751a.containsAll(collection);
            autoClosableReentrantLock.close();
            return containsAll;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Queue
    public final Object element() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            Object element = this.f47751a.element();
            autoClosableReentrantLock.close();
            return element;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean equals = this.f47751a.equals(obj);
            autoClosableReentrantLock.close();
            return equals;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            int hashCode = this.f47751a.hashCode();
            autoClosableReentrantLock.close();
            return hashCode;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean isEmpty = this.f47751a.isEmpty();
            autoClosableReentrantLock.close();
            return isEmpty;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f47751a.iterator();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean offer = this.f47751a.offer(obj);
            autoClosableReentrantLock.close();
            return offer;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Queue
    public final Object peek() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            Object peek = this.f47751a.peek();
            autoClosableReentrantLock.close();
            return peek;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            Object poll = this.f47751a.poll();
            autoClosableReentrantLock.close();
            return poll;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Queue
    public final Object remove() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            Object remove = this.f47751a.remove();
            autoClosableReentrantLock.close();
            return remove;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean removeAll = this.f47751a.removeAll(collection);
            autoClosableReentrantLock.close();
            return removeAll;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean retainAll = this.f47751a.retainAll(collection);
            autoClosableReentrantLock.close();
            return retainAll;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final int size() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            int size = this.f47751a.size();
            autoClosableReentrantLock.close();
            return size;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            Object[] array = this.f47751a.toArray();
            autoClosableReentrantLock.close();
            return array;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final String toString() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            String obj = this.f47751a.toString();
            autoClosableReentrantLock.close();
            return obj;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            boolean remove = this.f47751a.remove(obj);
            autoClosableReentrantLock.close();
            return remove;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47752b;
        autoClosableReentrantLock.a();
        try {
            Object[] array = this.f47751a.toArray(objArr);
            autoClosableReentrantLock.close();
            return array;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
