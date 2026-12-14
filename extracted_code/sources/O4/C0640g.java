package O4;

import P4.C0692k;
import Rj.InterfaceC0848d;
import android.util.Log;
import j4.AbstractC3920a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: O4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0640g {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11127a;

    public C0640g(int i10) {
        switch (i10) {
            case 1:
                this.f11127a = new LinkedHashMap();
                break;
            case 2:
                this.f11127a = new LinkedHashMap();
                break;
            case 3:
                this.f11127a = new LinkedHashMap();
                break;
            case 4:
                this.f11127a = new LinkedHashMap();
                break;
            case 5:
                this.f11127a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f11127a = new LinkedHashMap();
                break;
        }
    }

    public void a(k3.j jVar) {
        long[] jArr = jVar.f50467e;
        if (jArr.length > 0) {
            Long valueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.f11127a;
            if (linkedHashMap.containsKey(valueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(jVar.f50467e[0]), jVar);
        }
    }

    public void b(AbstractC3920a migration) {
        Intrinsics.d(migration, "migration");
        int i10 = migration.startVersion;
        int i11 = migration.endVersion;
        Integer valueOf = Integer.valueOf(i10);
        LinkedHashMap linkedHashMap = this.f11127a;
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            obj = new TreeMap();
            linkedHashMap.put(valueOf, obj);
        }
        TreeMap treeMap = (TreeMap) obj;
        if (treeMap.containsKey(Integer.valueOf(i11))) {
            Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i11)) + " with " + migration);
        }
        treeMap.put(Integer.valueOf(i11), migration);
    }

    public void c(HashMap values) {
        Intrinsics.d(values, "values");
        for (Map.Entry entry : values.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            Intrinsics.d(key, "key");
            if (value == null) {
                value = null;
            } else {
                Class<?> cls = value.getClass();
                kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
                InterfaceC0848d b7 = xVar.b(cls);
                if (!Intrinsics.areEqual(b7, xVar.b(Boolean.TYPE)) && !Intrinsics.areEqual(b7, xVar.b(Byte.TYPE)) && !Intrinsics.areEqual(b7, xVar.b(Integer.TYPE)) && !Intrinsics.areEqual(b7, xVar.b(Long.TYPE)) && !Intrinsics.areEqual(b7, xVar.b(Float.TYPE)) && !Intrinsics.areEqual(b7, xVar.b(Double.TYPE)) && !Intrinsics.areEqual(b7, xVar.b(String.class)) && !Intrinsics.areEqual(b7, xVar.b(Boolean[].class)) && !Intrinsics.areEqual(b7, xVar.b(Byte[].class)) && !Intrinsics.areEqual(b7, xVar.b(Integer[].class)) && !Intrinsics.areEqual(b7, xVar.b(Long[].class)) && !Intrinsics.areEqual(b7, xVar.b(Float[].class)) && !Intrinsics.areEqual(b7, xVar.b(Double[].class)) && !Intrinsics.areEqual(b7, xVar.b(String[].class))) {
                    if (Intrinsics.areEqual(b7, xVar.b(boolean[].class))) {
                        value = AbstractC0642i.a((boolean[]) value);
                    } else if (Intrinsics.areEqual(b7, xVar.b(byte[].class))) {
                        value = AbstractC0642i.b((byte[]) value);
                    } else if (Intrinsics.areEqual(b7, xVar.b(int[].class))) {
                        value = AbstractC0642i.e((int[]) value);
                    } else if (Intrinsics.areEqual(b7, xVar.b(long[].class))) {
                        value = AbstractC0642i.f((long[]) value);
                    } else if (Intrinsics.areEqual(b7, xVar.b(float[].class))) {
                        value = AbstractC0642i.d((float[]) value);
                    } else {
                        if (!Intrinsics.areEqual(b7, xVar.b(double[].class))) {
                            throw new IllegalArgumentException("Key " + key + " has invalid type " + b7);
                        }
                        value = AbstractC0642i.c((double[]) value);
                    }
                }
            }
            this.f11127a.put(key, value);
        }
    }

    public C0692k d(W4.i id2) {
        Intrinsics.d(id2, "id");
        return (C0692k) this.f11127a.remove(id2);
    }

    public List e(String workSpecId) {
        Intrinsics.d(workSpecId, "workSpecId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f11127a;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (Intrinsics.areEqual(((W4.i) entry.getKey()).f17570a, workSpecId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap2.remove((W4.i) it.next());
        }
        return CollectionsKt.G0(linkedHashMap.values());
    }

    public C0692k f(W4.i iVar) {
        LinkedHashMap linkedHashMap = this.f11127a;
        Object obj = linkedHashMap.get(iVar);
        if (obj == null) {
            obj = new C0692k(iVar);
            linkedHashMap.put(iVar, obj);
        }
        return (C0692k) obj;
    }
}
