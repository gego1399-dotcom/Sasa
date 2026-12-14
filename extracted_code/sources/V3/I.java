package V3;

import A.C0040i;
import Rj.InterfaceC0848d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* loaded from: classes3.dex */
public final class I extends F {

    /* renamed from: g, reason: collision with root package name */
    public final Z f16594g;

    /* renamed from: h, reason: collision with root package name */
    public final String f16595h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f16596i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f16597j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Z provider, String startDestination) {
        super(provider.b(com.bumptech.glide.d.A(K.class)), -1, (String) null);
        Intrinsics.d(provider, "provider");
        Intrinsics.d(startDestination, "startDestination");
        this.f16597j = new ArrayList();
        this.f16594g = provider;
        this.f16595h = startDestination;
    }

    @Override // V3.F
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final H a() {
        H h6 = (H) super.a();
        ArrayList nodes = this.f16597j;
        Intrinsics.d(nodes, "nodes");
        Iterator it = nodes.iterator();
        while (it.hasNext()) {
            E e10 = (E) it.next();
            if (e10 != null) {
                y.V v10 = h6.f16591j;
                int i10 = e10.f16579f;
                String str = e10.f16580g;
                if (i10 == 0 && str == null) {
                    throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                }
                String str2 = h6.f16580g;
                if (str2 != null && Intrinsics.areEqual(str, str2)) {
                    throw new IllegalArgumentException(("Destination " + e10 + " cannot have the same route as graph " + h6).toString());
                }
                if (i10 == h6.f16579f) {
                    throw new IllegalArgumentException(("Destination " + e10 + " cannot have the same id as graph " + h6).toString());
                }
                E e11 = (E) v10.c(i10);
                if (e11 == e10) {
                    continue;
                } else {
                    if (e10.f16575b != null) {
                        throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                    }
                    if (e11 != null) {
                        e11.f16575b = null;
                    }
                    e10.f16575b = h6;
                    v10.e(e10.f16579f, e10);
                }
            }
        }
        Object obj = this.f16596i;
        String str3 = this.f16595h;
        if (str3 == null && obj == null) {
            if (this.f16582a != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        if (str3 != null) {
            Intrinsics.checkNotNull(str3);
            h6.y(str3);
            return h6;
        }
        if (obj == null) {
            if (h6.f16579f == 0) {
                throw new IllegalArgumentException(("Start destination 0 cannot use the same id as the graph " + h6).toString());
            }
            if (h6.m != null) {
                h6.y(null);
            }
            h6.f16592k = 0;
            h6.f16593l = null;
            return h6;
        }
        Intrinsics.checkNotNull(obj);
        KSerializer i11 = r0.m.i(kotlin.jvm.internal.w.f50902a.b(obj.getClass()));
        C0040i c0040i = new C0040i(1, obj);
        int c2 = X3.d.c(i11);
        E t9 = h6.t(c2, h6, false, null);
        if (t9 != null) {
            h6.y((String) c0040i.invoke(t9));
            h6.f16592k = c2;
            return h6;
        }
        throw new IllegalStateException(("Cannot find startDestination " + i11.getDescriptor().h() + " from NavGraph. Ensure the starting NavDestination was added with route from KClass.").toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Z provider, Object startDestination, Map typeMap) {
        super(provider.b(com.bumptech.glide.d.A(K.class)), (InterfaceC0848d) null, typeMap);
        Intrinsics.d(provider, "provider");
        Intrinsics.d(startDestination, "startDestination");
        Intrinsics.d(typeMap, "typeMap");
        this.f16597j = new ArrayList();
        this.f16594g = provider;
        this.f16596i = startDestination;
    }
}
