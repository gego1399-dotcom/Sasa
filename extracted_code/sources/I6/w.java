package I6;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: e, reason: collision with root package name */
    public static final z f7567e = new z(10);

    /* renamed from: f, reason: collision with root package name */
    public static final A f7568f = new A(2);

    /* renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f7572d;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7569a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f7571c = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final z f7570b = f7567e;

    public w(com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.f7572d = iVar;
    }

    public final synchronized q a(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f7569a.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (this.f7571c.contains(vVar)) {
                    z5 = true;
                } else if (vVar.f7564a.isAssignableFrom(cls) && vVar.f7565b.isAssignableFrom(cls2)) {
                    this.f7571c.add(vVar);
                    arrayList.add(vVar.f7566c.R0(this));
                    this.f7571c.remove(vVar);
                }
            }
            if (arrayList.size() > 1) {
                z zVar = this.f7570b;
                com.google.android.gms.auth.api.signin.internal.i iVar = this.f7572d;
                zVar.getClass();
                return new C0509b(2, arrayList, iVar);
            }
            if (arrayList.size() == 1) {
                return (q) arrayList.get(0);
            }
            if (z5) {
                return f7568f;
            }
            throw new com.bumptech.glide.i("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th2) {
            this.f7571c.clear();
            throw th2;
        }
    }

    public final synchronized ArrayList b(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f7569a.iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (!this.f7571c.contains(vVar) && vVar.f7564a.isAssignableFrom(cls)) {
                    this.f7571c.add(vVar);
                    arrayList.add(vVar.f7566c.R0(this));
                    this.f7571c.remove(vVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f7569a.iterator();
        while (it.hasNext()) {
            v vVar = (v) it.next();
            if (!arrayList.contains(vVar.f7565b) && vVar.f7564a.isAssignableFrom(cls)) {
                arrayList.add(vVar.f7565b);
            }
        }
        return arrayList;
    }
}
