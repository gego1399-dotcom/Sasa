package hd;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes3.dex */
public final class h0 extends AbstractC3582n implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public transient Map f46288d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f46289e;

    /* renamed from: f, reason: collision with root package name */
    public transient gd.s f46290f;

    public h0(Map map) {
        P4.y.k(map.isEmpty());
        this.f46288d = map;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Object readObject = objectInputStream.readObject();
        Objects.requireNonNull(readObject);
        this.f46290f = (gd.s) readObject;
        Object readObject2 = objectInputStream.readObject();
        Objects.requireNonNull(readObject2);
        Map map = (Map) readObject2;
        this.f46288d = map;
        this.f46289e = 0;
        for (Collection collection : map.values()) {
            P4.y.k(!collection.isEmpty());
            this.f46289e = collection.size() + this.f46289e;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f46290f);
        objectOutputStream.writeObject(this.f46288d);
    }

    @Override // hd.AbstractC3582n
    public final Map c() {
        Map map = this.f46288d;
        return map instanceof NavigableMap ? new C3574f(this, (NavigableMap) this.f46288d) : map instanceof SortedMap ? new C3577i(this, (SortedMap) this.f46288d) : new C3572d(this, this.f46288d);
    }

    @Override // hd.AbstractC3582n
    public final Set d() {
        Map map = this.f46288d;
        return map instanceof NavigableMap ? new C3575g(this, (NavigableMap) this.f46288d) : map instanceof SortedMap ? new C3578j(this, (SortedMap) this.f46288d) : new C3573e(this, this.f46288d);
    }

    public final void f() {
        Iterator it = this.f46288d.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f46288d.clear();
        this.f46289e = 0;
    }

    public final Collection g() {
        return (List) this.f46290f.get();
    }
}
