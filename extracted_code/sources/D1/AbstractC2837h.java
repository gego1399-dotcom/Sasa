package d1;

import java.util.ArrayList;
import java.util.List;

/* renamed from: d1.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2837h {

    /* renamed from: a, reason: collision with root package name */
    public static final C2836g f41676a = new C2836g("");

    public static final List a(C2836g c2836g, int i10, int i11, ci.r rVar) {
        List list;
        if (i10 == i11 || (list = c2836g.f41672a) == null) {
            return null;
        }
        if (i10 != 0 || i11 < c2836g.f41673b.length()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C2834e c2834e = (C2834e) list.get(i12);
                if ((rVar != null ? ((Boolean) rVar.invoke(c2834e.f41667a)).booleanValue() : true) && b(i10, i11, c2834e.f41668b, c2834e.f41669c)) {
                    arrayList.add(new C2834e((InterfaceC2831b) c2834e.f41667a, androidx.room.I.U(c2834e.f41668b, i10, i11) - i10, androidx.room.I.U(c2834e.f41669c, i10, i11) - i10, c2834e.f41670d));
                }
            }
            return arrayList;
        }
        if (rVar == null) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Object obj = list.get(i13);
            if (((Boolean) rVar.invoke(((C2834e) obj).f41667a)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final boolean b(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }
}
