package kotlin.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: kotlin.collections.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4075e extends AbstractC4076f implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50840a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f50841b;

    /* renamed from: c, reason: collision with root package name */
    public int f50842c;

    /* renamed from: d, reason: collision with root package name */
    public final List f50843d;

    public C4075e(ArrayList arrayList) {
        this.f50843d = arrayList;
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        switch (this.f50840a) {
        }
        return this.f50842c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.f50840a) {
            case 0:
                int i11 = this.f50842c;
                if (i10 < 0 || i10 >= i11) {
                    throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
                }
                return ((AbstractC4076f) this.f50843d).get(this.f50841b + i10);
            default:
                int i12 = this.f50842c;
                if (i10 < 0 || i10 >= i12) {
                    throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i12, ", size: "));
                }
                return ((ArrayList) this.f50843d).get(this.f50841b + i10);
        }
    }

    public void n(int i10, int i11) {
        o.d(i10, i11, ((ArrayList) this.f50843d).size());
        this.f50841b = i10;
        this.f50842c = i11 - i10;
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public List subList(int i10, int i11) {
        switch (this.f50840a) {
            case 0:
                o.d(i10, i11, this.f50842c);
                AbstractC4076f abstractC4076f = (AbstractC4076f) this.f50843d;
                int i12 = this.f50841b;
                return new C4075e(abstractC4076f, i10 + i12, i12 + i11);
            default:
                return super.subList(i10, i11);
        }
    }

    public C4075e(AbstractC4076f abstractC4076f, int i10, int i11) {
        this.f50843d = abstractC4076f;
        this.f50841b = i10;
        o.d(i10, i11, abstractC4076f.f());
        this.f50842c = i11 - i10;
    }
}
