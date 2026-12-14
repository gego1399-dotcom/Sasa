package e6;

import com.braze.triggers.actions.c;
import kotlin.jvm.functions.Function0;

/* renamed from: e6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3185a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43992a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f43993b;

    public /* synthetic */ C3185a(c cVar, int i10) {
        this.f43992a = i10;
        this.f43993b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f43992a) {
            case 0:
                return c.b(this.f43993b);
            default:
                return c.a(this.f43993b);
        }
    }
}
