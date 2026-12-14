package dc;

import java.io.PrintStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class w1 extends AbstractC2931r0 {

    /* renamed from: f, reason: collision with root package name */
    public final C2912h0 f42286f = new C2912h0(1);

    @Override // dc.AbstractC2931r0
    public final void n(Exception exc, PrintStream printStream) {
        exc.printStackTrace(printStream);
        C2912h0 c2912h0 = this.f42286f;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c2912h0.f42119b;
        ReferenceQueue referenceQueue = (ReferenceQueue) c2912h0.f42120c;
        for (Reference poll = referenceQueue.poll(); poll != null; poll = referenceQueue.poll()) {
            concurrentHashMap.remove(poll);
        }
        List<Throwable> list = (List) concurrentHashMap.get(new v1(exc));
        if (list == null) {
            return;
        }
        synchronized (list) {
            try {
                for (Throwable th2 : list) {
                    printStream.print("Suppressed: ");
                    th2.printStackTrace(printStream);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
