package g6;

import com.braze.triggers.managers.h;
import kotlin.jvm.functions.Function0;

/* renamed from: g6.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3359f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f45221b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f45222c;

    public /* synthetic */ C3359f(com.braze.triggers.actions.a aVar, long j10, int i10) {
        this.f45220a = i10;
        this.f45221b = aVar;
        this.f45222c = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45220a) {
            case 0:
                return com.braze.triggers.managers.f.a(this.f45221b, this.f45222c);
            default:
                return h.a(this.f45221b, this.f45222c);
        }
    }
}
