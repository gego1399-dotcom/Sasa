package f9;

import androidx.lifecycle.g0;
import b9.C1483C;
import b9.EnumC1484D;
import dl.E0;
import dl.J;
import gl.a0;
import gl.l0;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* renamed from: f9.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3285e extends X8.a {

    /* renamed from: A, reason: collision with root package name */
    public final T8.b f44637A;

    /* renamed from: B, reason: collision with root package name */
    public final l0 f44638B;

    /* renamed from: C, reason: collision with root package name */
    public E0 f44639C;

    /* renamed from: y, reason: collision with root package name */
    public final T8.a f44640y;

    /* renamed from: z, reason: collision with root package name */
    public final U8.b f44641z;

    public C3285e(T8.a aVar, U8.b bVar, T8.b bVar2) {
        this.f44640y = aVar;
        this.f44641z = bVar;
        this.f44637A = bVar2;
        this.f44638B = a0.c(a((String) aVar.f15670b.f45566a.getValue(), (List) aVar.f15674f.f45566a.getValue()));
        Continuation continuation = null;
        J.x(g0.e(this), null, null, new C3284d(this, continuation, 0), 3);
        J.x(g0.e(this), null, null, new C3284d(this, continuation, 1), 3);
    }

    public static Z8.c a(String str, List list) {
        Object obj;
        Object obj2;
        Object obj3;
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((C1483C) obj2).f22885b == EnumC1484D.f22889c) {
                break;
            }
        }
        C1483C c1483c = (C1483C) obj2;
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it2.next();
            if (((C1483C) obj3).f22885b == EnumC1484D.f22887a) {
                break;
            }
        }
        C1483C c1483c2 = (C1483C) obj3;
        Iterator it3 = list2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (((C1483C) next).f22885b == EnumC1484D.f22888b) {
                obj = next;
                break;
            }
        }
        return new Z8.c(str, c1483c, c1483c2, (C1483C) obj, false);
    }
}
