package i;

import Rh.C;
import al.C1208a;
import al.m;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3621h {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f46500a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f46501b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f46502c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f46503d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f46504e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f46505f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f46506g = new Bundle();

    public final boolean a(int i10, int i11, Intent intent) {
        String str = (String) this.f46500a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        C3617d c3617d = (C3617d) this.f46504e.get(str);
        if ((c3617d != null ? c3617d.f46490a : null) != null) {
            ArrayList arrayList = this.f46503d;
            if (arrayList.contains(str)) {
                c3617d.f46490a.a(c3617d.f46491b.parseResult(i11, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f46505f.remove(str);
        this.f46506g.putParcelable(str, new ActivityResult(i11, intent));
        return true;
    }

    public abstract void b(int i10, j.b bVar, Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [i.c] */
    public final C3619f c(final String key, InterfaceC1349x interfaceC1349x, final j.b contract, final InterfaceC3614a callback) {
        Intrinsics.d(key, "key");
        Intrinsics.d(contract, "contract");
        Intrinsics.d(callback, "callback");
        r lifecycle = interfaceC1349x.getLifecycle();
        if (lifecycle.b().compareTo(EnumC1343q.f21743d) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + interfaceC1349x + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        e(key);
        LinkedHashMap linkedHashMap = this.f46502c;
        C3618e c3618e = (C3618e) linkedHashMap.get(key);
        C3618e c3618e2 = c3618e;
        if (c3618e == null) {
            c3618e2 = new C3618e(lifecycle);
        }
        c3618e2.a(new InterfaceC1347v() { // from class: i.c
            @Override // androidx.lifecycle.InterfaceC1347v
            public final void a(InterfaceC1349x interfaceC1349x2, EnumC1342p enumC1342p) {
                AbstractC3621h abstractC3621h = AbstractC3621h.this;
                LinkedHashMap linkedHashMap2 = abstractC3621h.f46504e;
                EnumC1342p enumC1342p2 = EnumC1342p.ON_START;
                String str = key;
                if (enumC1342p2 != enumC1342p) {
                    if (EnumC1342p.ON_STOP == enumC1342p) {
                        linkedHashMap2.remove(str);
                        return;
                    } else {
                        if (EnumC1342p.ON_DESTROY == enumC1342p) {
                            abstractC3621h.f(str);
                            return;
                        }
                        return;
                    }
                }
                Bundle bundle = abstractC3621h.f46506g;
                LinkedHashMap linkedHashMap3 = abstractC3621h.f46505f;
                j.b bVar = contract;
                InterfaceC3614a interfaceC3614a = callback;
                linkedHashMap2.put(str, new C3617d(bVar, interfaceC3614a));
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    interfaceC3614a.a(obj);
                }
                ActivityResult activityResult = (ActivityResult) za.f.b0(bundle, str, ActivityResult.class);
                if (activityResult != null) {
                    bundle.remove(str);
                    interfaceC3614a.a(bVar.parseResult(activityResult.f20206a, activityResult.f20207b));
                }
            }
        });
        linkedHashMap.put(key, c3618e2);
        return new C3619f(this, key, contract);
    }

    public final C3620g d(String key, j.b bVar, InterfaceC3614a interfaceC3614a) {
        Intrinsics.d(key, "key");
        e(key);
        this.f46504e.put(key, new C3617d(bVar, interfaceC3614a));
        LinkedHashMap linkedHashMap = this.f46505f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            interfaceC3614a.a(obj);
        }
        Bundle bundle = this.f46506g;
        ActivityResult activityResult = (ActivityResult) za.f.b0(bundle, key, ActivityResult.class);
        if (activityResult != null) {
            bundle.remove(key);
            interfaceC3614a.a(bVar.parseResult(activityResult.f20206a, activityResult.f20207b));
        }
        return new C3620g(this, key, bVar);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.f46501b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = ((C1208a) m.j2(new com.deliveryhero.perseus.di.a(19))).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            Integer valueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f46500a;
            if (!linkedHashMap2.containsKey(valueOf)) {
                int intValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue), str);
                linkedHashMap.put(str, Integer.valueOf(intValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void f(String key) {
        Integer num;
        Intrinsics.d(key, "key");
        if (!this.f46503d.contains(key) && (num = (Integer) this.f46501b.remove(key)) != null) {
            this.f46500a.remove(num);
        }
        this.f46504e.remove(key);
        LinkedHashMap linkedHashMap = this.f46505f;
        if (linkedHashMap.containsKey(key)) {
            StringBuilder v10 = C.v("Dropping pending result for request ", key, ": ");
            v10.append(linkedHashMap.get(key));
            Log.w("ActivityResultRegistry", v10.toString());
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f46506g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((ActivityResult) za.f.b0(bundle, key, ActivityResult.class)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f46502c;
        C3618e c3618e = (C3618e) linkedHashMap2.get(key);
        if (c3618e != null) {
            c3618e.b();
            linkedHashMap2.remove(key);
        }
    }
}
