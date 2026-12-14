package Id;

import A.B;
import Rh.C;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC5344b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7883a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7884b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f7883a = i10;
        this.f7884b = obj;
    }

    @Override // ye.InterfaceC5344b
    public final Object get() {
        switch (this.f7883a) {
            case 0:
                String str = (String) this.f7884b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new n("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e10) {
                    throw new n(B.m("Could not instantiate ", str, "."), e10);
                } catch (InstantiationException e11) {
                    throw new n(B.m("Could not instantiate ", str, "."), e11);
                } catch (NoSuchMethodException e12) {
                    throw new n(C.p("Could not instantiate ", str), e12);
                } catch (InvocationTargetException e13) {
                    throw new n(C.p("Could not instantiate ", str), e13);
                }
            case 1:
                return (ComponentRegistrar) this.f7884b;
            default:
                return new Ae.c((FirebaseApp) this.f7884b);
        }
    }
}
