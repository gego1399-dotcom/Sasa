package y;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5260c implements Iterator, Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public int f57912a;

    /* renamed from: b, reason: collision with root package name */
    public int f57913b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f57914c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5263f f57915d;

    public C5260c(C5263f c5263f) {
        this.f57915d = c5263f;
        this.f57912a = c5263f.f57902c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f57914c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i10 = this.f57913b;
        C5263f c5263f = this.f57915d;
        return Intrinsics.areEqual(key, c5263f.f(i10)) && Intrinsics.areEqual(entry.getValue(), c5263f.j(this.f57913b));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f57914c) {
            return this.f57915d.f(this.f57913b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f57914c) {
            return this.f57915d.j(this.f57913b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f57913b < this.f57912a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f57914c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i10 = this.f57913b;
        C5263f c5263f = this.f57915d;
        Object f6 = c5263f.f(i10);
        Object j10 = c5263f.j(this.f57913b);
        return (f6 == null ? 0 : f6.hashCode()) ^ (j10 != null ? j10.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f57913b++;
        this.f57914c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f57914c) {
            throw new IllegalStateException();
        }
        this.f57915d.h(this.f57913b);
        this.f57913b--;
        this.f57912a--;
        this.f57914c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f57914c) {
            return this.f57915d.i(this.f57913b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + ContainerUtils.KEY_VALUE_DELIMITER + getValue();
    }
}
