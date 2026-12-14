package Q1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12705a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f12706b;

    /* renamed from: c, reason: collision with root package name */
    public int f12707c;

    public e(int i10) {
        this.f12705a = 0;
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f12706b = new Object[i10];
    }

    @Override // Q1.d
    public boolean a(Object instance) {
        Object[] objArr;
        boolean z5;
        Intrinsics.d(instance, "instance");
        int i10 = this.f12707c;
        int i11 = 0;
        while (true) {
            objArr = this.f12706b;
            if (i11 >= i10) {
                z5 = false;
                break;
            }
            if (objArr[i11] == instance) {
                z5 = true;
                break;
            }
            i11++;
        }
        if (z5) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i12 = this.f12707c;
        if (i12 >= objArr.length) {
            return false;
        }
        objArr[i12] = instance;
        this.f12707c = i12 + 1;
        return true;
    }

    @Override // Q1.d
    public Object b() {
        switch (this.f12705a) {
            case 0:
                int i10 = this.f12707c;
                if (i10 <= 0) {
                    return null;
                }
                int i11 = i10 - 1;
                Object[] objArr = this.f12706b;
                Object obj = objArr[i11];
                Intrinsics.b(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i11] = null;
                this.f12707c--;
                return obj;
            default:
                int i12 = this.f12707c;
                if (i12 <= 0) {
                    return null;
                }
                int i13 = i12 - 1;
                Object[] objArr2 = this.f12706b;
                Object obj2 = objArr2[i13];
                objArr2[i13] = null;
                this.f12707c = i12 - 1;
                return obj2;
        }
    }

    public void c(x1.c cVar) {
        int i10 = this.f12707c;
        Object[] objArr = this.f12706b;
        if (i10 < objArr.length) {
            objArr[i10] = cVar;
            this.f12707c = i10 + 1;
        }
    }

    public e() {
        this.f12705a = 1;
        this.f12706b = new Object[256];
    }
}
