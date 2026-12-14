package r2;

import Aj.k;
import Aj.l;
import Ak.AbstractC0117n;
import Ak.C0114k;
import Ak.C0118o;
import Ak.C0119p;
import Ak.D;
import B.C0127b0;
import P4.y;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.r;
import gl.j0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.K0;
import h0.T;
import h0.W;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t3.C4849a;
import ug.w0;

/* renamed from: r2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4687a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54514a;

    public /* synthetic */ AbstractC4687a(int i10) {
        this.f54514a = i10;
    }

    public static final InterfaceC3475b0 b(j0 j0Var, InterfaceC3500o interfaceC3500o) {
        InterfaceC1349x interfaceC1349x = (InterfaceC1349x) ((C3507s) interfaceC3500o).j(AbstractC4691e.f54517a);
        EnumC1343q enumC1343q = EnumC1343q.f21743d;
        Object value = j0Var.getValue();
        r lifecycle = interfaceC1349x.getLifecycle();
        l lVar = l.f841a;
        Object[] objArr = {j0Var, lifecycle, enumC1343q, lVar};
        C3507s c3507s = (C3507s) interfaceC3500o;
        boolean h6 = c3507s.h(lifecycle) | c3507s.d(enumC1343q.ordinal()) | c3507s.h(lVar) | c3507s.h(j0Var);
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (h6 || K5 == w6) {
            C0127b0 c0127b0 = new C0127b0(lifecycle, enumC1343q, lVar, j0Var, (Continuation) null, 23);
            c3507s.g0(c0127b0);
            K5 = c0127b0;
        }
        Function2 function2 = (Function2) K5;
        Object K9 = c3507s.K();
        if (K9 == w6) {
            K9 = androidx.compose.runtime.d.j(value);
            c3507s.g0(K9);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K9;
        Object[] copyOf = Arrays.copyOf(objArr, 4);
        boolean h10 = c3507s.h(function2);
        Object K10 = c3507s.K();
        if (h10 || K10 == w6) {
            K10 = new K0(function2, interfaceC3475b0, null, 2);
            c3507s.g0(K10);
        }
        Function2 function22 = (Function2) K10;
        k kVar = c3507s.f45924R;
        boolean z5 = false;
        for (Object obj : Arrays.copyOf(copyOf, copyOf.length)) {
            z5 |= c3507s.f(obj);
        }
        Object K11 = c3507s.K();
        if (!z5 && K11 != w6) {
            return interfaceC3475b0;
        }
        c3507s.g0(new T(kVar, function22));
        return interfaceC3475b0;
    }

    public static w0 e(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new w0((String) obj, (String) list.get(1), (Boolean) list.get(2), (Long) list.get(3), (List) list.get(4), (Map) list.get(5), (List) list.get(6), (Long) list.get(7), (Long) list.get(8));
    }

    public static final Object f(AbstractC0117n abstractC0117n, C0119p extension) {
        Intrinsics.d(abstractC0117n, "<this>");
        Intrinsics.d(extension, "extension");
        if (abstractC0117n.j(extension)) {
            return abstractC0117n.i(extension);
        }
        return null;
    }

    public static final Object g(AbstractC0117n abstractC0117n, C0119p extension, int i10) {
        Intrinsics.d(abstractC0117n, "<this>");
        Intrinsics.d(extension, "extension");
        abstractC0117n.m(extension);
        C0114k c0114k = abstractC0117n.f934a;
        C0118o c0118o = extension.f941d;
        c0114k.getClass();
        D d7 = c0114k.f929a;
        if (!c0118o.f937c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj = d7.get(c0118o);
        if (i10 >= (obj == null ? 0 : ((List) obj).size())) {
            return null;
        }
        abstractC0117n.m(extension);
        if (!c0118o.f937c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj2 = d7.get(c0118o);
        if (obj2 != null) {
            return extension.a(((List) obj2).get(i10));
        }
        throw new IndexOutOfBoundsException();
    }

    public abstract String a();

    public z2.D c(C4849a c4849a) {
        ByteBuffer byteBuffer = c4849a.f6104d;
        byteBuffer.getClass();
        y.k(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return d(c4849a, byteBuffer);
    }

    public abstract z2.D d(C4849a c4849a, ByteBuffer byteBuffer);

    public String toString() {
        switch (this.f54514a) {
            case 4:
                return a();
            default:
                return super.toString();
        }
    }
}
