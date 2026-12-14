package xj;

import i2.AbstractC3656c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5219c extends AbstractC3656c implements Iterator, Lj.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f57664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5219c(C5222f map, int i10) {
        super(map);
        this.f57664e = i10;
        switch (i10) {
            case 1:
                super(map);
                break;
            default:
                Intrinsics.d(map, "map");
                break;
        }
    }

    public void d(StringBuilder sb2) {
        int i10 = this.f46659a;
        C5222f c5222f = (C5222f) this.f46662d;
        if (i10 >= c5222f.f57673f) {
            throw new NoSuchElementException();
        }
        this.f46659a = i10 + 1;
        this.f46660b = i10;
        Object obj = c5222f.f57668a[i10];
        if (obj == c5222f) {
            sb2.append("(this Map)");
        } else {
            sb2.append(obj);
        }
        sb2.append('=');
        Object[] objArr = c5222f.f57669b;
        Intrinsics.checkNotNull(objArr);
        Object obj2 = objArr[this.f46660b];
        if (obj2 == c5222f) {
            sb2.append("(this Map)");
        } else {
            sb2.append(obj2);
        }
        c();
    }

    public int e() {
        int i10 = this.f46659a;
        C5222f c5222f = (C5222f) this.f46662d;
        if (i10 >= c5222f.f57673f) {
            throw new NoSuchElementException();
        }
        this.f46659a = i10 + 1;
        this.f46660b = i10;
        Object obj = c5222f.f57668a[i10];
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object[] objArr = c5222f.f57669b;
        Intrinsics.checkNotNull(objArr);
        Object obj2 = objArr[this.f46660b];
        int hashCode2 = hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        c();
        return hashCode2;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f57664e) {
            case 0:
                b();
                int i10 = this.f46659a;
                C5222f c5222f = (C5222f) this.f46662d;
                if (i10 >= c5222f.f57673f) {
                    throw new NoSuchElementException();
                }
                this.f46659a = i10 + 1;
                this.f46660b = i10;
                C5220d c5220d = new C5220d(c5222f, i10);
                c();
                return c5220d;
            default:
                b();
                int i11 = this.f46659a;
                C5222f c5222f2 = (C5222f) this.f46662d;
                if (i11 >= c5222f2.f57673f) {
                    throw new NoSuchElementException();
                }
                this.f46659a = i11 + 1;
                this.f46660b = i11;
                Object[] objArr = c5222f2.f57669b;
                Intrinsics.checkNotNull(objArr);
                Object obj = objArr[this.f46660b];
                c();
                return obj;
        }
    }
}
