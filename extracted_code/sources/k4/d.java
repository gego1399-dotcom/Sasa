package K4;

import Hh.s;
import V2.w;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class d implements J4.a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f9074a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f9075b = new ReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9076c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f9077d = new LinkedHashMap();

    public d(WindowLayoutComponent windowLayoutComponent) {
        this.f9074a = windowLayoutComponent;
    }

    @Override // J4.a
    public final void a(s sVar) {
        LinkedHashMap linkedHashMap = this.f9076c;
        LinkedHashMap linkedHashMap2 = this.f9077d;
        ReentrantLock reentrantLock = this.f9075b;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(sVar);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            f fVar = (f) linkedHashMap.get(context);
            if (fVar == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashSet linkedHashSet = fVar.f9081d;
            ReentrantLock reentrantLock2 = fVar.f9079b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(sVar);
                reentrantLock2.unlock();
                linkedHashMap2.remove(sVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    this.f9074a.removeWindowLayoutInfoListener(fVar);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock2.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }

    @Override // J4.a
    public final void b(Context context, w wVar, s sVar) {
        Unit unit;
        LinkedHashMap linkedHashMap = this.f9076c;
        ReentrantLock reentrantLock = this.f9075b;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f9077d;
            if (fVar != null) {
                fVar.b(sVar);
                linkedHashMap2.put(sVar, context);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(sVar, context);
                fVar2.b(sVar);
                this.f9074a.addWindowLayoutInfoListener(context, fVar2);
            }
            Unit unit2 = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
