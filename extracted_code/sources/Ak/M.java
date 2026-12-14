package Ak;

import com.google.android.gms.measurement.internal.zzbf;
import dc.s1;
import de.C2957h;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class M implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f879a;

    /* renamed from: b, reason: collision with root package name */
    public Object f880b;

    public /* synthetic */ M(int i10) {
        this.f879a = i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f879a) {
            case 0:
                return ((Iterator) this.f880b).hasNext();
            case 1:
                return ((Iterator) this.f880b).hasNext();
            case 2:
                return ((Iterator) this.f880b).hasNext();
            case 3:
                return ((Iterator) this.f880b).hasNext();
            case 4:
                return ((Iterator) this.f880b).hasNext();
            case 5:
                return ((Iterator) this.f880b).hasNext();
            case 6:
                return ((Iterator) this.f880b).hasNext();
            default:
                return ((Iterator) ((Yd.a) this.f880b).f18714b).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f879a) {
            case 0:
                return (String) ((Iterator) this.f880b).next();
            case 1:
                return ((Map.Entry) ((Iterator) this.f880b).next()).getKey();
            case 2:
                return (String) ((Iterator) this.f880b).next();
            case 3:
                return (String) ((Iterator) this.f880b).next();
            case 4:
                return new s1((String) ((Iterator) this.f880b).next());
            case 5:
                Map.Entry entry = (Map.Entry) ((Iterator) this.f880b).next();
                return new le.p((le.c) entry.getKey(), (le.r) entry.getValue());
            case 6:
                return (String) ((Iterator) this.f880b).next();
            default:
                Yd.a aVar = (Yd.a) this.f880b;
                le.p pVar = (le.p) ((Iterator) aVar.f18714b).next();
                Yd.f fVar = ((Yd.b) aVar.f18715c).f18717b;
                String str = pVar.f51415a.f51393a;
                C2957h c2957h = (C2957h) fVar.f656c;
                if (str == null) {
                    throw new NullPointerException("Can't pass null for argument 'pathString' in child()");
                }
                if (c2957h.isEmpty()) {
                    ge.l.d(str);
                } else {
                    ge.l.c(str);
                }
                return new Yd.b(new Yd.f((de.p) fVar.f655b, c2957h.n(new C2957h(str))), le.l.n(pVar.f51416b));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f879a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                ((Iterator) this.f880b).remove();
                return;
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                ((Iterator) this.f880b).remove();
                return;
            case 5:
                ((Iterator) this.f880b).remove();
                return;
            case 6:
                throw new UnsupportedOperationException("Remove not supported");
            default:
                throw new UnsupportedOperationException("remove called on immutable collection");
        }
    }

    public /* synthetic */ M(int i10, Object obj) {
        this.f879a = i10;
        this.f880b = obj;
    }

    public M(zzbf zzbfVar) {
        this.f879a = 6;
        this.f880b = zzbfVar.f30820a.keySet().iterator();
    }
}
