package Zk;

import Rh.C;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes4.dex */
public final class l extends AbstractList implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public int f19406a;

    /* renamed from: b, reason: collision with root package name */
    public Object f19407b;

    public static /* synthetic */ void f(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int i10 = this.f19406a;
        if (i10 == 0) {
            this.f19407b = obj;
        } else if (i10 == 1) {
            this.f19407b = new Object[]{this.f19407b, obj};
        } else {
            Object[] objArr = (Object[]) this.f19407b;
            int length = objArr.length;
            if (i10 >= length) {
                int A9 = C.A(length, 3, 2, 1);
                int i11 = i10 + 1;
                if (A9 < i11) {
                    A9 = i11;
                }
                Object[] objArr2 = new Object[A9];
                this.f19407b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f19406a] = obj;
        }
        this.f19406a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f19407b = null;
        this.f19406a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f19406a)) {
            return i11 == 1 ? this.f19407b : ((Object[]) this.f19407b)[i10];
        }
        StringBuilder l10 = j0.f.l(i10, "Index: ", ", Size: ");
        l10.append(this.f19406a);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        int i10 = this.f19406a;
        if (i10 == 0) {
            return j.f19401a;
        }
        if (i10 == 1) {
            return new k(this);
        }
        Iterator it = super.iterator();
        if (it != null) {
            return it;
        }
        f(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        int i11;
        Object obj;
        if (i10 < 0 || i10 >= (i11 = this.f19406a)) {
            StringBuilder l10 = j0.f.l(i10, "Index: ", ", Size: ");
            l10.append(this.f19406a);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        if (i11 == 1) {
            obj = this.f19407b;
            this.f19407b = null;
        } else {
            Object[] objArr = (Object[]) this.f19407b;
            Object obj2 = objArr[i10];
            if (i11 == 2) {
                this.f19407b = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f19406a - 1] = null;
            }
            obj = obj2;
        }
        this.f19406a--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f19406a)) {
            StringBuilder l10 = j0.f.l(i10, "Index: ", ", Size: ");
            l10.append(this.f19406a);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        if (i11 == 1) {
            Object obj2 = this.f19407b;
            this.f19407b = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f19407b;
        Object obj3 = objArr[i10];
        objArr[i10] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19406a;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        int i10 = this.f19406a;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f19407b, 0, i10, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            f(4);
            throw null;
        }
        int length = objArr.length;
        int i10 = this.f19406a;
        if (i10 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f19407b;
                return objArr2;
            }
            objArr[0] = this.f19407b;
        } else {
            if (length < i10) {
                Object[] copyOf = Arrays.copyOf((Object[]) this.f19407b, i10, objArr.getClass());
                if (copyOf != null) {
                    return copyOf;
                }
                f(6);
                throw null;
            }
            if (i10 != 0) {
                System.arraycopy(this.f19407b, 0, objArr, 0, i10);
            }
        }
        int i11 = this.f19406a;
        if (length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f19406a)) {
            if (i11 == 0) {
                this.f19407b = obj;
            } else if (i11 == 1 && i10 == 0) {
                this.f19407b = new Object[]{obj, this.f19407b};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.f19407b;
                } else {
                    Object[] objArr2 = (Object[]) this.f19407b;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f19406a - i10);
                }
                objArr[i10] = obj;
                this.f19407b = objArr;
            }
            this.f19406a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "Index: ", ", Size: ");
        l10.append(this.f19406a);
        throw new IndexOutOfBoundsException(l10.toString());
    }
}
