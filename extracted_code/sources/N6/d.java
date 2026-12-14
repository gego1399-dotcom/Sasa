package N6;

import E6.A;
import E6.E;
import F6.f;
import P6.h;
import Y6.g;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.p;

/* loaded from: classes3.dex */
public final class d implements E, A {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f10567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10568b;

    public d(Drawable drawable, int i10) {
        this.f10568b = i10;
        g.c(drawable, "Argument must not be null");
        this.f10567a = drawable;
    }

    private final void d() {
    }

    @Override // E6.A
    public void a() {
        switch (this.f10568b) {
            case 1:
                ((h) ((P6.c) this.f10567a).f12361a.f12360b).f12392l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f10567a;
                if (!(drawable instanceof BitmapDrawable)) {
                    if (drawable instanceof P6.c) {
                        ((h) ((P6.c) drawable).f12361a.f12360b).f12392l.prepareToDraw();
                        break;
                    }
                } else {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                    break;
                }
                break;
        }
    }

    @Override // E6.E
    public final void b() {
        f fVar;
        f fVar2;
        f fVar3;
        switch (this.f10568b) {
            case 0:
                break;
            default:
                P6.c cVar = (P6.c) this.f10567a;
                cVar.stop();
                cVar.f12364d = true;
                h hVar = (h) cVar.f12361a.f12360b;
                p pVar = hVar.f12384d;
                hVar.f12383c.clear();
                Bitmap bitmap = hVar.f12392l;
                if (bitmap != null) {
                    hVar.f12385e.d(bitmap);
                    hVar.f12392l = null;
                }
                hVar.f12386f = false;
                P6.e eVar = hVar.f12389i;
                if (eVar != null) {
                    pVar.i(eVar);
                    hVar.f12389i = null;
                }
                P6.e eVar2 = hVar.f12391k;
                if (eVar2 != null) {
                    pVar.i(eVar2);
                    hVar.f12391k = null;
                }
                P6.e eVar3 = hVar.m;
                if (eVar3 != null) {
                    pVar.i(eVar3);
                    hVar.m = null;
                }
                B6.d dVar = hVar.f12381a;
                io.sentry.internal.debugmeta.b bVar = dVar.f1648c;
                dVar.f1657l = null;
                byte[] bArr = dVar.f1654i;
                if (bArr != null && (fVar3 = (f) bVar.f49153c) != null) {
                    fVar3.s(bArr);
                }
                int[] iArr = dVar.f1655j;
                if (iArr != null && (fVar2 = (f) bVar.f49153c) != null) {
                    fVar2.s(iArr);
                }
                Bitmap bitmap2 = dVar.m;
                if (bitmap2 != null) {
                    ((F6.a) bVar.f49152b).d(bitmap2);
                }
                dVar.m = null;
                dVar.f1649d = null;
                dVar.f1662s = null;
                byte[] bArr2 = dVar.f1650e;
                if (bArr2 != null && (fVar = (f) bVar.f49153c) != null) {
                    fVar.s(bArr2);
                }
                hVar.f12390j = true;
                break;
        }
    }

    @Override // E6.E
    public final Class c() {
        switch (this.f10568b) {
            case 0:
                return this.f10567a.getClass();
            default:
                return P6.c.class;
        }
    }

    @Override // E6.E
    public final Object get() {
        Drawable drawable = this.f10567a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // E6.E
    public final int getSize() {
        switch (this.f10568b) {
            case 0:
                Drawable drawable = this.f10567a;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                h hVar = (h) ((P6.c) this.f10567a).f12361a.f12360b;
                B6.d dVar = hVar.f12381a;
                return (dVar.f1655j.length * 4) + dVar.f1649d.limit() + dVar.f1654i.length + hVar.n;
        }
    }
}
