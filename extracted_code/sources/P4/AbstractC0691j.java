package P4;

import He.C0436q;
import O4.C0635b;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;

/* renamed from: P4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0691j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12299a = 0;

    static {
        O4.y.d("Schedulers");
    }

    public static void a(W4.u uVar, O4.A a2, List list) {
        if (list.size() > 0) {
            a2.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uVar.e(currentTimeMillis, ((W4.o) it.next()).f17583a);
            }
        }
    }

    public static void b(C0635b c0635b, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        W4.u g8 = workDatabase.g();
        workDatabase.beginTransaction();
        try {
            List list2 = (List) A2.k.O(g8.f17614a, true, false, new C0436q(4));
            a(g8, c0635b.f11102d, list2);
            List list3 = (List) A2.k.O(g8.f17614a, true, false, new W4.q(c0635b.f11109k, 0));
            a(g8, c0635b.f11102d, list3);
            list3.addAll(list2);
            List list4 = (List) A2.k.O(g8.f17614a, true, false, new C0436q(6));
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (list3.size() > 0) {
                W4.o[] oVarArr = (W4.o[]) list3.toArray(new W4.o[list3.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC0688g interfaceC0688g = (InterfaceC0688g) it.next();
                    if (interfaceC0688g.d()) {
                        interfaceC0688g.c(oVarArr);
                    }
                }
            }
            if (list4.size() > 0) {
                W4.o[] oVarArr2 = (W4.o[]) list4.toArray(new W4.o[list4.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC0688g interfaceC0688g2 = (InterfaceC0688g) it2.next();
                    if (!interfaceC0688g2.d()) {
                        interfaceC0688g2.c(oVarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
