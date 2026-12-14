package lj;

import dc.RunnableC2926o0;
import java.util.ArrayList;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f51490a;

    public /* synthetic */ f(h hVar) {
        this.f51490a = hVar;
    }

    public void a(Object[] objArr) {
        h hVar;
        int length = objArr.length;
        int i10 = 0;
        while (true) {
            hVar = this.f51490a;
            if (i10 >= length) {
                break;
            }
            Object obj = objArr[i10];
            if (obj instanceof String) {
                g gVar = hVar.m;
                gVar.getClass();
                C4979a.a(new RunnableC2926o0(24, gVar, (String) obj));
            } else if (obj instanceof byte[]) {
                g gVar2 = hVar.m;
                gVar2.getClass();
                C4979a.a(new RunnableC2926o0(25, gVar2, (byte[]) obj));
            }
            i10++;
        }
        hVar.f51495e = false;
        ArrayList arrayList = hVar.f51500j;
        if (arrayList.isEmpty() || hVar.f51495e) {
            return;
        }
        hVar.h((tj.e) arrayList.remove(0));
    }
}
