package m4;

import android.os.Bundle;
import androidx.lifecycle.C1338l;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import l.C4102i;
import o4.C4488a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final C4488a f51639a;

    /* renamed from: b, reason: collision with root package name */
    public C4102i f51640b;

    public d(C4488a c4488a) {
        this.f51639a = c4488a;
    }

    public final Bundle a(String key) {
        Intrinsics.d(key, "key");
        C4488a c4488a = this.f51639a;
        if (!c4488a.f53398g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = c4488a.f53397f;
        if (bundle == null) {
            return null;
        }
        Mj.a.s(bundle);
        Bundle B10 = Mj.a.t(bundle, key) ? Mj.a.B(bundle, key) : null;
        bundle.remove(key);
        Mj.a.s(bundle);
        if (Mj.a.G(bundle)) {
            c4488a.f53397f = null;
        }
        return B10;
    }

    public final c b() {
        c cVar;
        C4488a c4488a = this.f51639a;
        synchronized (c4488a.f53394c) {
            Iterator it = c4488a.f53395d.entrySet().iterator();
            do {
                cVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                c cVar2 = (c) entry.getValue();
                if (Intrinsics.areEqual(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    cVar = cVar2;
                }
            } while (cVar == null);
        }
        return cVar;
    }

    public final void c(String str, c provider) {
        Intrinsics.d(provider, "provider");
        C4488a c4488a = this.f51639a;
        synchronized (c4488a.f53394c) {
            if (c4488a.f53395d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            c4488a.f53395d.put(str, provider);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void d() {
        if (!this.f51639a.f53399h) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C4102i c4102i = this.f51640b;
        if (c4102i == null) {
            c4102i = new C4102i(this);
        }
        this.f51640b = c4102i;
        try {
            C1338l.class.getDeclaredConstructor(null);
            C4102i c4102i2 = this.f51640b;
            if (c4102i2 != null) {
                c4102i2.b(C1338l.class.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + C1338l.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
