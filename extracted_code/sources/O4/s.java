package O4;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11153a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f11154b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v1.i f11155c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f11156d;

    public /* synthetic */ s(AtomicBoolean atomicBoolean, v1.i iVar, Function0 function0, int i10) {
        this.f11153a = i10;
        this.f11154b = atomicBoolean;
        this.f11155c = iVar;
        this.f11156d = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11153a) {
            case 0:
                v1.i iVar = this.f11155c;
                Function0 function0 = this.f11156d;
                if (!this.f11154b.get()) {
                    try {
                        iVar.a(function0.invoke());
                        break;
                    } catch (Throwable th2) {
                        iVar.b(th2);
                        return;
                    }
                }
                break;
            default:
                v1.i iVar2 = this.f11155c;
                Function0 function02 = this.f11156d;
                if (!this.f11154b.get()) {
                    try {
                        iVar2.a(function02.invoke());
                        break;
                    } catch (Throwable th3) {
                        iVar2.b(th3);
                    }
                }
                break;
        }
    }
}
