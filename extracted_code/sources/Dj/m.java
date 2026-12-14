package dj;

import aj.EnumC1155a;
import aj.EnumC1156b;
import com.google.android.gms.internal.auth.AbstractC2083t;
import dc.RunnableC2926o0;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class m extends AbstractC2998a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42736b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f42737c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(Wi.b bVar, Object obj, int i10) {
        super(bVar);
        this.f42736b = i10;
        this.f42737c = obj;
    }

    @Override // Wi.b
    public final void b(Wi.d dVar) {
        switch (this.f42736b) {
            case 0:
                l lVar = new l(dVar);
                dVar.c(lVar);
                EnumC1155a.e(lVar, ((Wi.g) this.f42737c).b(new RunnableC2926o0(6, this, lVar)));
                break;
            case 1:
                ((Wi.b) this.f42689a).a(new p(dVar, (Wi.g) this.f42737c));
                break;
            default:
                jj.c cVar = new jj.c(new jj.b());
                try {
                    Object apply = ((Zi.b) this.f42737c).apply(cVar);
                    Objects.requireNonNull(apply, "The handler returned a null ObservableSource");
                    Wi.c cVar2 = (Wi.c) apply;
                    j jVar = new j(dVar, cVar, this.f42689a);
                    dVar.c(jVar);
                    ((Wi.b) cVar2).a(jVar.f42728e);
                    jVar.d();
                    break;
                } catch (Throwable th2) {
                    AbstractC2083t.O(th2);
                    EnumC1156b.c(th2, dVar);
                }
        }
    }
}
