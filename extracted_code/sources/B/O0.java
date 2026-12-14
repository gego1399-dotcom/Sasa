package B;

import Fi.InterfaceC0391p;
import I6.C0510c;
import Qk.AbstractC0744z;
import V7.C1006k;
import android.text.TextUtils;
import bk.InterfaceC1529a;
import bk.InterfaceC1536h;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.google.android.gms.common.internal.Preconditions;
import dc.C2883B;
import dc.C2899b;
import dc.C2907f;
import dc.C2944y;
import gl.C3460v;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import s8.AbstractC4791b;

/* loaded from: classes3.dex */
public abstract class O0 implements I6.r, Kk.d, Mi.p, InterfaceC1529a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1059a;

    public /* synthetic */ O0(Object obj) {
        this.f1059a = obj;
    }

    public static String O2(Object obj) {
        return obj == null ? "" : obj instanceof String ? (String) obj : obj instanceof Boolean ? obj == Boolean.TRUE ? "true" : "false" : obj instanceof Throwable ? ((Throwable) obj).toString() : obj.toString();
    }

    public static String Q2(String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String O22 = O2(obj);
        String O23 = O2(obj2);
        String O24 = O2(obj3);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(O22)) {
            sb2.append(str2);
            sb2.append(O22);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(O23)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(O23);
        }
        if (!TextUtils.isEmpty(O24)) {
            sb2.append(str3);
            sb2.append(O24);
        }
        return sb2.toString();
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i10 == 1) {
            objArr[1] = "getType";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 1 && i10 != 2) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static /* synthetic */ void u2(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 1 ? 3 : 2];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 == 1) {
            throw new IllegalStateException(format);
        }
    }

    public static final List v2(O0 o02, String str, String str2) {
        return kotlin.collections.o.h(new StackTraceElement("PaymentSessionUseCase", str, StringsKt.g2(AbstractC4791b.f54849e.d(str2, " ")).toString(), -1));
    }

    public String A2(String str) {
        List B22 = B2(str);
        if (B22 != null) {
            return (String) CollectionsKt.L(B22);
        }
        return null;
    }

    public List B2(String name) {
        Intrinsics.d(name, "name");
        return (List) ((Map) this.f1059a).get(name);
    }

    public abstract Object C2();

    public abstract Object D2();

    public C3460v E2(CheckoutErrorCode errorCode, Function1 function1) {
        Intrinsics.d(errorCode, "errorCode");
        return new C3460v(new S4.j(new C0134f(function1, this, errorCode, (Continuation) null)), new C1006k(errorCode, null, 0));
    }

    public void F2(F6.h hVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f1059a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(hVar);
        }
    }

    @Override // Mi.p
    public void G0(String name, Iterable values) {
        Intrinsics.d(name, "name");
        Intrinsics.d(values, "values");
        List z22 = z2(name);
        Iterator it = values.iterator();
        while (it.hasNext()) {
            L2((String) it.next());
        }
        CollectionsKt__MutableCollectionsKt.addAll(z22, values);
    }

    public abstract void G2(Object obj);

    public abstract void H2(I0 i02);

    public abstract void I2();

    public void J2() {
        ((ReentrantReadWriteLock) this.f1059a).writeLock().unlock();
    }

    public void K2(String name) {
        Intrinsics.d(name, "name");
    }

    public void L2(String value) {
        Intrinsics.d(value, "value");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
    
        r1.f41892f.b(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M2(int r6, java.lang.String r7, java.lang.Object r8, java.lang.Object r9, java.io.Serializable r10) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f1059a
            dc.f r0 = (dc.C2907f) r0
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.Object r0 = r0.f42080e
            dc.y r0 = (dc.C2944y) r0
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto Lba
            Vc.c r2 = dc.AbstractC2932s.f42235b
            java.lang.Object r2 = r2.f17009a
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = android.util.Log.isLoggable(r2, r6)
            if (r3 == 0) goto L22
            java.lang.String r3 = Q2(r7, r8, r9, r10)
            android.util.Log.println(r6, r2, r3)
        L22:
            r2 = 5
            if (r6 < r2) goto Lcd
            monitor-enter(r0)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L9d
            r2 = 0
            if (r6 >= 0) goto L2d
            r6 = r2
        L2d:
            r3 = 9
            if (r6 < r3) goto L33
            r6 = 8
        L33:
            java.lang.Object r3 = r0.f1059a     // Catch: java.lang.Throwable -> L9d
            dc.f r3 = (dc.C2907f) r3     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r3 = r3.f42079d     // Catch: java.lang.Throwable -> L9d
            wb.i r3 = (wb.i) r3     // Catch: java.lang.Throwable -> L9d
            boolean r3 = r3.c()     // Catch: java.lang.Throwable -> L9d
            if (r3 == 0) goto L44
            r3 = 67
            goto L46
        L44:
            r3 = 99
        L46:
            java.lang.String r4 = "01VDIWEA?"
            char r6 = r4.charAt(r6)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r4 = dc.AbstractC2905e.f42071a     // Catch: java.lang.Throwable -> L9d
            java.lang.String r8 = dc.C2944y.i3(r8)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r9 = dc.C2944y.i3(r9)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r10 = dc.C2944y.i3(r10)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r7 = Q2(r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r8 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L9d
            int r8 = r8.length()     // Catch: java.lang.Throwable -> L9d
            int r8 = r8 + 4
            java.lang.String r9 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L9d
            int r9 = r9.length()     // Catch: java.lang.Throwable -> L9d
            int r8 = r8 + r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9d
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r8 = "3"
            r9.append(r8)     // Catch: java.lang.Throwable -> L9d
            r9.append(r6)     // Catch: java.lang.Throwable -> L9d
            r9.append(r3)     // Catch: java.lang.Throwable -> L9d
            r9.append(r4)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r6 = ":"
            r9.append(r6)     // Catch: java.lang.Throwable -> L9d
            r9.append(r7)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> L9d
            int r7 = r6.length()     // Catch: java.lang.Throwable -> L9d
            r8 = 1024(0x400, float:1.435E-42)
            if (r7 <= r8) goto L9f
            java.lang.String r6 = r6.substring(r2, r8)     // Catch: java.lang.Throwable -> L9d
            goto L9f
        L9d:
            r6 = move-exception
            goto Lb8
        L9f:
            java.lang.Object r7 = r0.f1059a     // Catch: java.lang.Throwable -> L9d
            dc.f r7 = (dc.C2907f) r7     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r7 = r7.f42085j     // Catch: java.lang.Throwable -> L9d
            dc.B r7 = (dc.C2883B) r7     // Catch: java.lang.Throwable -> L9d
            if (r7 == 0) goto Laf
            boolean r8 = r7.f42064b     // Catch: java.lang.Throwable -> L9d
            if (r8 != 0) goto Lae
            goto Laf
        Lae:
            r1 = r7
        Laf:
            if (r1 == 0) goto Lb6
            N0.d r7 = r1.f41892f     // Catch: java.lang.Throwable -> L9d
            r7.b(r6)     // Catch: java.lang.Throwable -> L9d
        Lb6:
            monitor-exit(r0)
            return
        Lb8:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9d
            throw r6
        Lba:
            Vc.c r0 = dc.AbstractC2932s.f42235b
            java.lang.Object r0 = r0.f17009a
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.util.Log.isLoggable(r0, r6)
            if (r1 == 0) goto Lcd
            java.lang.String r7 = Q2(r7, r8, r9, r10)
            android.util.Log.println(r6, r0, r7)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.O0.M2(int, java.lang.String, java.lang.Object, java.lang.Object, java.io.Serializable):void");
    }

    public void N2(Object obj, String str) {
        M2(2, str, obj, null, null);
    }

    public void P2(Object obj, String str) {
        M2(3, str, obj, null, null);
    }

    @Override // I6.r
    public I6.q R0(I6.w wVar) {
        return new C0510c(2, (I6.z) this.f1059a);
    }

    public void R2(String str, Object obj, Serializable serializable) {
        M2(5, str, obj, serializable, null);
    }

    public C2944y S2() {
        C2944y c2944y = (C2944y) ((C2907f) this.f1059a).f42080e;
        C2907f.a(c2944y);
        return c2944y;
    }

    public wb.i T2() {
        wb.i iVar = (wb.i) ((C2907f) this.f1059a).f42081f;
        Preconditions.checkNotNull(iVar);
        return iVar;
    }

    public C2899b U2() {
        C2899b c2899b = (C2899b) ((C2907f) this.f1059a).f42082g;
        C2907f.a(c2899b);
        return c2899b;
    }

    public C2883B V2() {
        C2883B c2883b = (C2883B) ((C2907f) this.f1059a).f42085j;
        C2907f.a(c2883b);
        return c2883b;
    }

    public void W2(String str, Serializable serializable) {
        M2(5, str, serializable, null, null);
    }

    public void X2(Object obj, String str) {
        M2(6, str, obj, null, null);
    }

    public void Y2(String str) {
        M2(2, str, null, null, null);
    }

    public void Z2(String str) {
        M2(5, str, null, null, null);
    }

    public void a3(String str) {
        M2(6, str, null, null, null);
    }

    @Override // Mi.p
    public Set d() {
        Set entrySet = ((Map) this.f1059a).entrySet();
        Intrinsics.d(entrySet, "<this>");
        Set unmodifiableSet = Collections.unmodifiableSet(entrySet);
        Intrinsics.c(unmodifiableSet, "unmodifiableSet(...)");
        return unmodifiableSet;
    }

    @Override // bk.InterfaceC1529a
    public InterfaceC1536h getAnnotations() {
        InterfaceC1536h interfaceC1536h = (InterfaceC1536h) this.f1059a;
        if (interfaceC1536h != null) {
            return interfaceC1536h;
        }
        u2(1);
        throw null;
    }

    @Override // Kk.d
    public AbstractC0744z getType() {
        AbstractC0744z abstractC0744z = (AbstractC0744z) this.f1059a;
        if (abstractC0744z != null) {
            return abstractC0744z;
        }
        t2(1);
        throw null;
    }

    public void w2(String name, String value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        L2(value);
        z2(name).add(value);
    }

    public void x2(InterfaceC0391p stringValues) {
        Intrinsics.d(stringValues, "stringValues");
        stringValues.e(new F(8, this));
    }

    public boolean y2(String name) {
        Intrinsics.d(name, "name");
        return ((Map) this.f1059a).containsKey(name);
    }

    public List z2(String str) {
        Map map = (Map) this.f1059a;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        K2(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public O0(C2907f c2907f) {
        Preconditions.checkNotNull(c2907f);
        this.f1059a = c2907f;
    }

    public O0(InterfaceC1536h interfaceC1536h) {
        if (interfaceC1536h != null) {
            this.f1059a = interfaceC1536h;
        } else {
            u2(0);
            throw null;
        }
    }

    public O0(AbstractC0744z abstractC0744z) {
        if (abstractC0744z != null) {
            this.f1059a = abstractC0744z;
        } else {
            t2(0);
            throw null;
        }
    }

    public O0(int i10) {
        switch (i10) {
            case 1:
                char[] cArr = Y6.m.f18683a;
                this.f1059a = new ArrayDeque(20);
                break;
            case 4:
                this.f1059a = new Mi.d();
                break;
            case 5:
                this.f1059a = new ReentrantReadWriteLock();
                break;
            case 9:
                this.f1059a = new kotlin.collections.m();
                break;
            default:
                this.f1059a = androidx.compose.runtime.d.j(Boolean.FALSE);
                break;
        }
    }
}
