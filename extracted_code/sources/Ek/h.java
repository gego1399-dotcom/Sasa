package Ek;

import A.P;
import ak.InterfaceC1206y;
import dk.C3001A;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class h {
    public static b a(List list, InterfaceC1206y interfaceC1206y, Xj.j jVar) {
        List G02 = CollectionsKt.G0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = G02.iterator();
        while (it.hasNext()) {
            g b7 = b(null, it.next());
            if (b7 != null) {
                arrayList.add(b7);
            }
        }
        return interfaceC1206y != null ? new x(arrayList, interfaceC1206y.i().p(jVar)) : new b(arrayList, new P(4, jVar));
    }

    public static g b(C3001A c3001a, Object obj) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new v(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new k(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new t(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e((Character) obj);
        }
        if (obj instanceof Float) {
            return new c(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new c(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new c((Boolean) obj);
        }
        if (obj instanceof String) {
            return new w((String) obj);
        }
        if (obj instanceof byte[]) {
            return a(ArraysKt.e0((byte[]) obj), c3001a, Xj.j.BYTE);
        }
        if (obj instanceof short[]) {
            return a(ArraysKt.l0((short[]) obj), c3001a, Xj.j.SHORT);
        }
        if (obj instanceof int[]) {
            return a(ArraysKt.i0((int[]) obj), c3001a, Xj.j.INT);
        }
        if (obj instanceof long[]) {
            return a(ArraysKt.j0((long[]) obj), c3001a, Xj.j.LONG);
        }
        if (obj instanceof char[]) {
            return a(ArraysKt.f0((char[]) obj), c3001a, Xj.j.CHAR);
        }
        if (obj instanceof float[]) {
            return a(ArraysKt.h0((float[]) obj), c3001a, Xj.j.FLOAT);
        }
        if (obj instanceof double[]) {
            return a(ArraysKt.g0((double[]) obj), c3001a, Xj.j.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return a(ArraysKt.m0((boolean[]) obj), c3001a, Xj.j.BOOLEAN);
        }
        if (obj == null) {
            return new u(null);
        }
        return null;
    }
}
