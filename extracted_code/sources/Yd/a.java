package Yd;

import Ak.M;
import com.google.android.recaptcha.internal.F6;
import com.google.android.recaptcha.internal.G6;
import gd.r;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class a implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18714b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18715c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f18713a = i10;
        this.f18715c = obj;
        this.f18714b = obj2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f18713a) {
            case 0:
                return new M(7, this);
            case 1:
                return new F6(((List) this.f18714b).iterator(), ((List) this.f18715c).iterator());
            default:
                r rVar = (r) this.f18715c;
                return rVar.f45307c.b(rVar, (String) this.f18714b);
        }
    }

    public String toString() {
        switch (this.f18713a) {
            case 2:
                D2.a aVar = new D2.a(", ", 9);
                StringBuilder sb2 = new StringBuilder();
                sb2.append('[');
                aVar.l(sb2, iterator());
                sb2.append(']');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public a(G6 g62, List list, List list2) {
        this.f18713a = 1;
        this.f18714b = list;
        this.f18715c = list2;
    }
}
