package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class D extends AbstractC4076f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50817a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f50818b;

    public D(List delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f50818b = delegate;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f50817a) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        switch (this.f50817a) {
            case 0:
                return ((List) this.f50818b).size();
            default:
                return ((kotlin.text.i) this.f50818b).f50946a.groupCount() + 1;
        }
    }

    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.f50817a) {
            case 0:
                return ((List) this.f50818b).get(q.q(i10, this));
            default:
                String group = ((kotlin.text.i) this.f50818b).f50946a.group(i10);
                return group == null ? "" : group;
        }
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f50817a) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f50817a) {
            case 0:
                return new B(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f50817a) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public ListIterator listIterator() {
        switch (this.f50817a) {
            case 0:
                return new B(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public ListIterator listIterator(int i10) {
        switch (this.f50817a) {
            case 0:
                return new B(this, i10);
            default:
                return super.listIterator(i10);
        }
    }

    public D(kotlin.text.i iVar) {
        this.f50818b = iVar;
    }
}
