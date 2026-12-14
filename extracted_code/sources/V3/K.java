package V3;

import a.AbstractC1046a;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@X("navigation")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LV3/K;", "LV3/Y;", "LV3/H;", "navigation-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public class K extends Y {

    /* renamed from: c, reason: collision with root package name */
    public final Z f16599c;

    public K(Z navigatorProvider) {
        Intrinsics.d(navigatorProvider, "navigatorProvider");
        this.f16599c = navigatorProvider;
    }

    @Override // V3.Y
    public final void d(List list, O o3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0983m c0983m = (C0983m) it.next();
            E e10 = c0983m.f16670b;
            Intrinsics.b(e10, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            H h6 = (H) e10;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f50892a = c0983m.a();
            int i10 = h6.f16592k;
            String str = h6.m;
            if (i10 == 0 && str == null) {
                StringBuilder sb2 = new StringBuilder("no start destination defined via app:startDestination for ");
                int i11 = h6.f16579f;
                sb2.append(i11 != 0 ? String.valueOf(i11) : "the root navigation");
                throw new IllegalStateException(sb2.toString().toString());
            }
            E s6 = str != null ? h6.s(str, false) : (E) h6.f16591j.c(i10);
            if (s6 == null) {
                if (h6.f16593l == null) {
                    String str2 = h6.m;
                    if (str2 == null) {
                        str2 = String.valueOf(h6.f16592k);
                    }
                    h6.f16593l = str2;
                }
                String str3 = h6.f16593l;
                Intrinsics.checkNotNull(str3);
                throw new IllegalArgumentException(A.B.m("navigation destination ", str3, " is not a direct child of this NavGraph"));
            }
            LinkedHashMap linkedHashMap = s6.f16578e;
            if (str != null) {
                if (!Intrinsics.areEqual(str, s6.f16580g)) {
                    C r5 = s6.r(str);
                    Bundle bundle = r5 != null ? r5.f16567b : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putAll(bundle);
                        Bundle bundle3 = (Bundle) objectRef.f50892a;
                        if (bundle3 != null) {
                            bundle2.putAll(bundle3);
                        }
                        objectRef.f50892a = bundle2;
                    }
                }
                if (kotlin.collections.y.y(linkedHashMap).isEmpty()) {
                    continue;
                } else {
                    ArrayList L10 = AbstractC1046a.L(kotlin.collections.y.y(linkedHashMap), new J(objectRef));
                    if (!L10.isEmpty()) {
                        throw new IllegalArgumentException(("Cannot navigate to startDestination " + s6 + ". Missing required arguments [" + L10 + ']').toString());
                    }
                }
            }
            Y b7 = this.f16599c.b(s6.f16574a);
            C0985o b8 = b();
            Bundle f6 = s6.f((Bundle) objectRef.f50892a);
            AbstractC0990u abstractC0990u = b8.f16689h;
            b7.d(kotlin.collections.o.h(V2.f.j(abstractC0990u.f16712a, s6, f6, abstractC0990u.g(), abstractC0990u.f16725p)), o3);
        }
    }

    @Override // V3.Y
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public H a() {
        return new H(this);
    }
}
