package m4;

import A.B;
import Rh.C;
import android.os.Bundle;
import androidx.lifecycle.C1338l;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import e.n;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4209a implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51637a;

    /* renamed from: b, reason: collision with root package name */
    public final f f51638b;

    public /* synthetic */ C4209a(f fVar, int i10) {
        this.f51637a = i10;
        this.f51638b = fVar;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        switch (this.f51637a) {
            case 0:
                if (enumC1342p != EnumC1342p.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC1349x.getLifecycle().c(this);
                f fVar = this.f51638b;
                Bundle a2 = fVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (a2 == null) {
                    return;
                }
                Mj.a.s(a2);
                ArrayList<String> F5 = Mj.a.F(a2);
                if (F5 == null) {
                    throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : F5) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, C4209a.class.getClassLoader()).asSubclass(b.class);
                        Intrinsics.checkNotNull(asSubclass);
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                Intrinsics.checkNotNull(newInstance);
                                ((C1338l) ((b) newInstance)).a(fVar);
                            } catch (Exception e10) {
                                throw new RuntimeException(C.p("Failed to instantiate ", str), e10);
                            }
                        } catch (NoSuchMethodException e11) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                        }
                    } catch (ClassNotFoundException e12) {
                        throw new RuntimeException(B.m("Class ", str, " wasn't found"), e12);
                    }
                }
                return;
            default:
                n nVar = (n) this.f51638b;
                n.access$ensureViewModelStore(nVar);
                nVar.getLifecycle().c(this);
                return;
        }
    }
}
