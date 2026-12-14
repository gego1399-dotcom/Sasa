package Id;

import com.google.firebase.DataCollectionDefaultChange;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import we.C5106a;
import we.InterfaceC5107b;
import we.InterfaceC5108c;

/* loaded from: classes.dex */
public final class m implements we.d, InterfaceC5108c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7902a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f7903b;

    /* renamed from: c, reason: collision with root package name */
    public final Jd.l f7904c;

    public m() {
        Jd.l lVar = Jd.l.f8480a;
        this.f7902a = new HashMap();
        this.f7903b = new ArrayDeque();
        this.f7904c = lVar;
    }

    @Override // we.InterfaceC5108c
    public final void a(C5106a c5106a) {
        Set<Map.Entry> entrySet;
        c5106a.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f7903b;
                if (arrayDeque != null) {
                    arrayDeque.add(c5106a);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f7902a.get(DataCollectionDefaultChange.class);
                        entrySet = map == null ? Collections.EMPTY_SET : map.entrySet();
                    } finally {
                    }
                }
                for (Map.Entry entry : entrySet) {
                    ((Executor) entry.getValue()).execute(new Aa.c(11, entry, c5106a));
                }
            } finally {
            }
        }
    }

    public final synchronized void b(Executor executor, InterfaceC5107b interfaceC5107b) {
        try {
            executor.getClass();
            if (!this.f7902a.containsKey(DataCollectionDefaultChange.class)) {
                this.f7902a.put(DataCollectionDefaultChange.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f7902a.get(DataCollectionDefaultChange.class)).put(interfaceC5107b, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(com.google.firebase.messaging.n nVar) {
        nVar.getClass();
        if (this.f7902a.containsKey(DataCollectionDefaultChange.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f7902a.get(DataCollectionDefaultChange.class);
            concurrentHashMap.remove(nVar);
            if (concurrentHashMap.isEmpty()) {
                this.f7902a.remove(DataCollectionDefaultChange.class);
            }
        }
    }
}
