package Xj;

import B.V0;
import Fi.N;
import M0.G;
import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.Q;
import Qk.U;
import Qk.V;
import Qk.c0;
import Qk.e0;
import Rh.C;
import ak.AbstractC1204w;
import ak.C1163G;
import ak.InterfaceC1160D;
import ak.InterfaceC1168L;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import ak.InterfaceC1206y;
import bk.C1535g;
import bk.InterfaceC1536h;
import ck.C1662a;
import ck.InterfaceC1663b;
import ck.InterfaceC1665d;
import com.google.android.gms.location.LocationRequest;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.CameraPosition;
import com.oppwa.mobile.connect.BuildConfig;
import dk.AbstractC3003C;
import dk.C3001A;
import dk.J;
import dk.K;
import dk.z;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.mp4parser.boxes.microsoft.XtraBox;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class h {

    /* renamed from: e, reason: collision with root package name */
    public static final C5435f f18399e = C5435f.g("<built-ins module>");

    /* renamed from: a, reason: collision with root package name */
    public C3001A f18400a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk.i f18401b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.e f18402c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.l f18403d;

    public h(Pk.l lVar) {
        this.f18403d = lVar;
        lVar.b(new f(this, 0));
        this.f18401b = lVar.b(new f(this, 1));
        this.f18402c = lVar.c(new G(3, this));
    }

    public static boolean A(AbstractC0744z abstractC0744z, C5434e c5434e) {
        if (c5434e != null) {
            return z(abstractC0744z, c5434e) && !abstractC0744z.y();
        }
        a(135);
        throw null;
    }

    public static boolean B(InterfaceC1201t interfaceC1201t) {
        if (interfaceC1201t.c3().getAnnotations().y0(m.m)) {
            return true;
        }
        if (!(interfaceC1201t instanceof InterfaceC1168L)) {
            return false;
        }
        InterfaceC1168L interfaceC1168L = (InterfaceC1168L) interfaceC1201t;
        boolean z02 = interfaceC1168L.z0();
        J g8 = interfaceC1168L.g();
        K h6 = interfaceC1168L.h();
        if (g8 == null || !B(g8)) {
            return false;
        }
        if (z02) {
            return h6 != null && B(h6);
        }
        return true;
    }

    public static boolean C(AbstractC0744z abstractC0744z, C5434e c5434e) {
        if (abstractC0744z == null) {
            a(LocationRequest.PRIORITY_NO_POWER);
            throw null;
        }
        if (c5434e != null) {
            return !abstractC0744z.y() && z(abstractC0744z, c5434e);
        }
        a(106);
        throw null;
    }

    public static boolean D(AbstractC0744z abstractC0744z) {
        if (abstractC0744z == null) {
            a(136);
            throw null;
        }
        if (abstractC0744z != null) {
            return z(abstractC0744z, m.f18453b) && !c0.f(abstractC0744z);
        }
        a(138);
        throw null;
    }

    public static boolean E(AbstractC0744z abstractC0744z) {
        if (abstractC0744z.y()) {
            return false;
        }
        InterfaceC1188g j10 = abstractC0744z.x().j();
        return (j10 instanceof InterfaceC1186e) && s((InterfaceC1186e) j10) != null;
    }

    public static boolean F(InterfaceC1186e interfaceC1186e) {
        if (interfaceC1186e != null) {
            return b(interfaceC1186e, m.f18451a) || b(interfaceC1186e, m.f18453b);
        }
        a(107);
        throw null;
    }

    public static boolean G(AbstractC0744z abstractC0744z) {
        return C(abstractC0744z, m.f18457f);
    }

    public static boolean H(Q q5, C5434e c5434e) {
        if (q5 == null) {
            a(101);
            throw null;
        }
        if (c5434e != null) {
            InterfaceC1188g j10 = q5.j();
            return (j10 instanceof InterfaceC1186e) && b((InterfaceC1186e) j10, c5434e);
        }
        a(102);
        throw null;
    }

    public static boolean I(InterfaceC1188g interfaceC1188g) {
        if (interfaceC1188g == null) {
            a(10);
            throw null;
        }
        for (InterfaceC1188g interfaceC1188g2 = interfaceC1188g; interfaceC1188g2 != null; interfaceC1188g2 = interfaceC1188g2.j()) {
            if (interfaceC1188g2 instanceof InterfaceC1160D) {
                return ((AbstractC3003C) ((InterfaceC1160D) interfaceC1188g2)).f42759e.h(n.f18483i);
            }
        }
        return false;
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                i11 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
            case 160:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 53:
            case 88:
            case CameraPosition.TILT_90 /* 90 */:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case LocationRequest.PRIORITY_NO_POWER /* 105 */:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 162:
                objArr[0] = "type";
                break;
            case 46:
                objArr[0] = "classSimpleName";
                break;
            case 67:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 161:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKCallable";
                break;
            case 23:
                objArr[1] = "getKProperty";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[1] = "getKProperty0";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[1] = "getKProperty1";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[1] = "getKProperty2";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[1] = "getKMutableProperty0";
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                objArr[1] = "getKMutableProperty1";
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                objArr[1] = "getKMutableProperty2";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                objArr[1] = "getIterator";
                break;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[1] = "getIterable";
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                objArr[1] = "getMutableIterable";
                break;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                objArr[1] = "getMutableIterator";
                break;
            case 34:
                objArr[1] = "getCollection";
                break;
            case 35:
                objArr[1] = "getMutableCollection";
                break;
            case 36:
                objArr[1] = "getList";
                break;
            case 37:
                objArr[1] = "getMutableList";
                break;
            case 38:
                objArr[1] = "getSet";
                break;
            case 39:
                objArr[1] = "getMutableSet";
                break;
            case 40:
                objArr[1] = "getMap";
                break;
            case 41:
                objArr[1] = "getMutableMap";
                break;
            case 42:
                objArr[1] = "getMapEntry";
                break;
            case 43:
                objArr[1] = "getMutableMapEntry";
                break;
            case 44:
                objArr[1] = "getListIterator";
                break;
            case 45:
                objArr[1] = "getMutableListIterator";
                break;
            case 47:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 48:
                objArr[1] = "getNothingType";
                break;
            case 49:
                objArr[1] = "getNullableNothingType";
                break;
            case 50:
                objArr[1] = "getAnyType";
                break;
            case 51:
                objArr[1] = "getNullableAnyType";
                break;
            case 52:
                objArr[1] = "getDefaultBound";
                break;
            case 54:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 55:
                objArr[1] = "getNumberType";
                break;
            case 56:
                objArr[1] = "getByteType";
                break;
            case 57:
                objArr[1] = "getShortType";
                break;
            case 58:
                objArr[1] = "getIntType";
                break;
            case 59:
                objArr[1] = "getLongType";
                break;
            case 60:
                objArr[1] = "getFloatType";
                break;
            case 61:
                objArr[1] = "getDoubleType";
                break;
            case 62:
                objArr[1] = "getCharType";
                break;
            case 63:
                objArr[1] = "getBooleanType";
                break;
            case 64:
                objArr[1] = "getUnitType";
                break;
            case 65:
                objArr[1] = "getStringType";
                break;
            case 66:
                objArr[1] = "getIterableType";
                break;
            case 68:
            case 69:
            case 70:
                objArr[1] = "getArrayElementType";
                break;
            case 74:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 81:
            case 84:
                objArr[1] = "getArrayType";
                break;
            case 86:
                objArr[1] = "getEnumType";
                break;
            case 87:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 46:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 53:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 67:
                objArr[2] = "getArrayElementType";
                break;
            case 71:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case CameraPosition.TILT_90 /* 90 */:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
                objArr[2] = "classFqNameEquals";
                break;
            case LocationRequest.PRIORITY_NO_POWER /* 105 */:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isCloneable";
                break;
            case 161:
                objArr[2] = "isDeprecated";
                break;
            case 162:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                throw new IllegalStateException(format);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static boolean b(InterfaceC1186e interfaceC1186e, C5434e c5434e) {
        if (interfaceC1186e == null) {
            a(103);
            throw null;
        }
        if (c5434e != null) {
            return interfaceC1186e.getName().equals(c5434e.f()) && c5434e.equals(Ck.f.g(interfaceC1186e));
        }
        a(LocationRequest.PRIORITY_LOW_POWER);
        throw null;
    }

    public static j q(InterfaceC1188g interfaceC1188g) {
        if (interfaceC1188g == null) {
            a(77);
            throw null;
        }
        if (m.f18452a0.contains(interfaceC1188g.getName())) {
            return (j) m.c0.get(Ck.f.g(interfaceC1188g));
        }
        return null;
    }

    public static j s(InterfaceC1186e interfaceC1186e) {
        if (m.f18450Z.contains(interfaceC1186e.getName())) {
            return (j) m.b0.get(Ck.f.g(interfaceC1186e));
        }
        return null;
    }

    public static boolean w(AbstractC0744z abstractC0744z) {
        if (abstractC0744z != null) {
            return z(abstractC0744z, m.f18451a);
        }
        a(139);
        throw null;
    }

    public static boolean x(AbstractC0744z abstractC0744z) {
        if (abstractC0744z != null) {
            return z(abstractC0744z, m.f18458g);
        }
        a(88);
        throw null;
    }

    public static boolean y(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j != null) {
            return Ck.f.i(interfaceC1191j, Nk.d.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean z(AbstractC0744z abstractC0744z, C5434e c5434e) {
        if (abstractC0744z == null) {
            a(97);
            throw null;
        }
        if (c5434e != null) {
            return H(abstractC0744z.x(), c5434e);
        }
        a(98);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    public final void c() {
        int collectionSizeOrDefault;
        C5435f moduleName = f18399e;
        Intrinsics.d(moduleName, "moduleName");
        Pk.l lVar = this.f18403d;
        C3001A c3001a = new C3001A(moduleName, lVar, this, 48);
        this.f18400a = c3001a;
        c.f18392a.getClass();
        c cVar = (c) b.f18391b.getValue();
        C3001A builtInsModule = this.f18400a;
        Iterable classDescriptorFactories = l();
        InterfaceC1665d platformDependentDeclarationFilter = o();
        InterfaceC1663b additionalClassPartsProvider = d();
        Nk.c cVar2 = (Nk.c) cVar;
        cVar2.getClass();
        Intrinsics.d(builtInsModule, "builtInsModule");
        Intrinsics.d(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.d(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.d(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set packageFqNames = n.f18487o;
        Nk.b bVar = new Nk.b(1, 0, cVar2.f10850b);
        Intrinsics.d(packageFqNames, "packageFqNames");
        Set<C5432c> set = packageFqNames;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (C5432c c5432c : set) {
            Nk.a.m.getClass();
            String a2 = Nk.a.a(c5432c);
            InputStream inputStream = (InputStream) bVar.invoke(a2);
            if (inputStream == null) {
                throw new IllegalStateException(C.p("Resource not found in classpath: ", a2));
            }
            arrayList.add(K0.c.v(c5432c, lVar, builtInsModule, inputStream));
        }
        C1163G c1163g = new C1163G(arrayList);
        V0 v02 = new V0(lVar, builtInsModule);
        N n = new N(19, c1163g);
        Nk.a aVar = Nk.a.m;
        Mk.i iVar = new Mk.i(lVar, builtInsModule, n, new io.sentry.internal.debugmeta.b(builtInsModule, v02, aVar), c1163g, Mk.l.f10394a, Mk.j.f10391c, classDescriptorFactories, v02, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f9881a, null, new N(lVar, CollectionsKt.emptyList()), null, 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Nk.d) it.next()).e3(iVar);
        }
        c3001a.f42749h = c1163g;
        C3001A c3001a2 = this.f18400a;
        c3001a2.getClass();
        List descriptors = ArraysKt.k0(new C3001A[]{c3001a2});
        Intrinsics.d(descriptors, "descriptors");
        c3001a2.f42748g = new z(0, descriptors, CollectionsKt.emptyList());
    }

    public InterfaceC1663b d() {
        return C1662a.f24106b;
    }

    public final F e() {
        F m = j("Any").m();
        if (m != null) {
            return m;
        }
        a(50);
        throw null;
    }

    public final AbstractC0744z f(AbstractC0744z abstractC0744z) {
        C5431b f6;
        C5431b c5431b;
        InterfaceC1186e d7;
        F f10 = null;
        if (abstractC0744z == null) {
            a(67);
            throw null;
        }
        if (x(abstractC0744z)) {
            if (abstractC0744z.t().size() != 1) {
                throw new IllegalStateException();
            }
            AbstractC0744z b7 = ((U) abstractC0744z.t().get(0)).b();
            if (b7 != null) {
                return b7;
            }
            a(68);
            throw null;
        }
        e0 h6 = c0.h(abstractC0744z, false);
        AbstractC0744z abstractC0744z2 = (AbstractC0744z) ((g) this.f18401b.invoke()).f18398b.get(h6);
        if (abstractC0744z2 != null) {
            return abstractC0744z2;
        }
        int i10 = Ck.f.f2771a;
        InterfaceC1188g j10 = h6.x().j();
        InterfaceC1206y e10 = j10 == null ? null : Ck.f.e(j10);
        if (e10 != null) {
            InterfaceC1188g j11 = h6.x().j();
            if (j11 != null) {
                Set set = r.f18499a;
                C5435f name = j11.getName();
                Intrinsics.d(name, "name");
                if (r.f18502d.contains(name) && (f6 = Gk.e.f(j11)) != null && (c5431b = (C5431b) r.f18500b.get(f6)) != null && (d7 = AbstractC1204w.d(e10, c5431b)) != null) {
                    f10 = d7.m();
                }
            }
            if (f10 != null) {
                return f10;
            }
        }
        throw new IllegalStateException("not array: " + abstractC0744z);
    }

    public final F g(int i10, AbstractC0744z abstractC0744z, InterfaceC1536h interfaceC1536h) {
        if (i10 == 0) {
            a(78);
            throw null;
        }
        if (abstractC0744z != null) {
            return Qk.C.b(AbstractC0722c.x(interfaceC1536h), j("Array"), Collections.singletonList(new V(i10, abstractC0744z)));
        }
        a(79);
        throw null;
    }

    public final F h(e0 e0Var) {
        if (e0Var != null) {
            return g(1, e0Var, C1535g.f23178a);
        }
        a(83);
        throw null;
    }

    public final InterfaceC1186e i(C5432c c5432c) {
        if (c5432c == null) {
            a(12);
            throw null;
        }
        InterfaceC1186e j10 = AbstractC1204w.j(k(), c5432c);
        if (j10 != null) {
            return j10;
        }
        a(13);
        throw null;
    }

    public final InterfaceC1186e j(String str) {
        if (str != null) {
            return (InterfaceC1186e) this.f18402c.invoke(C5435f.e(str));
        }
        a(14);
        throw null;
    }

    public final C3001A k() {
        this.f18400a.getClass();
        C3001A c3001a = this.f18400a;
        if (c3001a != null) {
            return c3001a;
        }
        a(7);
        throw null;
    }

    public Iterable l() {
        List singletonList = Collections.singletonList(new Yj.a(this.f18403d, k()));
        if (singletonList != null) {
            return singletonList;
        }
        a(5);
        throw null;
    }

    public final F m() {
        F m = j("Nothing").m();
        if (m != null) {
            return m;
        }
        a(48);
        throw null;
    }

    public final F n() {
        F B10 = e().B(true);
        if (B10 != null) {
            return B10;
        }
        a(51);
        throw null;
    }

    public InterfaceC1665d o() {
        return C1662a.f24108d;
    }

    public final F p(j jVar) {
        if (jVar == null) {
            a(73);
            throw null;
        }
        F f6 = (F) ((g) this.f18401b.invoke()).f18397a.get(jVar);
        if (f6 != null) {
            return f6;
        }
        a(74);
        throw null;
    }

    public final F r(j jVar) {
        if (jVar == null) {
            a(53);
            throw null;
        }
        F m = j(jVar.f18414a.b()).m();
        if (m != null) {
            return m;
        }
        a(54);
        throw null;
    }

    public final F t() {
        F m = j("String").m();
        if (m != null) {
            return m;
        }
        a(65);
        throw null;
    }

    public final InterfaceC1186e u(int i10) {
        return i(n.f18479e.c(C5435f.e(Yj.e.f18960e.f18965b + i10)));
    }

    public final F v() {
        F m = j("Unit").m();
        if (m != null) {
            return m;
        }
        a(64);
        throw null;
    }
}
