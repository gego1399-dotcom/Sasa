package wl;

import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import sl.C4816b;

/* renamed from: wl.i0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC5155i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final SerialDescriptor[] f57209a = new SerialDescriptor[0];

    /* renamed from: b, reason: collision with root package name */
    public static final KSerializer[] f57210b = new KSerializer[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object f57211c = new Object();

    public static final C5137J a(String str, KSerializer kSerializer) {
        return new C5137J(str, new K(kSerializer));
    }

    public static final Set b(SerialDescriptor serialDescriptor) {
        Intrinsics.d(serialDescriptor, "<this>");
        if (serialDescriptor instanceof InterfaceC5162m) {
            return ((InterfaceC5162m) serialDescriptor).a();
        }
        HashSet hashSet = new HashSet(serialDescriptor.d());
        int d7 = serialDescriptor.d();
        for (int i10 = 0; i10 < d7; i10++) {
            hashSet.add(serialDescriptor.e(i10));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] c(List list) {
        SerialDescriptor[] serialDescriptorArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? f57209a : serialDescriptorArr;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:58|(1:(2:60|(1:63)(1:62))(2:111|112))|(5:106|107|108|(8:80|81|(1:(3:83|(1:101)(1:(1:89)(2:86|87))|88)(2:102|(1:104)))|90|(1:100)(1:94)|95|(1:97)|99)|(1:79)(5:70|(4:72|(1:74)|76|77)|78|76|77))|65|(1:67)|80|81|(2:(0)(0)|88)|90|(1:92)|100|95|(0)|99|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0112, code lost:
    
        if (r12 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00c8, code lost:
    
        if (r11 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ce, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1.b(r0), r1.b(sl.C4818d.class)) != false) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178 A[Catch: NoSuchFieldException -> 0x01a7, TryCatch #0 {NoSuchFieldException -> 0x01a7, blocks: (B:81:0x016b, B:83:0x0178, B:92:0x0194, B:94:0x019a, B:95:0x01a0, B:97:0x01a4, B:88:0x018c), top: B:80:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a4 A[Catch: NoSuchFieldException -> 0x01a7, TRY_LEAVE, TryCatch #0 {NoSuchFieldException -> 0x01a7, blocks: (B:81:0x016b, B:83:0x0178, B:92:0x0194, B:94:0x019a, B:95:0x01a0, B:97:0x01a4, B:88:0x018c), top: B:80:0x016b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlinx.serialization.KSerializer d(Rj.InterfaceC0848d r16, kotlinx.serialization.KSerializer... r17) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wl.AbstractC5155i0.d(Rj.d, kotlinx.serialization.KSerializer[]):kotlinx.serialization.KSerializer");
    }

    public static final int e(SerialDescriptor serialDescriptor, SerialDescriptor[] typeParams) {
        Intrinsics.d(typeParams, "typeParams");
        int hashCode = (serialDescriptor.h().hashCode() * 31) + Arrays.hashCode(typeParams);
        int d7 = serialDescriptor.d();
        int i10 = 1;
        while (true) {
            int i11 = 0;
            if (!(d7 > 0)) {
                break;
            }
            int i12 = d7 - 1;
            int i13 = i10 * 31;
            String h6 = serialDescriptor.g(serialDescriptor.d() - d7).h();
            if (h6 != null) {
                i11 = h6.hashCode();
            }
            i10 = i13 + i11;
            d7 = i12;
        }
        int d8 = serialDescriptor.d();
        int i14 = 1;
        while (true) {
            if (!(d8 > 0)) {
                return (((hashCode * 31) + i10) * 31) + i14;
            }
            int i15 = d8 - 1;
            int i16 = i14 * 31;
            P4.y l10 = serialDescriptor.g(serialDescriptor.d() - d8).l();
            i14 = i16 + (l10 != null ? l10.hashCode() : 0);
            d8 = i15;
        }
    }

    public static final KSerializer f(Object obj, KSerializer... kSerializerArr) {
        Class[] clsArr;
        try {
            if (kSerializerArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = kSerializerArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = KSerializer.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(kSerializerArr, kSerializerArr.length));
            if (invoke instanceof KSerializer) {
                return (KSerializer) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final boolean g(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        return A2.k.A(interfaceC0848d).isInterface();
    }

    public static final InterfaceC0848d h(Rj.y yVar) {
        Intrinsics.d(yVar, "<this>");
        InterfaceC0849e b7 = yVar.b();
        if (b7 instanceof InterfaceC0848d) {
            return (InterfaceC0848d) b7;
        }
        if (!(b7 instanceof Rj.z)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + b7);
        }
        throw new IllegalArgumentException("Captured type parameter " + b7 + " from generic non-reified function. Such functionality cannot be supported because " + b7 + " is erased, either specify serializer explicitly or make calling function inline with reified " + b7 + '.');
    }

    public static final void i(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        String v10 = interfaceC0848d.v();
        if (v10 == null) {
            v10 = "<local class name not available>";
        }
        throw new sl.h(A.B.m("Serializer for class '", v10, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    public static final void j(int i10, int i11, SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.e(i13));
            }
            i12 >>>= 1;
        }
        String serialName = descriptor.h();
        Intrinsics.d(serialName, "serialName");
        throw new C4816b(arrayList, arrayList.size() == 1 ? A.B.r(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    public static final void k(InterfaceC0848d baseClass, String str) {
        String sb2;
        Intrinsics.d(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.v() + '\'';
        if (str == null) {
            sb2 = Rh.C.i('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder p10 = j0.f.p("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            A.B.z(p10, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            p10.append(baseClass.v());
            p10.append("' has to be sealed and '@Serializable'.");
            sb2 = p10.toString();
        }
        throw new sl.h(sb2);
    }

    public static final String l(SerialDescriptor serialDescriptor) {
        return CollectionsKt.T(androidx.room.I.U1(0, serialDescriptor.d()), ", ", serialDescriptor.h() + '(', ")", new C5161l0(0, serialDescriptor), 24);
    }
}
