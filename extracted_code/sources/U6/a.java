package U6;

import C6.i;
import E6.l;
import L6.AbstractC0578d;
import L6.r;
import Y6.m;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public int f16108a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16115h;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16119l;
    public boolean m;
    public boolean n;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16121p;

    /* renamed from: b, reason: collision with root package name */
    public l f16109b = l.f4068d;

    /* renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.f f16110c = com.bumptech.glide.f.f25504c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16111d = true;

    /* renamed from: e, reason: collision with root package name */
    public int f16112e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f16113f = -1;

    /* renamed from: g, reason: collision with root package name */
    public C6.f f16114g = X6.a.f18308b;

    /* renamed from: i, reason: collision with root package name */
    public i f16116i = new i();

    /* renamed from: j, reason: collision with root package name */
    public Y6.d f16117j = new Y6.d(0);

    /* renamed from: k, reason: collision with root package name */
    public Class f16118k = Object.class;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16120o = true;

    public static boolean f(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public a a(a aVar) {
        if (this.m) {
            return clone().a(aVar);
        }
        int i10 = aVar.f16108a;
        if (f(aVar.f16108a, 1048576)) {
            this.f16121p = aVar.f16121p;
        }
        if (f(aVar.f16108a, 4)) {
            this.f16109b = aVar.f16109b;
        }
        if (f(aVar.f16108a, 8)) {
            this.f16110c = aVar.f16110c;
        }
        if (f(aVar.f16108a, 16)) {
            this.f16108a &= -33;
        }
        if (f(aVar.f16108a, 32)) {
            this.f16108a &= -17;
        }
        if (f(aVar.f16108a, 64)) {
            this.f16108a &= -129;
        }
        if (f(aVar.f16108a, 128)) {
            this.f16108a &= -65;
        }
        if (f(aVar.f16108a, 256)) {
            this.f16111d = aVar.f16111d;
        }
        if (f(aVar.f16108a, 512)) {
            this.f16113f = aVar.f16113f;
            this.f16112e = aVar.f16112e;
        }
        if (f(aVar.f16108a, 1024)) {
            this.f16114g = aVar.f16114g;
        }
        if (f(aVar.f16108a, 4096)) {
            this.f16118k = aVar.f16118k;
        }
        if (f(aVar.f16108a, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE)) {
            this.f16108a &= -16385;
        }
        if (f(aVar.f16108a, 16384)) {
            this.f16108a &= -8193;
        }
        if (f(aVar.f16108a, 131072)) {
            this.f16115h = aVar.f16115h;
        }
        if (f(aVar.f16108a, 2048)) {
            this.f16117j.putAll(aVar.f16117j);
            this.f16120o = aVar.f16120o;
        }
        if (f(aVar.f16108a, 524288)) {
            this.n = aVar.n;
        }
        this.f16108a |= aVar.f16108a;
        this.f16116i.f2631b.g(aVar.f16116i.f2631b);
        k();
        return this;
    }

    @Override // 
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            i iVar = new i();
            aVar.f16116i = iVar;
            iVar.f2631b.g(this.f16116i.f2631b);
            Y6.d dVar = new Y6.d(0);
            aVar.f16117j = dVar;
            dVar.putAll(this.f16117j);
            aVar.f16119l = false;
            aVar.m = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final a c(Class cls) {
        if (this.m) {
            return clone().c(cls);
        }
        Y6.g.b(cls);
        this.f16118k = cls;
        this.f16108a |= 4096;
        k();
        return this;
    }

    public final a d(l lVar) {
        if (this.m) {
            return clone().d(lVar);
        }
        Y6.g.b(lVar);
        this.f16109b = lVar;
        this.f16108a |= 4;
        k();
        return this;
    }

    public final boolean e(a aVar) {
        aVar.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && m.b(null, null) && m.b(null, null) && m.b(null, null) && this.f16111d == aVar.f16111d && this.f16112e == aVar.f16112e && this.f16113f == aVar.f16113f && this.f16115h == aVar.f16115h && this.n == aVar.n && this.f16109b.equals(aVar.f16109b) && this.f16110c == aVar.f16110c && this.f16116i.equals(aVar.f16116i) && this.f16117j.equals(aVar.f16117j) && this.f16118k.equals(aVar.f16118k) && m.b(this.f16114g, aVar.f16114g) && m.b(null, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return e((a) obj);
        }
        return false;
    }

    public final a g(boolean z5) {
        if (this.m) {
            return clone().g(z5);
        }
        this.n = z5;
        this.f16108a |= 524288;
        k();
        return this;
    }

    public final a h(L6.m mVar, AbstractC0578d abstractC0578d) {
        if (this.m) {
            return clone().h(mVar, abstractC0578d);
        }
        C6.h hVar = L6.m.f9761g;
        Y6.g.b(mVar);
        l(hVar, mVar);
        return o(abstractC0578d, false);
    }

    public int hashCode() {
        return m.h(m.h(m.h(m.h(m.h(m.h(m.h(m.i(m.i(m.i(m.i(m.g(this.f16113f, m.g(this.f16112e, m.i(m.h(m.g(0, m.h(m.g(0, m.h(m.g(0, m.j()), null)), null)), null), this.f16111d))), this.f16115h), true), false), this.n), this.f16109b), this.f16110c), this.f16116i), this.f16117j), this.f16118k), this.f16114g), null);
    }

    public final a i(int i10, int i11) {
        if (this.m) {
            return clone().i(i10, i11);
        }
        this.f16113f = i10;
        this.f16112e = i11;
        this.f16108a |= 512;
        k();
        return this;
    }

    public final a j() {
        if (this.m) {
            return clone().j();
        }
        com.bumptech.glide.f fVar = com.bumptech.glide.f.f25505d;
        Y6.g.b(fVar);
        this.f16110c = fVar;
        this.f16108a |= 8;
        k();
        return this;
    }

    public final void k() {
        if (this.f16119l) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a l(C6.h hVar, L6.m mVar) {
        if (this.m) {
            return clone().l(hVar, mVar);
        }
        Y6.g.b(hVar);
        Y6.g.b(mVar);
        this.f16116i.f2631b.put(hVar, mVar);
        k();
        return this;
    }

    public final a m(X6.b bVar) {
        if (this.m) {
            return clone().m(bVar);
        }
        Y6.g.b(bVar);
        this.f16114g = bVar;
        this.f16108a |= 1024;
        k();
        return this;
    }

    public final a n() {
        if (this.m) {
            return clone().n();
        }
        this.f16111d = false;
        this.f16108a |= 256;
        k();
        return this;
    }

    public final a o(C6.m mVar, boolean z5) {
        if (this.m) {
            return clone().o(mVar, z5);
        }
        r rVar = new r(mVar, z5);
        p(Bitmap.class, mVar, z5);
        p(Drawable.class, rVar, z5);
        p(BitmapDrawable.class, rVar, z5);
        p(P6.c.class, new P6.d(mVar), z5);
        k();
        return this;
    }

    public final a p(Class cls, C6.m mVar, boolean z5) {
        if (this.m) {
            return clone().p(cls, mVar, z5);
        }
        Y6.g.b(cls);
        Y6.g.b(mVar);
        this.f16117j.put(cls, mVar);
        int i10 = this.f16108a;
        this.f16108a = 67584 | i10;
        this.f16120o = false;
        if (z5) {
            this.f16108a = i10 | 198656;
            this.f16115h = true;
        }
        k();
        return this;
    }

    public final a q() {
        if (this.m) {
            return clone().q();
        }
        this.f16121p = true;
        this.f16108a |= 1048576;
        k();
        return this;
    }
}
