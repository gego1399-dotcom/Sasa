package F6;

import Y6.m;
import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class j implements h {

    /* renamed from: a, reason: collision with root package name */
    public final e f4987a;

    /* renamed from: b, reason: collision with root package name */
    public int f4988b;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap.Config f4989c;

    public j(e eVar) {
        this.f4987a = eVar;
    }

    @Override // F6.h
    public final void a() {
        this.f4987a.F2(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f4988b == jVar.f4988b && m.b(this.f4989c, jVar.f4989c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f4988b * 31;
        Bitmap.Config config = this.f4989c;
        return i10 + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return k.c(this.f4988b, this.f4989c);
    }
}
