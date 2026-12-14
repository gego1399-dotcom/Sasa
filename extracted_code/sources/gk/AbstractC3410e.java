package gk;

import Rj.InterfaceC0848d;
import com.adjust.sdk.Constants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: gk.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3410e {

    /* renamed from: a, reason: collision with root package name */
    public static final List f45495a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f45496b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f45497c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f45498d;

    static {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        int i10 = 0;
        List listOf = CollectionsKt.listOf(xVar.b(Boolean.TYPE), xVar.b(Byte.TYPE), xVar.b(Character.TYPE), xVar.b(Double.TYPE), xVar.b(Float.TYPE), xVar.b(Integer.TYPE), xVar.b(Long.TYPE), xVar.b(Short.TYPE));
        f45495a = listOf;
        List<InterfaceC0848d> list = listOf;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (InterfaceC0848d interfaceC0848d : list) {
            arrayList.add(new Pair(A2.k.B(interfaceC0848d), A2.k.C(interfaceC0848d)));
        }
        f45496b = kotlin.collections.y.x(arrayList);
        List<InterfaceC0848d> list2 = f45495a;
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
        for (InterfaceC0848d interfaceC0848d2 : list2) {
            arrayList2.add(new Pair(A2.k.C(interfaceC0848d2), A2.k.B(interfaceC0848d2)));
        }
        f45497c = kotlin.collections.y.x(arrayList2);
        List listOf2 = CollectionsKt.listOf(Function0.class, Function1.class, Function2.class, Kj.n.class, Kj.o.class, Kj.p.class, Kj.q.class, Kj.r.class, Kj.s.class, Kj.t.class, Kj.a.class, Kj.b.class, Kj.c.class, Kj.d.class, Kj.e.class, Kj.f.class, Kj.g.class, Kj.h.class, Kj.i.class, Kj.j.class, Kj.k.class, Kj.l.class, Kj.m.class);
        collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf2, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault3);
        for (Object obj : listOf2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f45498d = kotlin.collections.y.x(arrayList3);
    }

    public static final C5431b a(Class cls) {
        Intrinsics.d(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(Rh.C.o("Can't compute ClassId for primitive type: ", cls));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(Rh.C.o("Can't compute ClassId for array type: ", cls));
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null && cls.getSimpleName().length() != 0) {
            Class<?> declaringClass = cls.getDeclaringClass();
            return declaringClass != null ? a(declaringClass).d(C5435f.e(cls.getSimpleName())) : C5431b.j(new C5432c(cls.getName()));
        }
        C5432c c5432c = new C5432c(cls.getName());
        return new C5431b(c5432c.e(), C5432c.j(c5432c.f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final String b(Class cls) {
        Intrinsics.d(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return kotlin.text.p.j1(cls.getName(), '.', '/');
            }
            return "L" + kotlin.text.p.j1(cls.getName(), '.', '/') + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals(Constants.LONG)) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException(Rh.C.o("Unsupported primitive type: ", cls));
    }

    public static final List c(Type type) {
        Intrinsics.d(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return CollectionsKt.emptyList();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return al.m.p2(al.m.h2(al.m.k2(C3408c.f45493c, type), C3409d.f45494c));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.c(actualTypeArguments, "actualTypeArguments");
        return ArraysKt.k0(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        Intrinsics.d(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.c(systemClassLoader, "getSystemClassLoader()");
        return systemClassLoader;
    }
}
