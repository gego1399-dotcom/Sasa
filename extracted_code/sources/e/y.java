package e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class y {
    private boolean isEnabled;
    private final List<x> eventHandlers = new ArrayList();
    private final CopyOnWriteArrayList<AutoCloseable> closeables = new CopyOnWriteArrayList<>();

    public y(boolean z5) {
        this.isEnabled = z5;
    }

    public final void addCloseable$activity(AutoCloseable closeable) {
        Intrinsics.d(closeable, "closeable");
        this.closeables.add(closeable);
    }

    public final x createNavigationEventHandler$activity(Y3.g info) {
        Intrinsics.d(info, "info");
        x xVar = new x(this, info);
        this.eventHandlers.add(xVar);
        return xVar;
    }

    public void handleOnBackCancelled() {
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C3080a backEvent) {
        Intrinsics.d(backEvent, "backEvent");
    }

    public void handleOnBackStarted(C3080a backEvent) {
        Intrinsics.d(backEvent, "backEvent");
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<AutoCloseable> it = this.closeables.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            Rh.C.x(it.next());
        }
        this.closeables.clear();
        Iterator<x> it2 = this.eventHandlers.iterator();
        while (it2.hasNext()) {
            it2.next().e();
        }
        this.eventHandlers.clear();
    }

    public final void removeCloseable$activity(AutoCloseable closeable) {
        Intrinsics.d(closeable, "closeable");
        this.closeables.remove(closeable);
    }

    public final void setEnabled(boolean z5) {
        this.isEnabled = z5;
        for (x xVar : this.eventHandlers) {
            xVar.f(xVar.f43099g && z5);
        }
    }
}
