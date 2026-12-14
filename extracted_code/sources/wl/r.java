package wl;

import Rj.InterfaceC0848d;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* loaded from: classes4.dex */
public final class r implements u0, InterfaceC5153h0 {

    /* renamed from: a, reason: collision with root package name */
    public final C5169s f57242a = new C5169s();

    /* renamed from: b, reason: collision with root package name */
    public final kotlin.e f57243b;

    public r(Function1 function1) {
        this.f57243b = function1;
    }

    @Override // wl.InterfaceC5153h0
    public Object a(InterfaceC0848d interfaceC0848d, ArrayList arrayList) {
        int collectionSizeOrDefault;
        Object m66constructorimpl;
        Object obj = this.f57242a.get(A2.k.A(interfaceC0848d));
        Intrinsics.c(obj, "get(...)");
        C5141b0 c5141b0 = (C5141b0) obj;
        Object obj2 = c5141b0.f57193a.get();
        if (obj2 == null) {
            synchronized (c5141b0) {
                obj2 = c5141b0.f57193a.get();
                if (obj2 == null) {
                    obj2 = new C5151g0();
                    c5141b0.f57193a = new SoftReference(obj2);
                }
            }
        }
        C5151g0 c5151g0 = (C5151g0) obj2;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new O((Rj.y) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = c5151g0.f57204a;
        Object obj3 = concurrentHashMap.get(arrayList2);
        if (obj3 == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl((KSerializer) ((Function2) this.f57243b).invoke(interfaceC0848d, arrayList));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            Result m65boximpl = Result.m65boximpl(m66constructorimpl);
            Object putIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, m65boximpl);
            obj3 = putIfAbsent == null ? m65boximpl : putIfAbsent;
        }
        Intrinsics.c(obj3, "getOrPut(...)");
        return ((Result) obj3).getValue();
    }

    @Override // wl.u0
    public KSerializer b(InterfaceC0848d interfaceC0848d) {
        Object obj = this.f57242a.get(A2.k.A(interfaceC0848d));
        Intrinsics.c(obj, "get(...)");
        C5141b0 c5141b0 = (C5141b0) obj;
        Object obj2 = c5141b0.f57193a.get();
        if (obj2 == null) {
            synchronized (c5141b0) {
                obj2 = c5141b0.f57193a.get();
                if (obj2 == null) {
                    obj2 = new C5160l((KSerializer) ((Function1) this.f57243b).invoke(interfaceC0848d));
                    c5141b0.f57193a = new SoftReference(obj2);
                }
            }
        }
        return ((C5160l) obj2).f57228a;
    }

    public r(Function2 function2) {
        this.f57243b = function2;
    }
}
