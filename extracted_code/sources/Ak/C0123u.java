package Ak;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: Ak.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0123u extends AbstractList implements RandomAccess, v {

    /* renamed from: b, reason: collision with root package name */
    public static final N f945b = new N(new C0123u());

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f946a;

    public C0123u() {
        this.f946a = new ArrayList();
    }

    @Override // Ak.v
    public final AbstractC0108e T(int i10) {
        AbstractC0108e xVar;
        ArrayList arrayList = this.f946a;
        Object obj = arrayList.get(i10);
        if (obj instanceof AbstractC0108e) {
            xVar = (AbstractC0108e) obj;
        } else if (obj instanceof String) {
            try {
                xVar = new x(((String) obj).getBytes(Constants.ENCODING));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            xVar = new x(bArr2);
        }
        if (xVar != obj) {
            arrayList.set(i10, xVar);
        }
        return xVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f946a.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f946a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f946a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // Ak.v
    public final List e() {
        return Collections.unmodifiableList(this.f946a);
    }

    @Override // Ak.v
    public final N g() {
        return new N(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f946a;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0108e) {
            AbstractC0108e abstractC0108e = (AbstractC0108e) obj;
            String E10 = abstractC0108e.E();
            if (abstractC0108e.x()) {
                arrayList.set(i10, E10);
            }
            return E10;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = AbstractC0121s.f943a;
        try {
            String str = new String(bArr, Constants.ENCODING);
            if (G.c(0, bArr.length, bArr) == 0) {
                arrayList.set(i10, str);
            }
            return str;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // Ak.v
    public final void m(x xVar) {
        this.f946a.add(xVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        Object remove = this.f946a.remove(i10);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof AbstractC0108e) {
            return ((AbstractC0108e) remove).E();
        }
        byte[] bArr = (byte[]) remove;
        byte[] bArr2 = AbstractC0121s.f943a;
        try {
            return new String(bArr, Constants.ENCODING);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        Object obj2 = this.f946a.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC0108e) {
            return ((AbstractC0108e) obj2).E();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = AbstractC0121s.f943a;
        try {
            return new String(bArr, Constants.ENCODING);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f946a.size();
    }

    public C0123u(v vVar) {
        this.f946a = new ArrayList(vVar.size());
        addAll(vVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection instanceof v) {
            collection = ((v) collection).e();
        }
        boolean addAll = this.f946a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
