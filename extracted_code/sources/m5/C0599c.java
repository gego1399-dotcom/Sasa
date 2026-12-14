package M5;

import com.braze.managers.c0;
import com.braze.managers.g0;
import com.braze.managers.k0;
import kotlin.jvm.functions.Function0;

/* renamed from: M5.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0599c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10159a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f10160b;

    public /* synthetic */ C0599c(long j10, int i10) {
        this.f10159a = i10;
        this.f10160b = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10159a) {
            case 0:
                return c0.a(this.f10160b);
            case 1:
                return g0.a(this.f10160b);
            case 2:
                return g0.c(this.f10160b);
            case 3:
                return com.braze.managers.j.a(this.f10160b);
            case 4:
                return k0.a(this.f10160b);
            case 5:
                return com.braze.managers.n.a(this.f10160b);
            case 6:
                return com.braze.managers.r.b(this.f10160b);
            case 7:
                return com.braze.managers.s.a(this.f10160b);
            case 8:
                return com.braze.managers.w.a(this.f10160b);
            case 9:
                return com.braze.models.outgoing.event.a.b(this.f10160b);
            case 10:
                return com.braze.triggers.managers.d.a(this.f10160b);
            default:
                return com.braze.triggers.managers.f.a(this.f10160b);
        }
    }
}
