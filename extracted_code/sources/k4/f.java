package K4;

import Hh.s;
import I4.k;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f implements Q1.a, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9078a;

    /* renamed from: c, reason: collision with root package name */
    public k f9080c;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f9079b = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f9081d = new LinkedHashSet();

    public f(Context context) {
        this.f9078a = context;
    }

    @Override // Q1.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo value) {
        Intrinsics.d(value, "value");
        ReentrantLock reentrantLock = this.f9079b;
        reentrantLock.lock();
        try {
            this.f9080c = e.c(this.f9078a, value);
            Iterator it = this.f9081d.iterator();
            while (it.hasNext()) {
                ((Q1.a) it.next()).accept(this.f9080c);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void b(s sVar) {
        ReentrantLock reentrantLock = this.f9079b;
        reentrantLock.lock();
        try {
            k kVar = this.f9080c;
            if (kVar != null) {
                sVar.accept(kVar);
            }
            this.f9081d.add(sVar);
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
