package P;

import android.database.SQLException;
import gl.C3438Z;
import gl.InterfaceC3431S;
import i4.C3687f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: P.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0680y implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11991a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11992b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11993c;

    public /* synthetic */ C0680y(boolean z5, int i10, Object obj) {
        this.f11991a = i10;
        this.f11993c = obj;
        this.f11992b = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC3431S i10;
        switch (this.f11991a) {
            case 0:
                Y.b bVar = (Y.b) this.f11993c;
                if (this.f11992b && (i10 = bVar.i()) != null) {
                    ((C3438Z) i10).b(Unit.INSTANCE);
                }
                return Unit.INSTANCE;
            case 1:
                ((Function1) this.f11993c).invoke(Boolean.valueOf(!this.f11992b));
                return Unit.INSTANCE;
            case 2:
                C3687f c3687f = (C3687f) this.f11993c;
                String str = this.f11992b ? "reader" : "writer";
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Timed out attempting to acquire a " + str + " connection.");
                sb2.append("\n\nWriter pool:\n");
                c3687f.f46876b.d(sb2);
                sb2.append("Reader pool:");
                sb2.append('\n');
                c3687f.f46875a.d(sb2);
                try {
                    P4.y.J0(5, sb2.toString());
                    throw null;
                } catch (SQLException e10) {
                    int i11 = c3687f.f46881g;
                    if (i11 == 1) {
                        throw e10;
                    }
                    if (i11 == 2) {
                        e10.printStackTrace();
                    }
                    return Unit.INSTANCE;
                }
            default:
                ((k9.b) this.f11993c).f50554a.f50602w = this.f11992b;
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C0680y(boolean z5, Y.b bVar) {
        this.f11991a = 0;
        this.f11992b = z5;
        this.f11993c = bVar;
    }
}
