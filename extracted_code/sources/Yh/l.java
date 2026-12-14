package Yh;

import Sh.t;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class l extends t {

    /* renamed from: a, reason: collision with root package name */
    public static final l f18939a = new l();

    @Override // Sh.t
    public final Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        if (b7 != -127) {
            if (b7 != -126) {
                return super.readValueOfType(b7, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) readValue(byteBuffer);
            e eVar = new e();
            String str = (String) arrayList.get(0);
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            eVar.f18925a = str;
            d dVar = (d) arrayList.get(1);
            if (dVar == null) {
                throw new IllegalStateException("Nonnull field \"options\" is null.");
            }
            eVar.f18926b = dVar;
            eVar.f18927c = (Boolean) arrayList.get(2);
            Map map = (Map) arrayList.get(3);
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
            }
            eVar.f18928d = map;
            return eVar;
        }
        ArrayList arrayList2 = (ArrayList) readValue(byteBuffer);
        d dVar2 = new d();
        String str2 = (String) arrayList2.get(0);
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        dVar2.f18913a = str2;
        String str3 = (String) arrayList2.get(1);
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        dVar2.f18914b = str3;
        String str4 = (String) arrayList2.get(2);
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        dVar2.f18915c = str4;
        String str5 = (String) arrayList2.get(3);
        if (str5 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        dVar2.f18916d = str5;
        dVar2.f18917e = (String) arrayList2.get(4);
        dVar2.f18918f = (String) arrayList2.get(5);
        dVar2.f18919g = (String) arrayList2.get(6);
        dVar2.f18920h = (String) arrayList2.get(7);
        dVar2.f18921i = (String) arrayList2.get(8);
        dVar2.f18922j = (String) arrayList2.get(9);
        dVar2.f18923k = (String) arrayList2.get(10);
        dVar2.f18924l = (String) arrayList2.get(11);
        dVar2.m = (String) arrayList2.get(12);
        dVar2.n = (String) arrayList2.get(13);
        return dVar2;
    }

    @Override // Sh.t
    public final void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (!(obj instanceof d)) {
            if (!(obj instanceof e)) {
                super.writeValue(byteArrayOutputStream, obj);
                return;
            }
            byteArrayOutputStream.write(130);
            e eVar = (e) obj;
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(eVar.f18925a);
            arrayList.add(eVar.f18926b);
            arrayList.add(eVar.f18927c);
            arrayList.add(eVar.f18928d);
            writeValue(byteArrayOutputStream, arrayList);
            return;
        }
        byteArrayOutputStream.write(129);
        d dVar = (d) obj;
        ArrayList arrayList2 = new ArrayList(14);
        arrayList2.add(dVar.f18913a);
        arrayList2.add(dVar.f18914b);
        arrayList2.add(dVar.f18915c);
        arrayList2.add(dVar.f18916d);
        arrayList2.add(dVar.f18917e);
        arrayList2.add(dVar.f18918f);
        arrayList2.add(dVar.f18919g);
        arrayList2.add(dVar.f18920h);
        arrayList2.add(dVar.f18921i);
        arrayList2.add(dVar.f18922j);
        arrayList2.add(dVar.f18923k);
        arrayList2.add(dVar.f18924l);
        arrayList2.add(dVar.m);
        arrayList2.add(dVar.n);
        writeValue(byteArrayOutputStream, arrayList2);
    }
}
