package z1;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public l f58698a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f58699b;

    public static long a(e eVar, long j10) {
        l lVar = eVar.f58688d;
        ArrayList arrayList = eVar.f58695k;
        if (lVar instanceof h) {
            return j10;
        }
        int size = arrayList.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC5371d interfaceC5371d = (InterfaceC5371d) arrayList.get(i10);
            if (interfaceC5371d instanceof e) {
                e eVar2 = (e) interfaceC5371d;
                if (eVar2.f58688d != lVar) {
                    j11 = Math.min(j11, a(eVar2, eVar2.f58690f + j10));
                }
            }
        }
        e eVar3 = lVar.f58710i;
        e eVar4 = lVar.f58709h;
        if (eVar != eVar3) {
            return j11;
        }
        long j12 = j10 - lVar.j();
        return Math.min(Math.min(j11, a(eVar4, j12)), j12 - eVar4.f58690f);
    }

    public static long b(e eVar, long j10) {
        l lVar = eVar.f58688d;
        ArrayList arrayList = eVar.f58695k;
        if (lVar instanceof h) {
            return j10;
        }
        int size = arrayList.size();
        long j11 = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC5371d interfaceC5371d = (InterfaceC5371d) arrayList.get(i10);
            if (interfaceC5371d instanceof e) {
                e eVar2 = (e) interfaceC5371d;
                if (eVar2.f58688d != lVar) {
                    j11 = Math.max(j11, b(eVar2, eVar2.f58690f + j10));
                }
            }
        }
        e eVar3 = lVar.f58709h;
        e eVar4 = lVar.f58710i;
        if (eVar != eVar3) {
            return j11;
        }
        long j12 = lVar.j() + j10;
        return Math.max(Math.max(j11, b(eVar4, j12)), j12 - eVar4.f58690f);
    }
}
