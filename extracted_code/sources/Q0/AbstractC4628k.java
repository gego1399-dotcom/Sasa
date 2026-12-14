package q0;

import androidx.room.I;
import com.google.android.recaptcha.internal.I7;
import d1.x;
import dc.C2914i0;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;

/* renamed from: q0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4628k {

    /* renamed from: a, reason: collision with root package name */
    public static final I7 f54242a = new I7(new x(18), new K0(7));

    public static final String a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final I7 b(Function2 function2, Function1 function1) {
        G7.c cVar = new G7.c(2, function2);
        Intrinsics.b(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        A.e(1, function1);
        return new I7(cVar, function1);
    }

    public static final Object c(Object[] objArr, Function0 function0, InterfaceC3500o interfaceC3500o) {
        return e(Arrays.copyOf(objArr, objArr.length), f54242a, function0, interfaceC3500o, 3456, 0);
    }

    public static final Object d(Object[] objArr, InterfaceC4627j interfaceC4627j, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        return e(Arrays.copyOf(objArr, objArr.length), interfaceC4627j, function0, interfaceC3500o, 384 | ((i10 << 3) & 7168), 0);
    }

    public static final Object e(Object[] objArr, InterfaceC4627j interfaceC4627j, Function0 function0, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        Object[] objArr2;
        final Object obj;
        Object f6;
        if ((i11 & 2) != 0) {
            interfaceC4627j = f54242a;
        }
        final InterfaceC4627j interfaceC4627j2 = interfaceC4627j;
        C3507s c3507s = (C3507s) interfaceC3500o;
        long j10 = c3507s.f45926T;
        I.P(36);
        final String l10 = Long.toString(j10, 36);
        Intrinsics.c(l10, "toString(...)");
        Intrinsics.b(interfaceC4627j2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final InterfaceC4623f interfaceC4623f = (InterfaceC4623f) c3507s.j(AbstractC4625h.f54237a);
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (K5 == w6) {
            Object e10 = (interfaceC4623f == null || (f6 = interfaceC4623f.f(l10)) == null) ? null : interfaceC4627j2.e(f6);
            if (e10 == null) {
                e10 = function0.invoke();
            }
            objArr2 = objArr;
            C4619b c4619b = new C4619b(interfaceC4627j2, interfaceC4623f, l10, e10, objArr2);
            c3507s.g0(c4619b);
            K5 = c4619b;
        } else {
            objArr2 = objArr;
        }
        final C4619b c4619b2 = (C4619b) K5;
        Object obj2 = Arrays.equals(objArr2, c4619b2.f54226e) ? c4619b2.f54225d : null;
        if (obj2 == null) {
            obj2 = function0.invoke();
        }
        boolean h6 = c3507s.h(c4619b2) | ((((i10 & 112) ^ 48) > 32 && c3507s.h(interfaceC4627j2)) || (i10 & 48) == 32) | c3507s.h(interfaceC4623f) | c3507s.f(l10) | c3507s.h(obj2) | c3507s.h(objArr2);
        Object K9 = c3507s.K();
        if (h6 || K9 == w6) {
            final Object[] objArr3 = objArr2;
            obj = obj2;
            Function0 function02 = new Function0() { // from class: q0.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean z5;
                    C4619b c4619b3 = C4619b.this;
                    InterfaceC4623f interfaceC4623f2 = c4619b3.f54223b;
                    InterfaceC4623f interfaceC4623f3 = interfaceC4623f;
                    boolean z6 = true;
                    if (interfaceC4623f2 != interfaceC4623f3) {
                        c4619b3.f54223b = interfaceC4623f3;
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    String str = c4619b3.f54224c;
                    String str2 = l10;
                    if (Intrinsics.areEqual(str, str2)) {
                        z6 = z5;
                    } else {
                        c4619b3.f54224c = str2;
                    }
                    c4619b3.f54222a = interfaceC4627j2;
                    c4619b3.f54225d = obj;
                    c4619b3.f54226e = objArr3;
                    InterfaceC4622e interfaceC4622e = c4619b3.f54227f;
                    if (interfaceC4622e != null && z6) {
                        ((C2914i0) interfaceC4622e).w();
                        c4619b3.f54227f = null;
                        c4619b3.b();
                    }
                    return Unit.INSTANCE;
                }
            };
            c3507s.g0(function02);
            K9 = function02;
        } else {
            obj = obj2;
        }
        C3474b.h((Function0) K9, c3507s);
        return obj;
    }

    public static final C4621d f(InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(1967008021);
        Object[] objArr = new Object[0];
        Object K5 = c3507s.K();
        if (K5 == C3498n.f45850a) {
            K5 = new o6.a(7);
            c3507s.g0(K5);
        }
        C4621d c4621d = (C4621d) d(objArr, C4621d.f54229e, (Function0) K5, c3507s, 384);
        c4621d.f54232c = (InterfaceC4623f) c3507s.j(AbstractC4625h.f54237a);
        c3507s.p(false);
        return c4621d;
    }
}
