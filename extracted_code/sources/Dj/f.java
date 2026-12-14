package dj;

import aj.EnumC1156b;
import com.google.android.gms.internal.auth.AbstractC2083t;
import ej.q;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class f extends AbstractC2998a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42709b;

    /* renamed from: c, reason: collision with root package name */
    public final int f42710c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f42711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Wi.b bVar, Object obj, int i10, int i11) {
        super(bVar);
        this.f42709b = i11;
        this.f42711d = obj;
        this.f42710c = i10;
    }

    @Override // Wi.b
    public final void b(Wi.d dVar) {
        switch (this.f42709b) {
            case 0:
                Zi.b bVar = (Zi.b) this.f42711d;
                Wi.c cVar = this.f42689a;
                if (!(cVar instanceof Zi.c)) {
                    ((Wi.b) cVar).a(new e(dVar, bVar, this.f42710c));
                    break;
                } else {
                    try {
                        Object obj = ((Zi.c) cVar).get();
                        Xi.b bVar2 = EnumC1156b.f19996a;
                        if (obj == null) {
                            dVar.c(bVar2);
                            dVar.onComplete();
                            break;
                        } else {
                            try {
                                Object apply = bVar.apply(obj);
                                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                                Wi.c cVar2 = (Wi.c) apply;
                                if (!(cVar2 instanceof Zi.c)) {
                                    ((Wi.b) cVar2).a(dVar);
                                    break;
                                } else {
                                    try {
                                        Object obj2 = ((Zi.c) cVar2).get();
                                        if (obj2 != null) {
                                            k kVar = new k(dVar, obj2);
                                            dVar.c(kVar);
                                            kVar.run();
                                            break;
                                        } else {
                                            dVar.c(bVar2);
                                            dVar.onComplete();
                                            break;
                                        }
                                    } catch (Throwable th2) {
                                        AbstractC2083t.O(th2);
                                        EnumC1156b.c(th2, dVar);
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                AbstractC2083t.O(th3);
                                EnumC1156b.c(th3, dVar);
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        AbstractC2083t.O(th4);
                        EnumC1156b.c(th4, dVar);
                        return;
                    }
                }
            default:
                Wi.g gVar = (Wi.g) this.f42711d;
                boolean z5 = gVar instanceof q;
                Wi.c cVar3 = this.f42689a;
                if (!z5) {
                    ((Wi.b) cVar3).a(new h(dVar, gVar.a(), this.f42710c));
                    break;
                } else {
                    ((Wi.b) cVar3).a(dVar);
                    break;
                }
        }
    }
}
