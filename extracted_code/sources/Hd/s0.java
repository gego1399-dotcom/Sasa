package hd;

/* loaded from: classes.dex */
public final class s0 extends S {

    /* renamed from: i, reason: collision with root package name */
    public static final Object[] f46330i;

    /* renamed from: j, reason: collision with root package name */
    public static final s0 f46331j;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object[] f46332d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f46333e;

    /* renamed from: f, reason: collision with root package name */
    public final transient Object[] f46334f;

    /* renamed from: g, reason: collision with root package name */
    public final transient int f46335g;

    /* renamed from: h, reason: collision with root package name */
    public final transient int f46336h;

    static {
        Object[] objArr = new Object[0];
        f46330i = objArr;
        f46331j = new s0(0, 0, 0, objArr, objArr);
    }

    public s0(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        this.f46332d = objArr;
        this.f46333e = i10;
        this.f46334f = objArr2;
        this.f46335g = i11;
        this.f46336h = i12;
    }

    @Override // hd.S
    public final J D() {
        return J.y(this.f46336h, this.f46332d);
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f46334f;
            if (objArr.length != 0) {
                int x02 = za.f.x0(obj);
                while (true) {
                    int i10 = x02 & this.f46335g;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    x02 = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // hd.S, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f46333e;
    }

    @Override // hd.C
    public final int n(int i10, Object[] objArr) {
        Object[] objArr2 = this.f46332d;
        int i11 = this.f46336h;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // hd.C
    public final Object[] r() {
        return this.f46332d;
    }

    @Override // hd.C
    public final int s() {
        return this.f46336h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f46336h;
    }

    @Override // hd.C
    public final int t() {
        return 0;
    }

    @Override // hd.C
    public final boolean w() {
        return false;
    }

    @Override // hd.S, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // hd.C
    /* renamed from: x */
    public final cc.i iterator() {
        return f().listIterator(0);
    }
}
