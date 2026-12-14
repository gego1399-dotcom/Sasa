package e2;

import Gl.C0418o;
import Rj.x;
import android.content.Context;
import b2.C1432E;
import b2.C1435H;
import b2.C1436I;
import b2.InterfaceC1440c;
import dl.G;
import f2.C3254d;
import f2.C3259i;
import java.util.List;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3171b implements Nj.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f43905a;

    /* renamed from: b, reason: collision with root package name */
    public final Zg.a f43906b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f43907c;

    /* renamed from: d, reason: collision with root package name */
    public final G f43908d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f43909e;

    /* renamed from: f, reason: collision with root package name */
    public volatile C3254d f43910f;

    public C3171b(String name, Zg.a aVar, Function1 function1, G g8) {
        Intrinsics.d(name, "name");
        this.f43905a = name;
        this.f43906b = aVar;
        this.f43907c = function1;
        this.f43908d = g8;
        this.f43909e = new Object();
    }

    @Override // Nj.a
    public final Object getValue(Object obj, x property) {
        C3254d c3254d;
        Context thisRef = (Context) obj;
        Intrinsics.d(thisRef, "thisRef");
        Intrinsics.d(property, "property");
        C3254d c3254d2 = this.f43910f;
        if (c3254d2 != null) {
            return c3254d2;
        }
        synchronized (this.f43909e) {
            try {
                if (this.f43910f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    InterfaceC1440c interfaceC1440c = this.f43906b;
                    Function1 function1 = this.f43907c;
                    Intrinsics.c(applicationContext, "applicationContext");
                    List migrations = (List) function1.invoke(applicationContext);
                    G g8 = this.f43908d;
                    I4.i iVar = new I4.i(2, applicationContext, this);
                    Intrinsics.d(migrations, "migrations");
                    C1436I c1436i = new C1436I(C3259i.f44415a, C1435H.f22661c, new C0418o(8, iVar));
                    if (interfaceC1440c == null) {
                        interfaceC1440c = new x5.f(10);
                    }
                    this.f43910f = new C3254d(new C3254d(new C1432E(c1436i, o.h(new G4.b(migrations, (Continuation) null, 6)), interfaceC1440c, g8)));
                }
                c3254d = this.f43910f;
                Intrinsics.checkNotNull(c3254d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3254d;
    }
}
