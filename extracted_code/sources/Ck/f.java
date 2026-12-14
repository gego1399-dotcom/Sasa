package Ck;

import Qk.AbstractC0744z;
import Qk.Q;
import ak.AbstractC1196o;
import ak.C1171O;
import ak.InterfaceC1160D;
import ak.InterfaceC1165I;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1194m;
import ak.InterfaceC1206y;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.CameraPosition;
import com.oppwa.mobile.connect.BuildConfig;
import dk.AbstractC3003C;
import dk.K;
import dk.w;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.mp4parser.boxes.microsoft.XtraBox;
import zk.AbstractC5437h;
import zk.C5432c;
import zk.C5434e;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2771a = 0;

    static {
        new C5432c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "declarationDescriptor";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[0] = "subClass";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                objArr[0] = "superClass";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = Param.LOCATION;
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case CameraPosition.TILT_90 /* 90 */:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[2] = "getContainingClass";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[2] = "isAncestor";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[2] = "isDirectSubclass";
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                objArr[2] = "isSubclass";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[2] = "isSameClass";
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case CameraPosition.TILT_90 /* 90 */:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static void b(InterfaceC1183b interfaceC1183b, LinkedHashSet linkedHashSet) {
        if (interfaceC1183b == null) {
            a(73);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC1183b)) {
            return;
        }
        Iterator it = interfaceC1183b.c3().k().iterator();
        while (it.hasNext()) {
            InterfaceC1183b c32 = ((InterfaceC1183b) it.next()).c3();
            b(c32, linkedHashSet);
            linkedHashSet.add(c32);
        }
    }

    public static InterfaceC1186e c(AbstractC0744z abstractC0744z) {
        if (abstractC0744z == null) {
            a(45);
            throw null;
        }
        Q x10 = abstractC0744z.x();
        if (x10 == null) {
            a(46);
            throw null;
        }
        InterfaceC1186e interfaceC1186e = (InterfaceC1186e) x10.j();
        if (interfaceC1186e != null) {
            return interfaceC1186e;
        }
        a(47);
        throw null;
    }

    public static InterfaceC1206y d(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j == null) {
            a(21);
            throw null;
        }
        InterfaceC1206y e10 = e(interfaceC1191j);
        if (e10 != null) {
            return e10;
        }
        a(22);
        throw null;
    }

    public static InterfaceC1206y e(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j == null) {
            a(23);
            throw null;
        }
        while (interfaceC1191j != null) {
            if (interfaceC1191j instanceof InterfaceC1206y) {
                return (InterfaceC1206y) interfaceC1191j;
            }
            if (interfaceC1191j instanceof InterfaceC1165I) {
                return ((w) ((InterfaceC1165I) interfaceC1191j)).f42911c;
            }
            interfaceC1191j = interfaceC1191j.j();
        }
        return null;
    }

    public static C1171O f(InterfaceC1191j interfaceC1191j) {
        C1171O c1171o = C1171O.f20015b;
        if (interfaceC1191j == null) {
            a(82);
            throw null;
        }
        if (interfaceC1191j instanceof K) {
            interfaceC1191j = ((K) interfaceC1191j).d3();
        }
        if (interfaceC1191j instanceof InterfaceC1192k) {
            ((InterfaceC1192k) interfaceC1191j).b().getClass();
        }
        return c1171o;
    }

    public static C5434e g(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j != null) {
            C5432c h6 = h(interfaceC1191j);
            return h6 != null ? h6.i() : g(interfaceC1191j.j()).b(interfaceC1191j.getName());
        }
        a(2);
        throw null;
    }

    public static C5432c h(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j == null) {
            a(5);
            throw null;
        }
        if ((interfaceC1191j instanceof InterfaceC1206y) || Sk.i.f(interfaceC1191j)) {
            return C5432c.f59205c;
        }
        if (interfaceC1191j instanceof InterfaceC1165I) {
            return ((w) ((InterfaceC1165I) interfaceC1191j)).f42912d;
        }
        if (interfaceC1191j instanceof InterfaceC1160D) {
            return ((AbstractC3003C) ((InterfaceC1160D) interfaceC1191j)).f42759e;
        }
        return null;
    }

    public static InterfaceC1191j i(InterfaceC1191j interfaceC1191j, Class cls, boolean z5) {
        if (interfaceC1191j == null) {
            return null;
        }
        if (z5) {
            interfaceC1191j = interfaceC1191j.j();
        }
        while (interfaceC1191j != null) {
            if (cls.isInstance(interfaceC1191j)) {
                return interfaceC1191j;
            }
            interfaceC1191j = interfaceC1191j.j();
        }
        return null;
    }

    public static InterfaceC1186e j(InterfaceC1186e interfaceC1186e) {
        if (interfaceC1186e == null) {
            a(44);
            throw null;
        }
        Iterator it = interfaceC1186e.v().k().iterator();
        while (it.hasNext()) {
            InterfaceC1186e c2 = c((AbstractC0744z) it.next());
            if (c2.P1() != 2) {
                return c2;
            }
        }
        return null;
    }

    public static boolean k(InterfaceC1191j interfaceC1191j) {
        return n(interfaceC1191j, 1) && interfaceC1191j.getName().equals(AbstractC5437h.f59218a);
    }

    public static boolean l(InterfaceC1191j interfaceC1191j) {
        return n(interfaceC1191j, 6) && ((InterfaceC1186e) interfaceC1191j).a1();
    }

    public static boolean m(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j != null) {
            return n(interfaceC1191j, 4);
        }
        a(36);
        throw null;
    }

    public static boolean n(InterfaceC1191j interfaceC1191j, int i10) {
        if (i10 != 0) {
            return (interfaceC1191j instanceof InterfaceC1186e) && ((InterfaceC1186e) interfaceC1191j).P1() == i10;
        }
        a(37);
        throw null;
    }

    public static boolean o(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j == null) {
            a(1);
            throw null;
        }
        while (interfaceC1191j != null) {
            if (k(interfaceC1191j) || ((interfaceC1191j instanceof InterfaceC1194m) && ((InterfaceC1194m) interfaceC1191j).getVisibility() == AbstractC1196o.f20043f)) {
                return true;
            }
            interfaceC1191j = interfaceC1191j.j();
        }
        return false;
    }

    public static boolean p(AbstractC0744z abstractC0744z, InterfaceC1191j interfaceC1191j) {
        if (abstractC0744z == null) {
            a(30);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(31);
            throw null;
        }
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 == null) {
            return false;
        }
        InterfaceC1191j c32 = j10.c3();
        return (c32 instanceof InterfaceC1188g) && (interfaceC1191j instanceof InterfaceC1188g) && ((InterfaceC1188g) interfaceC1191j).v().equals(((InterfaceC1188g) c32).v());
    }

    public static boolean q(InterfaceC1191j interfaceC1191j) {
        return (n(interfaceC1191j, 1) || n(interfaceC1191j, 2)) && ((InterfaceC1186e) interfaceC1191j).p() == 2;
    }

    public static boolean r(AbstractC0744z abstractC0744z, InterfaceC1191j interfaceC1191j) {
        if (abstractC0744z == null) {
            a(32);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(33);
            throw null;
        }
        if (p(abstractC0744z, interfaceC1191j)) {
            return true;
        }
        Iterator it = abstractC0744z.x().k().iterator();
        while (it.hasNext()) {
            if (r((AbstractC0744z) it.next(), interfaceC1191j)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(InterfaceC1191j interfaceC1191j) {
        return interfaceC1191j != null && (interfaceC1191j.j() instanceof InterfaceC1160D);
    }

    public static InterfaceC1184c t(InterfaceC1184c interfaceC1184c) {
        if (interfaceC1184c == null) {
            a(59);
            throw null;
        }
        while (interfaceC1184c.l() == 2) {
            Collection k10 = interfaceC1184c.k();
            if (k10.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + interfaceC1184c);
            }
            interfaceC1184c = (InterfaceC1184c) k10.iterator().next();
        }
        return interfaceC1184c;
    }
}
