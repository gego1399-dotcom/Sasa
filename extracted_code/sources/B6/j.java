package b6;

import com.braze.storage.c0;
import com.braze.storage.g0;
import f2.C3255e;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22869a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3255e f22870b;

    public /* synthetic */ j(C3255e c3255e, int i10) {
        this.f22869a = i10;
        this.f22870b = c3255e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22869a) {
            case 0:
                return c0.a(this.f22870b);
            case 1:
                return c0.b(this.f22870b);
            default:
                return g0.a(this.f22870b);
        }
    }
}
