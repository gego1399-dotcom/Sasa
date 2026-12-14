package Uj;

import Ak.AbstractC0117n;
import Qk.AbstractC0744z;
import Rj.InterfaceC0847c;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1206y;
import bk.InterfaceC1529a;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import fk.C3317a;
import gk.AbstractC3410e;
import gk.C3411f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import uk.C5005y;
import wk.AbstractC5122a;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class A0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C5432c f16243a = new C5432c("kotlin.jvm.JvmStatic");

    public static final AbstractC0961s a(InterfaceC0847c interfaceC0847c) {
        AbstractC0961s abstractC0961s = interfaceC0847c instanceof AbstractC0961s ? (AbstractC0961s) interfaceC0847c : null;
        if (abstractC0961s != null) {
            return abstractC0961s;
        }
        H b7 = b(interfaceC0847c);
        return b7 != null ? b7 : c(interfaceC0847c);
    }

    public static final H b(Object obj) {
        H h6 = obj instanceof H ? (H) obj : null;
        if (h6 != null) {
            return h6;
        }
        kotlin.jvm.internal.h hVar = obj instanceof kotlin.jvm.internal.h ? (kotlin.jvm.internal.h) obj : null;
        InterfaceC0847c compute = hVar != null ? hVar.compute() : null;
        if (compute instanceof H) {
            return (H) compute;
        }
        return null;
    }

    public static final l0 c(Object obj) {
        l0 l0Var = obj instanceof l0 ? (l0) obj : null;
        if (l0Var != null) {
            return l0Var;
        }
        kotlin.jvm.internal.r rVar = obj instanceof kotlin.jvm.internal.r ? (kotlin.jvm.internal.r) obj : null;
        InterfaceC0847c compute = rVar != null ? rVar.compute() : null;
        if (compute instanceof l0) {
            return (l0) compute;
        }
        return null;
    }

    public static final ArrayList d(InterfaceC1529a interfaceC1529a) {
        List h6;
        Intrinsics.d(interfaceC1529a, "<this>");
        InterfaceC1536h annotations = interfaceC1529a.getAnnotations();
        ArrayList arrayList = new ArrayList();
        Iterator it = annotations.iterator();
        while (true) {
            Annotation annotation = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1530b interfaceC1530b = (InterfaceC1530b) it.next();
            InterfaceC1170N b7 = interfaceC1530b.b();
            if (b7 instanceof C3317a) {
                annotation = ((C3317a) b7).f44778a;
            } else if (b7 instanceof fk.g) {
                gk.v vVar = ((fk.g) b7).f44787a;
                C3411f c3411f = vVar instanceof C3411f ? (C3411f) vVar : null;
                if (c3411f != null) {
                    annotation = c3411f.f45499a;
                }
            } else {
                annotation = k(interfaceC1530b);
            }
            if (annotation != null) {
                arrayList.add(annotation);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(A2.k.A(A2.k.r((Annotation) it2.next())).getSimpleName(), "Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Annotation annotation2 = (Annotation) it3.next();
                        Class A9 = A2.k.A(A2.k.r(annotation2));
                        if (!Intrinsics.areEqual(A9.getSimpleName(), "Container") || A9.getAnnotation(kotlin.jvm.internal.y.class) == null) {
                            h6 = kotlin.collections.o.h(annotation2);
                        } else {
                            Object invoke = A9.getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.VALUE, null).invoke(annotation2, null);
                            Intrinsics.b(invoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            h6 = ArraysKt.o((Annotation[]) invoke);
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList2, h6);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }

    public static final Class e(Class cls) {
        Intrinsics.d(cls, "<this>");
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static final Object f(Type type) {
        if (!(type instanceof Class) || !((Class) type).isPrimitive()) {
            return null;
        }
        if (Intrinsics.areEqual(type, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.areEqual(type, Character.TYPE)) {
            return (char) 0;
        }
        if (Intrinsics.areEqual(type, Byte.TYPE)) {
            return (byte) 0;
        }
        if (Intrinsics.areEqual(type, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.areEqual(type, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.areEqual(type, Float.TYPE)) {
            return Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        }
        if (Intrinsics.areEqual(type, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.areEqual(type, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.areEqual(type, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final InterfaceC1183b g(Class moduleAnchor, AbstractC0117n proto, InterfaceC5126e nameResolver, I3.k typeTable, AbstractC5122a metadataVersion, Function2 function2) {
        List list;
        Intrinsics.d(moduleAnchor, "moduleAnchor");
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        Intrinsics.d(metadataVersion, "metadataVersion");
        fk.f a2 = s0.a(moduleAnchor);
        if (proto instanceof C5005y) {
            list = ((C5005y) proto).f56430i;
        } else {
            if (!(proto instanceof uk.G)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((uk.G) proto).f56009i;
        }
        List typeParameters = list;
        Mk.i iVar = a2.f44785a;
        InterfaceC1206y interfaceC1206y = iVar.f10373b;
        C5127f c5127f = C5127f.f57126a;
        Intrinsics.c(typeParameters, "typeParameters");
        return (InterfaceC1183b) function2.invoke(new Mk.s(new B9.g(iVar, nameResolver, interfaceC1206y, typeTable, c5127f, metadataVersion, (Ok.k) null, (Mk.C) null, typeParameters)), proto);
    }

    public static final dk.u h(InterfaceC1184c interfaceC1184c) {
        Intrinsics.d(interfaceC1184c, "<this>");
        if (interfaceC1184c.x0() == null) {
            return null;
        }
        InterfaceC1191j j10 = interfaceC1184c.j();
        Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC1186e) j10).s2();
    }

    public static final boolean i(n0 n0Var) {
        AbstractC0744z abstractC0744z = n0Var.f16355a;
        return abstractC0744z != null && Ck.h.c(abstractC0744z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class j(ClassLoader classLoader, C5431b c5431b, int i10) {
        String str = Zj.d.f19336a;
        C5434e i11 = c5431b.b().i();
        Intrinsics.c(i11, "kotlinClassId.asSingleFqName().toUnsafe()");
        C5431b f6 = Zj.d.f(i11);
        if (f6 != null) {
            c5431b = f6;
        }
        String b7 = c5431b.g().b();
        String b8 = c5431b.h().b();
        if (Intrinsics.areEqual(b7, "kotlin")) {
            switch (b8.hashCode()) {
                case -901856463:
                    if (b8.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (b8.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (b8.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (b8.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (b8.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (b8.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (b8.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (b8.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (b8.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i12 = 0; i12 < i10; i12++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (b7.length() > 0) {
            sb2.append(b7.concat("."));
        }
        sb2.append(kotlin.text.p.j1(b8, '.', '$'));
        if (i10 > 0) {
            sb2.append(";");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        return com.bumptech.glide.c.P(sb3, classLoader);
    }

    public static final Annotation k(InterfaceC1530b interfaceC1530b) {
        int collectionSizeOrDefault;
        InterfaceC1186e d7 = Gk.e.d(interfaceC1530b);
        Class l10 = d7 != null ? l(d7) : null;
        if (l10 == null) {
            l10 = null;
        }
        if (l10 == null) {
            return null;
        }
        Set<Map.Entry> entrySet = interfaceC1530b.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            C5435f c5435f = (C5435f) entry.getKey();
            Ek.g gVar = (Ek.g) entry.getValue();
            ClassLoader classLoader = l10.getClassLoader();
            Intrinsics.c(classLoader, "annotationClass.classLoader");
            Object n = n(gVar, classLoader);
            Pair pair = n != null ? new Pair(c5435f.b(), n) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map x10 = kotlin.collections.y.x(arrayList);
        Set keySet = x10.keySet();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(l10.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) io.sentry.config.a.z(l10, x10, arrayList2);
    }

    public static final Class l(InterfaceC1186e interfaceC1186e) {
        Intrinsics.d(interfaceC1186e, "<this>");
        InterfaceC1170N source = interfaceC1186e.b();
        Intrinsics.c(source, "source");
        if (source instanceof sk.o) {
            return ((sk.o) source).f54936a.f44780a;
        }
        if (source instanceof fk.g) {
            gk.v vVar = ((fk.g) source).f44787a;
            Intrinsics.b(vVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((gk.r) vVar).f45513a;
        }
        C5431b f6 = Gk.e.f(interfaceC1186e);
        if (f6 == null) {
            return null;
        }
        return j(AbstractC3410e.d(interfaceC1186e.getClass()), f6, 0);
    }

    public static final Rj.D m(C1195n c1195n) {
        if (Intrinsics.areEqual(c1195n, AbstractC1196o.f20042e)) {
            return Rj.D.f14562a;
        }
        if (Intrinsics.areEqual(c1195n, AbstractC1196o.f20040c)) {
            return Rj.D.f14563b;
        }
        if (Intrinsics.areEqual(c1195n, AbstractC1196o.f20041d)) {
            return Rj.D.f14564c;
        }
        if (Intrinsics.areEqual(c1195n, AbstractC1196o.f20038a) ? true : Intrinsics.areEqual(c1195n, AbstractC1196o.f20039b)) {
            return Rj.D.f14565d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object n(Ek.g gVar, ClassLoader classLoader) {
        AbstractC0744z abstractC0744z;
        int collectionSizeOrDefault;
        Class j10;
        if (gVar instanceof Ek.a) {
            return k((InterfaceC1530b) ((Ek.a) gVar).f4298a);
        }
        int i10 = 0;
        if (gVar instanceof Ek.b) {
            Ek.b bVar = (Ek.b) gVar;
            Ek.x xVar = bVar instanceof Ek.x ? (Ek.x) bVar : null;
            if (xVar != null && (abstractC0744z = xVar.f4307c) != null) {
                Object obj = bVar.f4298a;
                Iterable iterable = (Iterable) obj;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(n((Ek.g) it.next(), classLoader));
                }
                C5435f c5435f = Xj.h.f18399e;
                InterfaceC1188g j11 = abstractC0744z.x().j();
                Xj.j q5 = j11 == null ? null : Xj.h.q(j11);
                switch (q5 == null ? -1 : z0.f16407a[q5.ordinal()]) {
                    case -1:
                        if (!Xj.h.x(abstractC0744z)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC0744z).toString());
                        }
                        AbstractC0744z b7 = ((Qk.U) CollectionsKt.r0(abstractC0744z.t())).b();
                        Intrinsics.c(b7, "type.arguments.single().type");
                        InterfaceC1188g j12 = b7.x().j();
                        InterfaceC1186e interfaceC1186e = j12 instanceof InterfaceC1186e ? (InterfaceC1186e) j12 : null;
                        if (interfaceC1186e == null) {
                            throw new IllegalStateException(("Not a class type: " + b7).toString());
                        }
                        if (Xj.h.G(b7)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i10 < size) {
                                Object obj2 = arrayList.get(i10);
                                Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                                strArr[i10] = obj2;
                                i10++;
                            }
                            return strArr;
                        }
                        if (Xj.h.b(interfaceC1186e, Xj.m.f18440P)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i10 < size2) {
                                Object obj3 = arrayList.get(i10);
                                Intrinsics.b(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i10] = obj3;
                                i10++;
                            }
                            return clsArr;
                        }
                        C5431b f6 = Gk.e.f(interfaceC1186e);
                        if (f6 != null && (j10 = j(classLoader, f6, 0)) != null) {
                            Object newInstance = Array.newInstance((Class<?>) j10, ((List) obj).size());
                            Intrinsics.b(newInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                            Object[] objArr = (Object[]) newInstance;
                            int size3 = arrayList.size();
                            while (i10 < size3) {
                                objArr[i10] = arrayList.get(i10);
                                i10++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i10 < size4) {
                            Object obj4 = arrayList.get(i10);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i10] = ((Boolean) obj4).booleanValue();
                            i10++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i10 < size5) {
                            Object obj5 = arrayList.get(i10);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i10] = ((Character) obj5).charValue();
                            i10++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i10 < size6) {
                            Object obj6 = arrayList.get(i10);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i10] = ((Byte) obj6).byteValue();
                            i10++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i10 < size7) {
                            Object obj7 = arrayList.get(i10);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i10] = ((Short) obj7).shortValue();
                            i10++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i10 < size8) {
                            Object obj8 = arrayList.get(i10);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i10] = ((Integer) obj8).intValue();
                            i10++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i10 < size9) {
                            Object obj9 = arrayList.get(i10);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i10] = ((Float) obj9).floatValue();
                            i10++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i10 < size10) {
                            Object obj10 = arrayList.get(i10);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i10] = ((Long) obj10).longValue();
                            i10++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i10 < size11) {
                            Object obj11 = arrayList.get(i10);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i10] = ((Double) obj11).doubleValue();
                            i10++;
                        }
                        return dArr;
                }
            }
        } else if (gVar instanceof Ek.i) {
            Pair pair = (Pair) ((Ek.i) gVar).f4298a;
            C5431b c5431b = (C5431b) pair.f50799a;
            C5435f c5435f2 = (C5435f) pair.f50800b;
            Class j13 = j(classLoader, c5431b, 0);
            if (j13 != null) {
                return Enum.valueOf(j13, c5435f2.b());
            }
        } else if (gVar instanceof Ek.s) {
            Ek.r rVar = (Ek.r) ((Ek.s) gVar).f4298a;
            if (rVar instanceof Ek.q) {
                Ek.f fVar = ((Ek.q) rVar).f4306a;
                return j(classLoader, fVar.f4296a, fVar.f4297b);
            }
            if (!(rVar instanceof Ek.p)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1188g j14 = ((Ek.p) rVar).f4305a.x().j();
            InterfaceC1186e interfaceC1186e2 = j14 instanceof InterfaceC1186e ? (InterfaceC1186e) j14 : null;
            if (interfaceC1186e2 != null) {
                return l(interfaceC1186e2);
            }
        } else {
            if (!(gVar instanceof Ek.j ? true : gVar instanceof Ek.u)) {
                return gVar.b();
            }
        }
        return null;
    }
}
