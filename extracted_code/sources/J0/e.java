package j0;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f49735a;

    /* renamed from: b, reason: collision with root package name */
    public C3901b f49736b;

    /* renamed from: c, reason: collision with root package name */
    public int f49737c = 0;

    public e(Object[] objArr) {
        this.f49735a = objArr;
    }

    public final void a(int i10, Object obj) {
        int i11 = this.f49737c + 1;
        if (this.f49735a.length < i11) {
            p(i11);
        }
        Object[] objArr = this.f49735a;
        int i12 = this.f49737c;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i12 - i10);
        }
        objArr[i10] = obj;
        this.f49737c++;
    }

    public final void b(Object obj) {
        int i10 = this.f49737c + 1;
        if (this.f49735a.length < i10) {
            p(i10);
        }
        Object[] objArr = this.f49735a;
        int i11 = this.f49737c;
        objArr[i11] = obj;
        this.f49737c = i11 + 1;
    }

    public final void c(int i10, e eVar) {
        int i11 = eVar.f49737c;
        if (i11 == 0) {
            return;
        }
        int i12 = this.f49737c + i11;
        if (this.f49735a.length < i12) {
            p(i12);
        }
        Object[] objArr = this.f49735a;
        int i13 = this.f49737c;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(eVar.f49735a, 0, objArr, i10, i11);
        this.f49737c += i11;
    }

    public final void d(int i10, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i11 = this.f49737c + size;
        if (this.f49735a.length < i11) {
            p(i11);
        }
        Object[] objArr = this.f49735a;
        int i12 = this.f49737c;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            objArr[i10 + i13] = list.get(i13);
        }
        this.f49737c += size;
    }

    public final boolean e(int i10, Collection collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.f49737c + size;
        if (this.f49735a.length < i12) {
            p(i12);
        }
        Object[] objArr = this.f49735a;
        int i13 = this.f49737c;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i13 - i10);
        }
        for (Object obj : collection) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            objArr[i11 + i10] = obj;
            i11 = i14;
        }
        this.f49737c += size;
        return true;
    }

    public final List f() {
        C3901b c3901b = this.f49736b;
        if (c3901b != null) {
            return c3901b;
        }
        C3901b c3901b2 = new C3901b(0, this);
        this.f49736b = c3901b2;
        return c3901b2;
    }

    public final void g() {
        Object[] objArr = this.f49735a;
        int i10 = this.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f49737c = 0;
    }

    public final boolean j(Object obj) {
        int i10 = this.f49737c - 1;
        if (i10 >= 0) {
            for (int i11 = 0; !Intrinsics.areEqual(this.f49735a[i11], obj); i11++) {
                if (i11 != i10) {
                }
            }
            return true;
        }
        return false;
    }

    public final int k(Object obj) {
        Object[] objArr = this.f49735a;
        int i10 = this.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (Intrinsics.areEqual(obj, objArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public final boolean m(Object obj) {
        int k10 = k(obj);
        if (k10 < 0) {
            return false;
        }
        n(k10);
        return true;
    }

    public final Object n(int i10) {
        Object[] objArr = this.f49735a;
        Object obj = objArr[i10];
        int i11 = this.f49737c;
        if (i10 != i11 - 1) {
            int i12 = i10 + 1;
            System.arraycopy(objArr, i12, objArr, i10, i11 - i12);
        }
        int i13 = this.f49737c - 1;
        this.f49737c = i13;
        objArr[i13] = null;
        return obj;
    }

    public final void o(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f49737c;
            if (i11 < i12) {
                Object[] objArr = this.f49735a;
                System.arraycopy(objArr, i11, objArr, i10, i12 - i11);
            }
            int i13 = this.f49737c;
            int i14 = i13 - (i11 - i10);
            int i15 = i13 - 1;
            if (i14 <= i15) {
                int i16 = i14;
                while (true) {
                    this.f49735a[i16] = null;
                    if (i16 == i15) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f49737c = i14;
        }
    }

    public final void p(int i10) {
        Object[] objArr = this.f49735a;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i10, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f49735a = objArr2;
    }
}
