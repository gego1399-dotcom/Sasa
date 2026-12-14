package f0;

import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* renamed from: f0.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3232A extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44267c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f44268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1.M f44269e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f44270f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f44271g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3232A(long j10, d1.M m, Function2 function2, int i10, int i11) {
        super(2);
        this.f44267c = i11;
        this.f44268d = j10;
        this.f44269e = m;
        this.f44270f = function2;
        this.f44271g = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44267c) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC2205j0.d(this.f44268d, this.f44269e, this.f44270f, (InterfaceC3500o) obj, C3474b.t(this.f44271g | 1));
                break;
            default:
                ((Number) obj2).intValue();
                K.b(this.f44268d, this.f44269e, this.f44270f, (InterfaceC3500o) obj, C3474b.t(this.f44271g | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
