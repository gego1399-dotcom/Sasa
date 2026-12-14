package Ig;

import Rj.InterfaceC0851g;
import Uj.V;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* loaded from: classes4.dex */
public final class P extends r {
    public final /* synthetic */ int n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final w f7998o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f7999p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f8000q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f8001r;

    public P(InterfaceC0851g interfaceC0851g, ArrayList arrayList, ArrayList arrayList2, w wVar) {
        this.f7999p = interfaceC0851g;
        this.f8000q = arrayList;
        this.f8001r = arrayList2;
        this.f7998o = wVar;
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        switch (this.n) {
            case 0:
                int i10 = reader.i(this.f7998o);
                if (i10 != -1) {
                    return ((Enum[]) this.f8001r)[i10];
                }
                String a2 = reader.a();
                throw new C0533t("Expected one of " + Arrays.asList((String[]) this.f8000q) + " but was " + reader.W0() + " at path " + a2);
            default:
                Intrinsics.d(reader, "reader");
                InterfaceC0851g interfaceC0851g = (InterfaceC0851g) this.f7999p;
                int size = interfaceC0851g.getParameters().size();
                ArrayList arrayList = (ArrayList) this.f8000q;
                int size2 = arrayList.size();
                Object[] objArr = new Object[size2];
                int i11 = 0;
                while (true) {
                    Object obj = Lg.c.f9844a;
                    if (i11 >= size2) {
                        reader.D();
                        while (reader.hasNext()) {
                            int h6 = reader.h(this.f7998o);
                            if (h6 == -1) {
                                reader.j();
                                reader.N();
                            } else {
                                Lg.a aVar = (Lg.a) ((ArrayList) this.f8001r).get(h6);
                                int i12 = aVar.f9841e;
                                Rj.u uVar = aVar.f9839c;
                                if (objArr[i12] != obj) {
                                    throw new C0533t("Multiple values for '" + uVar.getName() + "' at " + reader.a());
                                }
                                Object fromJson = aVar.f9838b.fromJson(reader);
                                objArr[i12] = fromJson;
                                if (fromJson == null && !uVar.getReturnType().a()) {
                                    throw Kg.f.m(uVar.getName(), aVar.f9837a, reader);
                                }
                            }
                        }
                        reader.F();
                        boolean z5 = arrayList.size() == size;
                        for (int i13 = 0; i13 < size; i13++) {
                            if (objArr[i13] == obj) {
                                if (((V) ((Rj.o) interfaceC0851g.getParameters().get(i13))).l()) {
                                    z5 = false;
                                } else {
                                    if (!((V) ((Rj.o) interfaceC0851g.getParameters().get(i13))).k().f16355a.y()) {
                                        String name = ((V) ((Rj.o) interfaceC0851g.getParameters().get(i13))).getName();
                                        Lg.a aVar2 = (Lg.a) arrayList.get(i13);
                                        throw Kg.f.g(name, aVar2 != null ? aVar2.f9837a : null, reader);
                                    }
                                    objArr[i13] = null;
                                }
                            }
                        }
                        Object call = z5 ? interfaceC0851g.call(Arrays.copyOf(objArr, size2)) : interfaceC0851g.callBy(new Lg.b(interfaceC0851g.getParameters(), objArr));
                        int size3 = arrayList.size();
                        while (size < size3) {
                            Object obj2 = arrayList.get(size);
                            Intrinsics.checkNotNull(obj2);
                            Lg.a aVar3 = (Lg.a) obj2;
                            Object obj3 = objArr[size];
                            if (obj3 != obj) {
                                ((Rj.l) aVar3.f9839c).c(call, obj3);
                            } else {
                                aVar3.getClass();
                            }
                            size++;
                        }
                        return call;
                    }
                    objArr[i11] = obj;
                    i11++;
                }
                break;
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        switch (this.n) {
            case 0:
                writer.p(((String[]) this.f8000q)[((Enum) obj).ordinal()]);
                return;
            default:
                Intrinsics.d(writer, "writer");
                if (obj == null) {
                    throw new NullPointerException("value == null");
                }
                writer.b();
                Iterator it = ((ArrayList) this.f8000q).iterator();
                while (it.hasNext()) {
                    Lg.a aVar = (Lg.a) it.next();
                    if (aVar != null) {
                        writer.g(aVar.f9837a);
                        aVar.f9838b.toJson(writer, aVar.f9839c.get(obj));
                    }
                }
                writer.e();
                return;
        }
    }

    public final String toString() {
        switch (this.n) {
            case 0:
                return "JsonAdapter(" + ((Class) this.f7999p).getName() + ")";
            default:
                return "KotlinJsonAdapter(" + ((InterfaceC0851g) this.f7999p).getReturnType() + ')';
        }
    }

    public P(Class cls) {
        int i10 = 0;
        this.f7999p = cls;
        try {
            Enum[] enumArr = (Enum[]) cls.getEnumConstants();
            this.f8001r = enumArr;
            this.f8000q = new String[enumArr.length];
            while (true) {
                Enum[] enumArr2 = (Enum[]) this.f8001r;
                if (i10 < enumArr2.length) {
                    String name = enumArr2[i10].name();
                    String[] strArr = (String[]) this.f8000q;
                    Field field = cls.getField(name);
                    Set set = Kg.f.f9236a;
                    InterfaceC0529o interfaceC0529o = (InterfaceC0529o) field.getAnnotation(InterfaceC0529o.class);
                    if (interfaceC0529o != null) {
                        String name2 = interfaceC0529o.name();
                        if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(name2)) {
                            name = name2;
                        }
                    }
                    strArr[i10] = name;
                    i10++;
                } else {
                    this.f7998o = w.a((String[]) this.f8000q);
                    return;
                }
            }
        } catch (NoSuchFieldException e10) {
            throw new AssertionError("Missing field in ".concat(cls.getName()), e10);
        }
    }
}
