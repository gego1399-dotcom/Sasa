package fl;

import kotlin.Unit;
import nl.C4451b;
import nl.C4452c;
import nl.C4457h;

/* renamed from: fl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3321b implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44794b;

    public /* synthetic */ C3321b(int i10, Object obj) {
        this.f44793a = i10;
        this.f44794b = obj;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f44793a) {
            case 0:
                break;
            case 1:
                C4452c c4452c = (C4452c) this.f44794b;
                C4452c.f53293h.set(c4452c, null);
                c4452c.c(null);
                break;
            default:
                ((C4457h) this.f44794b).f();
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C3321b(C4452c c4452c, C4451b c4451b) {
        this.f44793a = 1;
        this.f44794b = c4452c;
    }
}
