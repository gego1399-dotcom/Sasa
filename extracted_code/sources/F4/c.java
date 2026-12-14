package F4;

import Rj.InterfaceC0848d;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4946a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4947b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4948c;

    public /* synthetic */ c(Fa.f fVar, Runnable runnable, int i10) {
        this.f4946a = i10;
        this.f4948c = fVar;
        this.f4947b = runnable;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.f4946a) {
            case 0:
                K4.b bVar = (K4.b) this.f4948c;
                Intrinsics.d(obj, "obj");
                Intrinsics.d(method, "method");
                if (Intrinsics.areEqual(method.getName(), "accept") && objArr != null && objArr.length == 1) {
                    InterfaceC0848d interfaceC0848d = (InterfaceC0848d) this.f4947b;
                    Object obj2 = objArr[0];
                    Intrinsics.d(interfaceC0848d, "<this>");
                    if (interfaceC0848d.t(obj2)) {
                        Intrinsics.b(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
                        bVar.invoke(obj2);
                        return Unit.INSTANCE;
                    }
                    throw new ClassCastException("Value cannot be cast to " + interfaceC0848d.u());
                }
                if (Intrinsics.areEqual(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(obj == objArr[0]);
                }
                if (Intrinsics.areEqual(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                    return Integer.valueOf(bVar.hashCode());
                }
                if (Intrinsics.areEqual(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                    return bVar.toString();
                }
                throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
            case 1:
                Intrinsics.d(obj, "proxy");
                Intrinsics.d(method, "method");
                if (Intrinsics.areEqual(method.getName(), "onPurchaseHistoryResponse")) {
                    Object obj3 = objArr == null ? null : objArr[1];
                    if (obj3 != null && (obj3 instanceof List)) {
                        Fa.f fVar = (Fa.f) this.f4948c;
                        Iterator it = ((List) obj3).iterator();
                        while (it.hasNext()) {
                            try {
                                Object I10 = Vb.c.I(fVar.f5076g, it.next(), fVar.n, new Object[0]);
                                String str = I10 instanceof String ? (String) I10 : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    jSONObject.put("packageName", fVar.f5070a.getPackageName());
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        fVar.f5085r.add(skuID);
                                        ConcurrentHashMap concurrentHashMap = Fa.f.f5068w;
                                        Intrinsics.c(skuID, "skuID");
                                        concurrentHashMap.put(skuID, jSONObject);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        ((Aa.c) this.f4947b).run();
                    }
                }
                return null;
            default:
                Intrinsics.d(obj, "proxy");
                Intrinsics.d(method, "m");
                if (Intrinsics.areEqual(method.getName(), "onSkuDetailsResponse")) {
                    Object obj4 = objArr == null ? null : objArr[1];
                    if (obj4 != null && (obj4 instanceof List)) {
                        for (Object obj5 : (List) obj4) {
                            try {
                                Fa.f fVar2 = (Fa.f) this.f4948c;
                                Object I11 = Vb.c.I(fVar2.f5075f, obj5, fVar2.m, new Object[0]);
                                String str2 = I11 instanceof String ? (String) I11 : null;
                                if (str2 != null) {
                                    JSONObject jSONObject2 = new JSONObject(str2);
                                    if (jSONObject2.has("productId")) {
                                        String skuID2 = jSONObject2.getString("productId");
                                        ConcurrentHashMap concurrentHashMap2 = Fa.f.f5069x;
                                        Intrinsics.c(skuID2, "skuID");
                                        concurrentHashMap2.put(skuID2, jSONObject2);
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        }
                        ((Runnable) this.f4947b).run();
                    }
                }
                return null;
        }
    }

    public c(InterfaceC0848d clazz, K4.b bVar) {
        this.f4946a = 0;
        Intrinsics.d(clazz, "clazz");
        this.f4947b = clazz;
        this.f4948c = bVar;
    }
}
