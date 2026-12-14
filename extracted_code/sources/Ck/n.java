package Ck;

import A.P;
import Jk.o;
import Ok.t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.V;
import ak.AbstractC1196o;
import ak.AbstractC1204w;
import ak.C1195n;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.InterfaceC1536h;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import dk.AbstractC3006b;
import dk.AbstractC3017m;
import dk.I;
import dk.J;
import dk.K;
import dk.L;
import dk.S;
import dk.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import zk.AbstractC5436g;
import zk.C5435f;
import zk.C5438i;

/* loaded from: classes4.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final D2.a f2784a = new D2.a("ResolutionAnchorProvider", 5, false);

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 12:
            case 23:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[0] = "enumClass";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                objArr[0] = "descriptor";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[2] = "isEnumValuesMethod";
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static final void c(InterfaceC1186e interfaceC1186e, LinkedHashSet linkedHashSet, o oVar, boolean z5) {
        for (InterfaceC1191j interfaceC1191j : K0.c.D(oVar, Jk.f.f8567o, 2)) {
            if (interfaceC1191j instanceof InterfaceC1186e) {
                InterfaceC1186e interfaceC1186e2 = (InterfaceC1186e) interfaceC1191j;
                if (interfaceC1186e2.r1()) {
                    C5435f name = interfaceC1186e2.getName();
                    Intrinsics.c(name, "descriptor.name");
                    InterfaceC1188g b7 = oVar.b(name, ik.b.f47206d);
                    interfaceC1186e2 = b7 instanceof InterfaceC1186e ? (InterfaceC1186e) b7 : b7 instanceof t ? ((t) b7).d3() : null;
                }
                if (interfaceC1186e2 != null) {
                    int i10 = f.f2771a;
                    Iterator it = interfaceC1186e2.v().k().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (f.p((AbstractC0744z) it.next(), interfaceC1186e.c3())) {
                                linkedHashSet.add(interfaceC1186e2);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z5) {
                        o L02 = interfaceC1186e2.L0();
                        Intrinsics.c(L02, "refinedDescriptor.unsubstitutedInnerClassesScope");
                        c(interfaceC1186e, linkedHashSet, L02, z5);
                    }
                }
            }
        }
    }

    public static u e(InterfaceC1183b interfaceC1183b, AbstractC0744z abstractC0744z, C5435f c5435f, InterfaceC1536h interfaceC1536h, int i10) {
        if (interfaceC1536h == null) {
            a(33);
            throw null;
        }
        if (abstractC0744z == null) {
            return null;
        }
        Kk.a aVar = new Kk.a(interfaceC1183b, abstractC0744z, c5435f);
        Regex regex = AbstractC5436g.f59217a;
        return new u(interfaceC1183b, aVar, interfaceC1536h, C5435f.e("_context_receiver_" + i10));
    }

    public static J f(InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h) {
        return l(interfaceC1168L, interfaceC1536h, true, interfaceC1168L.b());
    }

    public static K g(InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h) {
        InterfaceC1170N b7 = interfaceC1168L.b();
        if (b7 != null) {
            return m(interfaceC1168L, interfaceC1536h, C1535g.f23178a, true, interfaceC1168L.getVisibility(), b7);
        }
        a(6);
        throw null;
    }

    public static I h(AbstractC3006b abstractC3006b) {
        if (abstractC3006b == null) {
            a(26);
            throw null;
        }
        InterfaceC1186e d7 = AbstractC1204w.d(f.d(abstractC3006b), C5438i.f59242t);
        if (d7 == null) {
            return null;
        }
        C1195n c1195n = AbstractC1196o.f20042e;
        I e32 = I.e3(abstractC3006b, 1, c1195n, false, Xj.n.f18476b, 4, abstractC3006b.b());
        J j10 = new J(e32, C1535g.f23178a, 1, c1195n, false, false, false, 4, null, abstractC3006b.b());
        e32.h3(j10, null, null, null);
        M.f12994b.getClass();
        M attributes = M.f12995c;
        Q constructor = d7.v();
        List arguments = Collections.singletonList(new V(1, abstractC3006b.m()));
        int i10 = C.f12976a;
        Intrinsics.d(attributes, "attributes");
        Intrinsics.d(constructor, "constructor");
        Intrinsics.d(arguments, "arguments");
        F c2 = C.c(attributes, constructor, arguments, false);
        List list = Collections.EMPTY_LIST;
        e32.k3(c2, list, null, null, list);
        j10.g3(e32.getReturnType());
        return e32;
    }

    public static L i(AbstractC3006b abstractC3006b) {
        if (abstractC3006b == null) {
            a(24);
            throw null;
        }
        L o3 = L.o3(abstractC3006b, Xj.n.f18477c, 4, abstractC3006b.b());
        S s6 = new S(o3, null, 0, C1535g.f23178a, C5435f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE), Gk.e.e(abstractC3006b).t(), false, false, false, null, abstractC3006b.b());
        List list = Collections.EMPTY_LIST;
        return o3.i3(null, null, list, list, Collections.singletonList(s6), abstractC3006b.m(), 1, AbstractC1196o.f20042e);
    }

    public static L j(AbstractC3006b abstractC3006b) {
        if (abstractC3006b == null) {
            a(22);
            throw null;
        }
        L o3 = L.o3(abstractC3006b, Xj.n.f18475a, 4, abstractC3006b.b());
        List list = Collections.EMPTY_LIST;
        return o3.i3(null, null, list, list, list, Gk.e.e(abstractC3006b).h(abstractC3006b.m()), 1, AbstractC1196o.f20042e);
    }

    public static u k(InterfaceC1183b interfaceC1183b, AbstractC0744z abstractC0744z, InterfaceC1536h interfaceC1536h) {
        if (abstractC0744z == null) {
            return null;
        }
        return new u(interfaceC1183b, new Kk.b(interfaceC1183b, abstractC0744z), interfaceC1536h);
    }

    public static J l(InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h, boolean z5, InterfaceC1170N interfaceC1170N) {
        if (interfaceC1536h == null) {
            a(18);
            throw null;
        }
        if (interfaceC1170N != null) {
            return new J(interfaceC1168L, interfaceC1536h, interfaceC1168L.p(), interfaceC1168L.getVisibility(), z5, false, false, 1, null, interfaceC1170N);
        }
        a(19);
        throw null;
    }

    public static K m(InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h, InterfaceC1536h interfaceC1536h2, boolean z5, C1195n c1195n, InterfaceC1170N interfaceC1170N) {
        if (interfaceC1536h == null) {
            a(8);
            throw null;
        }
        if (interfaceC1536h2 == null) {
            a(9);
            throw null;
        }
        if (c1195n == null) {
            a(10);
            throw null;
        }
        if (interfaceC1170N == null) {
            a(11);
            throw null;
        }
        K k10 = new K(interfaceC1168L, interfaceC1536h, interfaceC1168L.p(), c1195n, z5, false, false, 1, null, interfaceC1170N);
        k10.m = K.f3(k10, interfaceC1168L.getType(), interfaceC1536h2);
        return k10;
    }

    public static boolean n(InterfaceC1201t interfaceC1201t) {
        return interfaceC1201t.l() == 4 && f.n(interfaceC1201t.j(), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean o(InterfaceC1201t interfaceC1201t) {
        return ((AbstractC3017m) interfaceC1201t).getName().equals(Xj.n.f18477c) && n(interfaceC1201t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean p(InterfaceC1201t interfaceC1201t) {
        return ((AbstractC3017m) interfaceC1201t).getName().equals(Xj.n.f18475a) && n(interfaceC1201t);
    }

    public static final Collection q(Collection collection, Function1 descriptorByHandle) {
        Intrinsics.d(collection, "<this>");
        Intrinsics.d(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        Zk.n nVar = new Zk.n();
        while (!linkedList.isEmpty()) {
            Object J10 = CollectionsKt.J(linkedList);
            Zk.n nVar2 = new Zk.n();
            ArrayList g8 = m.g(J10, linkedList, descriptorByHandle, new P(2, nVar2));
            if (g8.size() == 1 && nVar2.isEmpty()) {
                Object q02 = CollectionsKt.q0(g8);
                Intrinsics.c(q02, "overridableGroup.single()");
                nVar.add(q02);
            } else {
                Object s6 = m.s(g8, descriptorByHandle);
                InterfaceC1183b interfaceC1183b = (InterfaceC1183b) descriptorByHandle.invoke(s6);
                Iterator it = g8.iterator();
                while (it.hasNext()) {
                    Object it2 = it.next();
                    Intrinsics.c(it2, "it");
                    if (!m.k(interfaceC1183b, (InterfaceC1183b) descriptorByHandle.invoke(it2))) {
                        nVar2.add(it2);
                    }
                }
                if (!nVar2.isEmpty()) {
                    nVar.addAll(nVar2);
                }
                nVar.add(s6);
            }
        }
        return nVar;
    }

    public abstract void b(InterfaceC1184c interfaceC1184c);

    public abstract void d(InterfaceC1184c interfaceC1184c, InterfaceC1184c interfaceC1184c2);

    public void r(InterfaceC1184c member, Collection collection) {
        Intrinsics.d(member, "member");
        member.d2(collection);
    }
}
