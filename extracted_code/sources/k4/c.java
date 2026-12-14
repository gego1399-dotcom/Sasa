package K4;

import Hh.s;
import V2.w;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class c implements J4.a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f9068a;

    /* renamed from: b, reason: collision with root package name */
    public final E4.b f9069b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f9070c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f9071d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f9072e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f9073f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, E4.b bVar) {
        this.f9068a = windowLayoutComponent;
        this.f9069b = bVar;
    }

    @Override // J4.a
    public final void a(s sVar) {
        LinkedHashMap linkedHashMap = this.f9071d;
        LinkedHashMap linkedHashMap2 = this.f9072e;
        ReentrantLock reentrantLock = this.f9070c;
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
                    F4.d dVar = (F4.d) this.f9073f.remove(fVar);
                    if (dVar != null) {
                        dVar.f4949a.invoke(dVar.f4950b, dVar.f4951c);
                    }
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
        LinkedHashMap linkedHashMap = this.f9071d;
        ReentrantLock reentrantLock = this.f9070c;
        reentrantLock.lock();
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f9072e;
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
                if (!(context instanceof Activity)) {
                    fVar2.accept(new WindowLayoutInfo(CollectionsKt.emptyList()));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.f9073f.put(fVar2, this.f9069b.a(this.f9068a, kotlin.jvm.internal.w.f50902a.b(WindowLayoutInfo.class), (Activity) context, new b(1, 0, f.class, fVar2, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V")));
                }
            }
            Unit unit2 = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
