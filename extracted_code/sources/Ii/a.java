package Ii;

import B.C0127b0;
import Bj.h;
import Cj.i;
import Fi.C0382g;
import Fi.y;
import io.ktor.utils.io.G;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class a extends e {

    /* renamed from: a, reason: collision with root package name */
    public final C0127b0 f8123a;

    /* renamed from: b, reason: collision with root package name */
    public final C0382g f8124b;

    public a(C0127b0 c0127b0, C0382g c0382g) {
        this.f8123a = c0127b0;
        this.f8124b = c0382g;
    }

    @Override // Ii.e
    public final Long a() {
        return null;
    }

    @Override // Ii.e
    public final C0382g b() {
        return this.f8124b;
    }

    @Override // Ii.e
    public final y d() {
        return null;
    }

    public final Object e(G g8, i iVar) {
        Object invoke = this.f8123a.invoke(g8, iVar);
        return invoke == h.getCOROUTINE_SUSPENDED() ? invoke : Unit.INSTANCE;
    }
}
