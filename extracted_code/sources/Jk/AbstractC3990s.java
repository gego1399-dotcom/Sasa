package jk;

import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1160D;
import ak.InterfaceC1184c;
import ak.InterfaceC1191j;
import ak.InterfaceC1194m;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dk.AbstractC3003C;
import ek.C3219a;
import ek.C3220b;
import ek.C3221c;
import java.util.HashMap;

/* renamed from: jk.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3990s {

    /* renamed from: a, reason: collision with root package name */
    public static final C1195n f50251a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1195n f50252b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1195n f50253c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f50254d;

    static {
        C3219a c3219a = C3219a.f44239c;
        C1195n c1195n = new C1195n(c3219a, 9);
        f50251a = c1195n;
        C3221c c3221c = C3221c.f44241c;
        C1195n c1195n2 = new C1195n(c3221c, 10);
        f50252b = c1195n2;
        C3220b c3220b = C3220b.f44240c;
        C1195n c1195n3 = new C1195n(c3220b, 11);
        f50253c = c1195n3;
        HashMap hashMap = new HashMap();
        f50254d = hashMap;
        hashMap.put(c3219a, c1195n);
        hashMap.put(c3221c, c1195n2);
        hashMap.put(c3220b, c1195n3);
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = RemoteMessageConst.FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String format = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static boolean b(Kk.d dVar, InterfaceC1194m interfaceC1194m, InterfaceC1191j interfaceC1191j) {
        InterfaceC1194m interfaceC1194m2;
        if (interfaceC1191j == null) {
            a(1);
            throw null;
        }
        if (interfaceC1194m instanceof InterfaceC1184c) {
            interfaceC1194m2 = Ck.f.t((InterfaceC1184c) interfaceC1194m);
        } else {
            int i10 = Ck.f.f2771a;
            interfaceC1194m2 = interfaceC1194m;
        }
        if (c(interfaceC1194m2, interfaceC1191j)) {
            return true;
        }
        return AbstractC1196o.f20040c.a(dVar, interfaceC1194m, interfaceC1191j);
    }

    public static boolean c(InterfaceC1194m interfaceC1194m, InterfaceC1191j interfaceC1191j) {
        if (interfaceC1194m == null) {
            a(2);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(3);
            throw null;
        }
        InterfaceC1160D interfaceC1160D = (InterfaceC1160D) Ck.f.i(interfaceC1194m, InterfaceC1160D.class, false);
        InterfaceC1160D interfaceC1160D2 = (InterfaceC1160D) Ck.f.i(interfaceC1191j, InterfaceC1160D.class, false);
        return (interfaceC1160D2 == null || interfaceC1160D == null || !((AbstractC3003C) interfaceC1160D).f42759e.equals(((AbstractC3003C) interfaceC1160D2).f42759e)) ? false : true;
    }
}
