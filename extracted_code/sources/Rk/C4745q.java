package rk;

import Rh.C;
import Rj.InterfaceC0848d;
import android.content.Context;
import de.C2959j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import o2.C4479d;
import vf.InterfaceC5061b;
import vf.InterfaceC5062c;
import wl.C5160l;
import wl.u0;
import zk.C5435f;

/* renamed from: rk.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4745q implements InterfaceC5062c, u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54675a;

    /* renamed from: b, reason: collision with root package name */
    public Object f54676b;

    /* renamed from: c, reason: collision with root package name */
    public Object f54677c;

    public /* synthetic */ C4745q(int i10) {
        this.f54675a = i10;
    }

    public void a(String str, Function1 function1) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        LinkedHashMap linkedHashMap = ((ai.n) this.f54677c).f19976a;
        C4744p c4744p = new C4744p(this, str);
        function1.invoke(c4744p);
        String internalName = (String) this.f54676b;
        ArrayList arrayList = c4744p.f54673a;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).getFirst());
        }
        String ret = (String) c4744p.f54674b.getFirst();
        Intrinsics.d(ret, "ret");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('(');
        sb2.append(CollectionsKt.T(arrayList2, "", null, null, sk.q.f54938c, 30));
        sb2.append(')');
        if (ret.length() > 1) {
            ret = C.i(';', "L", ret);
        }
        sb2.append(ret);
        String jvmDescriptor = sb2.toString();
        Intrinsics.d(internalName, "internalName");
        Intrinsics.d(jvmDescriptor, "jvmDescriptor");
        String str2 = internalName + '.' + jvmDescriptor;
        C4747s c4747s = (C4747s) c4744p.f54674b.getSecond();
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((C4747s) ((Pair) it2.next()).getSecond());
        }
        Pair pair = new Pair(str2, new C4739k(c4747s, arrayList3));
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
    }

    @Override // wl.u0
    public KSerializer b(InterfaceC0848d interfaceC0848d) {
        Object putIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f54677c;
        Class A9 = A2.k.A(interfaceC0848d);
        Object obj = concurrentHashMap.get(A9);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(A9, (obj = new C5160l((KSerializer) ((Function1) this.f54676b).invoke(interfaceC0848d))))) != null) {
            obj = putIfAbsent;
        }
        return ((C5160l) obj).f57228a;
    }

    public C2959j c(C5435f name, String str) {
        Intrinsics.d(name, "name");
        String b7 = name.b();
        Intrinsics.c(b7, "name.asString()");
        return new C2959j(this, new sk.p(b7.concat(str)));
    }

    @Override // vf.InterfaceC5062c
    public String getString(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f54676b;
        String str3 = (String) concurrentHashMap.get(str);
        if (str3 != null) {
            return str3;
        }
        String a2 = ((InterfaceC5061b) ((C4479d) this.f54677c).f53358b).a(str, str2);
        if (a2 == null) {
            return str2;
        }
        concurrentHashMap.put(str, a2);
        return a2;
    }

    public String toString() {
        switch (this.f54675a) {
            case 4:
                return "SecurityResourcesReader{mKey=, encrypt=true}";
            default:
                return super.toString();
        }
    }

    public C4745q(Context context, String str) {
        this.f54675a = 4;
        this.f54676b = new ConcurrentHashMap();
        this.f54677c = new C4479d(context, str);
    }

    public /* synthetic */ C4745q(Object obj, Cloneable cloneable, int i10) {
        this.f54675a = i10;
        this.f54676b = obj;
        this.f54677c = cloneable;
    }

    public C4745q(A8.a aVar, HashMap hashMap, HashMap hashMap2) {
        this.f54675a = 1;
        this.f54676b = aVar;
        this.f54677c = hashMap;
    }

    public C4745q(Function1 function1) {
        this.f54675a = 5;
        this.f54676b = function1;
        this.f54677c = new ConcurrentHashMap();
    }

    public C4745q(ai.n nVar, String className) {
        this.f54675a = 0;
        Intrinsics.d(className, "className");
        this.f54677c = nVar;
        this.f54676b = className;
    }
}
