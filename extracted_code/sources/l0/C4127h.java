package l0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4127h extends AbstractC4120a {

    /* renamed from: c, reason: collision with root package name */
    public final C4125f f51177c;

    /* renamed from: d, reason: collision with root package name */
    public int f51178d;

    /* renamed from: e, reason: collision with root package name */
    public j f51179e;

    /* renamed from: f, reason: collision with root package name */
    public int f51180f;

    public C4127h(C4125f c4125f, int i10) {
        super(i10, c4125f.f51174h);
        this.f51177c = c4125f;
        this.f51178d = c4125f.t();
        this.f51180f = -1;
        b();
    }

    public final void a() {
        if (this.f51178d != this.f51177c.t()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // l0.AbstractC4120a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i10 = this.f51157a;
        C4125f c4125f = this.f51177c;
        c4125f.add(i10, obj);
        this.f51157a++;
        this.f51158b = c4125f.f();
        this.f51178d = c4125f.t();
        this.f51180f = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        C4125f c4125f = this.f51177c;
        Object[] objArr = c4125f.f51172f;
        if (objArr == null) {
            this.f51179e = null;
            return;
        }
        int i10 = (c4125f.f51174h - 1) & (-32);
        int i11 = this.f51157a;
        if (i11 > i10) {
            i11 = i10;
        }
        int i12 = (c4125f.f51170d / 5) + 1;
        j jVar = this.f51179e;
        if (jVar == null) {
            this.f51179e = new j(objArr, i11, i10, i12);
            return;
        }
        Intrinsics.checkNotNull(jVar);
        jVar.f51157a = i11;
        jVar.f51158b = i10;
        jVar.f51183c = i12;
        if (jVar.f51184d.length < i12) {
            jVar.f51184d = new Object[i12];
        }
        jVar.f51184d[0] = objArr;
        ?? r6 = i11 == i10 ? 1 : 0;
        jVar.f51185e = r6;
        jVar.b(i11 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f51157a;
        this.f51180f = i10;
        j jVar = this.f51179e;
        C4125f c4125f = this.f51177c;
        if (jVar == null) {
            Object[] objArr = c4125f.f51173g;
            this.f51157a = i10 + 1;
            return objArr[i10];
        }
        if (jVar.hasNext()) {
            this.f51157a++;
            return jVar.next();
        }
        Object[] objArr2 = c4125f.f51173g;
        int i11 = this.f51157a;
        this.f51157a = i11 + 1;
        return objArr2[i11 - jVar.f51158b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f51157a;
        this.f51180f = i10 - 1;
        j jVar = this.f51179e;
        C4125f c4125f = this.f51177c;
        if (jVar == null) {
            Object[] objArr = c4125f.f51173g;
            int i11 = i10 - 1;
            this.f51157a = i11;
            return objArr[i11];
        }
        int i12 = jVar.f51158b;
        if (i10 <= i12) {
            this.f51157a = i10 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = c4125f.f51173g;
        int i13 = i10 - 1;
        this.f51157a = i13;
        return objArr2[i13 - i12];
    }

    @Override // l0.AbstractC4120a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i10 = this.f51180f;
        if (i10 == -1) {
            throw new IllegalStateException();
        }
        C4125f c4125f = this.f51177c;
        c4125f.n(i10);
        int i11 = this.f51180f;
        if (i11 < this.f51157a) {
            this.f51157a = i11;
        }
        this.f51158b = c4125f.f();
        this.f51178d = c4125f.t();
        this.f51180f = -1;
        b();
    }

    @Override // l0.AbstractC4120a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i10 = this.f51180f;
        if (i10 == -1) {
            throw new IllegalStateException();
        }
        C4125f c4125f = this.f51177c;
        c4125f.set(i10, obj);
        this.f51178d = c4125f.t();
        b();
    }
}
