package androidx.fragment.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class n0 extends androidx.lifecycle.f0 {

    /* renamed from: E, reason: collision with root package name */
    public static final m0 f21576E = new m0();

    /* renamed from: B, reason: collision with root package name */
    public final boolean f21578B;

    /* renamed from: y, reason: collision with root package name */
    public final HashMap f21581y = new HashMap();

    /* renamed from: z, reason: collision with root package name */
    public final HashMap f21582z = new HashMap();

    /* renamed from: A, reason: collision with root package name */
    public final HashMap f21577A = new HashMap();

    /* renamed from: C, reason: collision with root package name */
    public boolean f21579C = false;

    /* renamed from: D, reason: collision with root package name */
    public boolean f21580D = false;

    public n0(boolean z5) {
        this.f21578B = z5;
    }

    public final void a(I i10) {
        if (this.f21580D) {
            k0.L(2);
            return;
        }
        String str = i10.mWho;
        HashMap hashMap = this.f21581y;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(i10.mWho, i10);
        if (k0.L(2)) {
            i10.toString();
        }
    }

    public final void b(String str, boolean z5) {
        k0.L(3);
        c(str, z5);
    }

    public final void c(String str, boolean z5) {
        HashMap hashMap = this.f21582z;
        n0 n0Var = (n0) hashMap.get(str);
        if (n0Var != null) {
            if (z5) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(n0Var.f21582z.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    n0Var.b((String) it.next(), true);
                }
            }
            n0Var.onCleared();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f21577A;
        androidx.lifecycle.m0 m0Var = (androidx.lifecycle.m0) hashMap2.get(str);
        if (m0Var != null) {
            m0Var.a();
            hashMap2.remove(str);
        }
    }

    public final void d(I i10) {
        if (this.f21580D) {
            k0.L(2);
        } else {
            if (this.f21581y.remove(i10.mWho) == null || !k0.L(2)) {
                return;
            }
            i10.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            n0 n0Var = (n0) obj;
            if (this.f21581y.equals(n0Var.f21581y) && this.f21582z.equals(n0Var.f21582z) && this.f21577A.equals(n0Var.f21577A)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f21577A.hashCode() + ((this.f21582z.hashCode() + (this.f21581y.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.f0
    public final void onCleared() {
        if (k0.L(3)) {
            toString();
        }
        this.f21579C = true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f21581y.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f21582z.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f21577A.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
