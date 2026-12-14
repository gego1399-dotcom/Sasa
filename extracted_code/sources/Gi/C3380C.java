package gi;

import A.o0;
import android.content.Context;
import android.util.Log;
import dl.J;
import f2.C3255e;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lgi/C;", "LOh/b;", "Lgi/f;", "<init>", "()V", "shared_preferences_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: gi.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3380C implements Oh.b, InterfaceC3390f {

    /* renamed from: a, reason: collision with root package name */
    public Context f45373a;

    /* renamed from: b, reason: collision with root package name */
    public Bd.o f45374b;

    /* renamed from: c, reason: collision with root package name */
    public final W4.f f45375c = new W4.f(13);

    public static final Object c(C3380C c3380c, String str, String str2, Cj.i iVar) {
        C3255e y02 = za.f.y0(str);
        Context context = c3380c.f45373a;
        if (context != null) {
            Object o3 = A2.k.o(AbstractC3381D.a(context), new C3393i(y02, str2, null), iVar);
            return o3 == Bj.h.getCOROUTINE_SUSPENDED() ? o3 : Unit.INSTANCE;
        }
        Intrinsics.k("context");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cb, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00cd, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00cb -> B:11:0x00ce). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(gi.C3380C r11, java.util.List r12, Cj.c r13) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gi.C3380C.e(gi.C, java.util.List, Cj.c):java.lang.Object");
    }

    @Override // gi.InterfaceC3390f
    public final void a(String str, List list, C3391g c3391g) {
        J.y(Aj.l.f841a, new z(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f45375c.f(list)), null, 0));
    }

    @Override // gi.InterfaceC3390f
    public final Double b(String str, C3391g c3391g) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        J.y(Aj.l.f841a, new p(str, this, objectRef, null));
        return (Double) objectRef.f50892a;
    }

    @Override // gi.InterfaceC3390f
    public final List d(List list, C3391g c3391g) {
        return CollectionsKt.G0(((Map) J.y(Aj.l.f841a, new C3392h(this, list, null, 2))).keySet());
    }

    @Override // gi.InterfaceC3390f
    public final C3384G g(String str, C3391g c3391g) {
        String h6 = h(str, c3391g);
        if (h6 != null) {
            return kotlin.text.p.m1(h6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false) ? new C3384G(h6, EnumC3382E.f45380d) : kotlin.text.p.m1(h6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) ? new C3384G(null, EnumC3382E.f45379c) : new C3384G(null, EnumC3382E.f45381e);
        }
        return null;
    }

    @Override // gi.InterfaceC3390f
    public final String h(String str, C3391g c3391g) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        J.y(Aj.l.f841a, new v(str, this, objectRef, null));
        return (String) objectRef.f50892a;
    }

    @Override // gi.InterfaceC3390f
    public final Long i(String str, C3391g c3391g) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        J.y(Aj.l.f841a, new r(str, this, objectRef, null));
        return (Long) objectRef.f50892a;
    }

    @Override // gi.InterfaceC3390f
    public final void j(String str, double d7, C3391g c3391g) {
        J.y(Aj.l.f841a, new C3379B(str, this, d7, null));
    }

    @Override // gi.InterfaceC3390f
    public final ArrayList k(String str, C3391g c3391g) {
        List list;
        String h6 = h(str, c3391g);
        if (h6 == null || kotlin.text.p.m1(h6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!", false) || !kotlin.text.p.m1(h6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false) || (list = (List) AbstractC3381D.c(h6, this.f45375c)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // gi.InterfaceC3390f
    public final Map l(List list, C3391g c3391g) {
        return (Map) J.y(Aj.l.f841a, new C3392h(this, list, null, 1));
    }

    @Override // gi.InterfaceC3390f
    public final Boolean n(String str, C3391g c3391g) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        J.y(Aj.l.f841a, new C3397m(str, this, objectRef, null));
        return (Boolean) objectRef.f50892a;
    }

    @Override // gi.InterfaceC3390f
    public final void o(String str, String str2, C3391g c3391g) {
        J.y(Aj.l.f841a, new I4.j(this, str, str2, null, 9));
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f45373a = context;
        try {
            InterfaceC3390f.f45397A0.getClass();
            C3389e.b(fVar, this, "data_store");
            this.f45374b = new Bd.o(fVar, context, this.f45375c);
        } catch (Exception e10) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e10);
        }
        new C3385a().onAttachedToEngine(binding);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        InterfaceC3390f.f45397A0.getClass();
        C3389e.b(fVar, null, "data_store");
        Bd.o oVar = this.f45374b;
        if (oVar != null) {
            C3389e.b((Sh.f) oVar.f1973b, null, "shared_preferences");
        }
        this.f45374b = null;
    }

    @Override // gi.InterfaceC3390f
    public final void s(String str, boolean z5, C3391g c3391g) {
        J.y(Aj.l.f841a, new androidx.room.G(str, this, z5, (Continuation) null));
    }

    @Override // gi.InterfaceC3390f
    public final void t(String str, long j10, C3391g c3391g) {
        J.y(Aj.l.f841a, new o0(str, this, j10, (Continuation) null));
    }

    @Override // gi.InterfaceC3390f
    public final void u(List list, C3391g c3391g) {
        J.y(Aj.l.f841a, new C3392h(this, list, null, 0));
    }

    @Override // gi.InterfaceC3390f
    public final void w(String str, String str2, C3391g c3391g) {
        J.y(Aj.l.f841a, new z(this, str, str2, null, 1));
    }
}
