package androidx.fragment.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21602a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f21603b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f21604c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public n0 f21605d;

    public final void a(I i10) {
        if (this.f21602a.contains(i10)) {
            throw new IllegalStateException("Fragment already added: " + i10);
        }
        synchronized (this.f21602a) {
            this.f21602a.add(i10);
        }
        i10.mAdded = true;
    }

    public final I b(String str) {
        r0 r0Var = (r0) this.f21603b.get(str);
        if (r0Var != null) {
            return r0Var.f21598c;
        }
        return null;
    }

    public final I c(String str) {
        I findFragmentByWho;
        for (r0 r0Var : this.f21603b.values()) {
            if (r0Var != null && (findFragmentByWho = r0Var.f21598c.findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (r0 r0Var : this.f21603b.values()) {
            if (r0Var != null) {
                arrayList.add(r0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (r0 r0Var : this.f21603b.values()) {
            if (r0Var != null) {
                arrayList.add(r0Var.f21598c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.f21602a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f21602a) {
            arrayList = new ArrayList(this.f21602a);
        }
        return arrayList;
    }

    public final void g(r0 r0Var) {
        I i10 = r0Var.f21598c;
        String str = i10.mWho;
        HashMap hashMap = this.f21603b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(i10.mWho, r0Var);
        if (i10.mRetainInstanceChangedWhileDetached) {
            if (i10.mRetainInstance) {
                this.f21605d.a(i10);
            } else {
                this.f21605d.d(i10);
            }
            i10.mRetainInstanceChangedWhileDetached = false;
        }
        if (k0.L(2)) {
            i10.toString();
        }
    }

    public final void h(r0 r0Var) {
        I i10 = r0Var.f21598c;
        if (i10.mRetainInstance) {
            this.f21605d.d(i10);
        }
        String str = i10.mWho;
        HashMap hashMap = this.f21603b;
        if (hashMap.get(str) == r0Var && ((r0) hashMap.put(i10.mWho, null)) != null && k0.L(2)) {
            i10.toString();
        }
    }

    public final Bundle i(Bundle bundle, String str) {
        HashMap hashMap = this.f21604c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }
}
