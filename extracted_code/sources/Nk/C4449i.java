package nk;

import A.C0038g;
import A0.N;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.Q;
import Qk.U;
import Qk.e0;
import S0.AbstractC0882q;
import S0.H0;
import S0.M;
import ak.InterfaceC1173Q;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.node.LayoutNode;
import com.google.common.util.concurrent.ListenableFuture;
import de.C2959j;
import dk.S;
import fk.C3317a;
import gk.AbstractC3410e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mi.AbstractC4307q;
import mk.C4327a;
import o2.C4479d;
import ok.C4536a;
import ok.C4539d;
import ok.C4541f;
import q1.InterfaceC4633e;
import rk.C4729a;
import rk.C4745q;
import rk.C4746r;
import sk.C4805a;
import y.AbstractC5257O;
import y.C5249G;
import y.C5253K;
import zk.AbstractC5437h;
import zk.C5435f;

/* renamed from: nk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4449i extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53237c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f53238d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4449i(int i10, Object obj) {
        super(1);
        this.f53237c = i10;
        this.f53238d = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        C4729a c4729a;
        AbstractC0738t g8;
        AbstractC0738t g9;
        switch (this.f53237c) {
            case 0:
                Intrinsics.d((Rk.f) obj, "it");
                j jVar = (j) this.f53238d;
                return new o(jVar.f53242j, jVar, jVar.f53240h, jVar.f53241i != null, jVar.f53247q);
            case 1:
                Rk.f kotlinTypeRefiner = (Rk.f) obj;
                Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
                InterfaceC1186e interfaceC1186e = (InterfaceC1186e) this.f53238d;
                if (interfaceC1186e == null) {
                    interfaceC1186e = null;
                }
                if (interfaceC1186e != null) {
                    Gk.e.f(interfaceC1186e);
                }
                return null;
            case 2:
                C4729a it = (C4729a) obj;
                Intrinsics.d(it, "it");
                jk.y yVar = it.f54642b;
                Tk.c cVar = it.f54641a;
                C4746r c4746r = (C4746r) this.f53238d;
                if (c4746r.f54682e) {
                    if (((cVar == null || (g9 = Rk.g.g(cVar)) == null || !(g9 instanceof C4541f)) ? null : (C4541f) g9) != null) {
                        return null;
                    }
                }
                if (cVar == null) {
                    return null;
                }
                Qk.F h6 = Rk.g.h(cVar);
                if (h6 == null && ((g8 = Rk.g.g(cVar)) == null || (h6 = Rk.g.N(g8)) == null)) {
                    h6 = Rk.g.h(cVar);
                    Intrinsics.checkNotNull(h6);
                }
                Q W5 = Rk.g.W(h6);
                if (W5 == null) {
                    return null;
                }
                List parameters = W5.getParameters();
                Intrinsics.c(parameters, "this.parameters");
                List list = parameters;
                if (!(cVar instanceof AbstractC0744z)) {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(cVar);
                    sb2.append(", ");
                    throw new IllegalArgumentException(AbstractC4307q.g(kotlin.jvm.internal.w.f50902a, cVar.getClass(), sb2).toString());
                }
                List t9 = ((AbstractC0744z) cVar).t();
                Iterator it2 = list.iterator();
                Iterator it3 = t9.iterator();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(t9, 10);
                ArrayList arrayList = new ArrayList(Math.min(collectionSizeOrDefault, collectionSizeOrDefault2));
                while (it2.hasNext() && it3.hasNext()) {
                    Object next = it2.next();
                    U u = (U) it3.next();
                    InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) next;
                    if (Rk.g.K(u)) {
                        c4729a = new C4729a(null, yVar, interfaceC1173Q);
                    } else {
                        e0 r5 = Rk.g.r(u);
                        c4729a = new C4729a(r5, ((C4327a) c4746r.f54680c.f9360b).f52095q.b(yVar, r5.getAnnotations()), interfaceC1173Q);
                    }
                    arrayList.add(c4729a);
                }
                return arrayList;
            case 3:
                InterfaceC1184c it4 = (InterfaceC1184c) obj;
                Intrinsics.d(it4, "it");
                AbstractC0744z type = ((S) it4.o0().get(((S) this.f53238d).f42811f)).getType();
                Intrinsics.c(type, "it.valueParameters[p.index].type");
                return type;
            case 4:
                fk.c kotlinClass = (fk.c) obj;
                Intrinsics.d(kotlinClass, "kotlinClass");
                A8.a aVar = (A8.a) this.f53238d;
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                C4745q c4745q = new C4745q(aVar, hashMap, hashMap2);
                Class klass = kotlinClass.f44780a;
                Intrinsics.d(klass, "klass");
                Method[] declaredMethods = klass.getDeclaredMethods();
                Intrinsics.c(declaredMethods, "klass.declaredMethods");
                int length = declaredMethods.length;
                int i10 = 0;
                while (true) {
                    String str = "annotations";
                    if (i10 >= length) {
                        Class cls = klass;
                        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                        Intrinsics.c(declaredConstructors, "klass.declaredConstructors");
                        int length2 = declaredConstructors.length;
                        int i11 = 0;
                        while (i11 < length2) {
                            Constructor<?> constructor = declaredConstructors[i11];
                            C5435f c5435f = AbstractC5437h.f59222e;
                            Intrinsics.c(constructor, "constructor");
                            StringBuilder sb3 = new StringBuilder("(");
                            Constructor<?>[] constructorArr = declaredConstructors;
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            int i12 = length2;
                            Intrinsics.c(parameterTypes, "constructor.parameterTypes");
                            int length3 = parameterTypes.length;
                            int i13 = 0;
                            while (i13 < length3) {
                                int i14 = i13;
                                Class<?> parameterType = parameterTypes[i14];
                                Intrinsics.c(parameterType, "parameterType");
                                sb3.append(AbstractC3410e.b(parameterType));
                                i13 = i14 + 1;
                            }
                            sb3.append(")V");
                            String sb4 = sb3.toString();
                            Intrinsics.c(sb4, "sb.toString()");
                            C2959j c2 = c4745q.c(c5435f, sb4);
                            Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                            Intrinsics.c(declaredAnnotations, "constructor.declaredAnnotations");
                            int length4 = declaredAnnotations.length;
                            int i15 = 0;
                            while (i15 < length4) {
                                Annotation[] annotationArr = declaredAnnotations;
                                Annotation annotation = annotationArr[i15];
                                Intrinsics.c(annotation, "annotation");
                                android.support.v4.media.session.a.C(c2, annotation);
                                i15++;
                                declaredAnnotations = annotationArr;
                            }
                            Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                            Intrinsics.c(parameterAnnotations, "parameterAnnotations");
                            if (parameterAnnotations.length != 0) {
                                int length5 = constructor.getParameterTypes().length - parameterAnnotations.length;
                                int length6 = parameterAnnotations.length;
                                int i16 = 0;
                                while (i16 < length6) {
                                    Annotation[][] annotationArr2 = parameterAnnotations;
                                    Annotation[] annotationArr3 = annotationArr2[i16];
                                    Intrinsics.c(annotationArr3, str);
                                    int i17 = i11;
                                    int length7 = annotationArr3.length;
                                    int i18 = 0;
                                    while (i18 < length7) {
                                        int i19 = i18;
                                        Annotation annotation2 = annotationArr3[i19];
                                        int i20 = length7;
                                        Class A9 = A2.k.A(A2.k.r(annotation2));
                                        int i21 = length5;
                                        int i22 = length6;
                                        String str2 = str;
                                        B9.q M8 = c2.M(i16 + i21, AbstractC3410e.a(A9), new C3317a(annotation2));
                                        if (M8 != null) {
                                            android.support.v4.media.session.a.D(M8, annotation2, A9);
                                        }
                                        i18 = i19 + 1;
                                        length5 = i21;
                                        length7 = i20;
                                        length6 = i22;
                                        str = str2;
                                    }
                                    i16++;
                                    parameterAnnotations = annotationArr2;
                                    i11 = i17;
                                }
                            }
                            int i23 = i11;
                            String str3 = str;
                            c2.b();
                            i11 = i23 + 1;
                            declaredConstructors = constructorArr;
                            length2 = i12;
                            str = str3;
                        }
                        Field[] declaredFields = cls.getDeclaredFields();
                        Intrinsics.c(declaredFields, "klass.declaredFields");
                        int length8 = declaredFields.length;
                        int i24 = 0;
                        while (i24 < length8) {
                            Field field = declaredFields[i24];
                            C5435f e10 = C5435f.e(field.getName());
                            Class<?> type2 = field.getType();
                            Intrinsics.c(type2, "field.type");
                            String desc = AbstractC3410e.b(type2);
                            Intrinsics.d(desc, "desc");
                            String b7 = e10.b();
                            Intrinsics.c(b7, "name.asString()");
                            sk.p pVar = new sk.p(b7 + '#' + desc);
                            ArrayList arrayList2 = new ArrayList();
                            Annotation[] declaredAnnotations2 = field.getDeclaredAnnotations();
                            Intrinsics.c(declaredAnnotations2, "field.declaredAnnotations");
                            int length9 = declaredAnnotations2.length;
                            int i25 = 0;
                            while (i25 < length9) {
                                Annotation annotation3 = declaredAnnotations2[i25];
                                Intrinsics.c(annotation3, "annotation");
                                Class A10 = A2.k.A(A2.k.r(annotation3));
                                Field[] fieldArr = declaredFields;
                                int i26 = length8;
                                int i27 = i24;
                                B9.q L10 = ((A8.a) c4745q.f54676b).L(AbstractC3410e.a(A10), new C3317a(annotation3), arrayList2);
                                if (L10 != null) {
                                    android.support.v4.media.session.a.D(L10, annotation3, A10);
                                }
                                i25++;
                                declaredFields = fieldArr;
                                length8 = i26;
                                i24 = i27;
                            }
                            Field[] fieldArr2 = declaredFields;
                            int i28 = length8;
                            int i29 = i24;
                            if (!arrayList2.isEmpty()) {
                                ((HashMap) c4745q.f54677c).put(pVar, arrayList2);
                            }
                            i24 = i29 + 1;
                            declaredFields = fieldArr2;
                            length8 = i28;
                        }
                        return new C4805a(hashMap, hashMap2, hashMap3);
                    }
                    Method method = declaredMethods[i10];
                    C5435f e11 = C5435f.e(method.getName());
                    Class cls2 = klass;
                    StringBuilder sb5 = new StringBuilder("(");
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    Method[] methodArr = declaredMethods;
                    Intrinsics.c(parameterTypes2, "method.parameterTypes");
                    int length10 = parameterTypes2.length;
                    int i30 = length;
                    int i31 = 0;
                    while (i31 < length10) {
                        int i32 = length10;
                        Class<?> parameterType2 = parameterTypes2[i31];
                        Intrinsics.c(parameterType2, "parameterType");
                        sb5.append(AbstractC3410e.b(parameterType2));
                        i31++;
                        length10 = i32;
                    }
                    sb5.append(")");
                    Class<?> returnType = method.getReturnType();
                    Intrinsics.c(returnType, "method.returnType");
                    sb5.append(AbstractC3410e.b(returnType));
                    String sb6 = sb5.toString();
                    Intrinsics.c(sb6, "sb.toString()");
                    C2959j c4 = c4745q.c(e11, sb6);
                    Annotation[] declaredAnnotations3 = method.getDeclaredAnnotations();
                    Intrinsics.c(declaredAnnotations3, "method.declaredAnnotations");
                    for (Annotation annotation4 : declaredAnnotations3) {
                        Intrinsics.c(annotation4, "annotation");
                        android.support.v4.media.session.a.C(c4, annotation4);
                    }
                    Annotation[][] parameterAnnotations2 = method.getParameterAnnotations();
                    Intrinsics.c(parameterAnnotations2, "method.parameterAnnotations");
                    Annotation[][] annotationArr4 = parameterAnnotations2;
                    int length11 = annotationArr4.length;
                    for (int i33 = 0; i33 < length11; i33++) {
                        Annotation[] annotations = annotationArr4[i33];
                        Intrinsics.c(annotations, "annotations");
                        int length12 = annotations.length;
                        int i34 = 0;
                        while (i34 < length12) {
                            Annotation annotation5 = annotations[i34];
                            Class A11 = A2.k.A(A2.k.r(annotation5));
                            Annotation[][] annotationArr5 = annotationArr4;
                            int i35 = length11;
                            B9.q M10 = c4.M(i33, AbstractC3410e.a(A11), new C3317a(annotation5));
                            if (M10 != null) {
                                android.support.v4.media.session.a.D(M10, annotation5, A11);
                            }
                            i34++;
                            annotationArr4 = annotationArr5;
                            length11 = i35;
                        }
                    }
                    c4.b();
                    i10++;
                    klass = cls2;
                    declaredMethods = methodArr;
                    length = i30;
                }
            case 5:
                ((LayoutNode) this.f53238d).e0((InterfaceC4633e) obj);
                return Unit.INSTANCE;
            case 6:
                ((ListenableFuture) this.f53238d).cancel(false);
                return Unit.INSTANCE;
            case 7:
                w0.f fVar = (w0.f) obj;
                if (!fVar.f54998a.n) {
                    return H0.f14654b;
                }
                w0.f fVar2 = fVar.f56915p;
                if (fVar2 != null) {
                    C4449i c4449i = new C4449i(7, (C4479d) this.f53238d);
                    if (c4449i.invoke(fVar2) == H0.f14653a) {
                        AbstractC0882q.t(fVar2, c4449i);
                    }
                }
                fVar.f56915p = null;
                fVar.f56914o = null;
                return H0.f14653a;
            case 8:
                M m = (M) obj;
                ((C0038g) this.f53238d).invoke(m);
                m.a();
                return Unit.INSTANCE;
            case 9:
                N n = (N) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.f53238d;
                n.i(n.getDensity() * shadowGraphicsLayerElement.f20879a);
                n.j(shadowGraphicsLayerElement.f20880b);
                n.c(shadowGraphicsLayerElement.f20881c);
                n.b(shadowGraphicsLayerElement.f20882d);
                n.o(shadowGraphicsLayerElement.f20883e);
                return Unit.INSTANCE;
            case 10:
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService").setPackage((String) obj);
                Intrinsics.c(intent, "Intent(CustomTabsService…          .setPackage(it)");
                return Boolean.valueOf(((PackageManager) this.f53238d).resolveService(intent, 0) != null);
            case 11:
                return obj == ((AbstractC5257O) this.f53238d) ? "(this)" : String.valueOf(obj);
            case 12:
                return obj == ((C5249G) this.f53238d) ? "(this)" : String.valueOf(obj);
            default:
                return obj == ((C5253K) this.f53238d) ? "(this)" : String.valueOf(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4449i(InterfaceC1186e interfaceC1186e, C4539d c4539d, Qk.F f6, C4536a c4536a) {
        super(1);
        this.f53237c = 1;
        this.f53238d = interfaceC1186e;
    }
}
