package X4;

import O4.C0635b;
import O4.y;
import P4.AbstractC0691j;
import P4.w;
import androidx.work.impl.WorkDatabase;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f18268a = y.d("EnqueueRunnable");

    public static void a(P4.p pVar) {
        boolean z5;
        w wVar = pVar.f12311b;
        HashSet hashSet = new HashSet();
        hashSet.addAll(pVar.f12315f);
        HashSet a02 = P4.p.a0(pVar);
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                hashSet.removeAll(pVar.f12315f);
                z5 = false;
                break;
            } else if (a02.contains((String) it.next())) {
                z5 = true;
                break;
            }
        }
        if (z5) {
            throw new IllegalStateException("WorkContinuation has cycles (" + pVar + ")");
        }
        WorkDatabase workDatabase = wVar.f12332c;
        C0635b c0635b = wVar.f12331b;
        workDatabase.beginTransaction();
        try {
            za.f.x(workDatabase, c0635b, pVar);
            boolean b7 = b(pVar);
            workDatabase.setTransactionSuccessful();
            if (b7) {
                AbstractC0691j.b(c0635b, wVar.f12332c, wVar.f12334e);
            }
        } finally {
            workDatabase.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a2  */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(P4.p r24) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X4.a.b(P4.p):boolean");
    }
}
