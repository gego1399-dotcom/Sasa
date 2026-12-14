package G0;

import A0.C0068l;
import android.graphics.PathMeasure;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: G0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0399h extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0399h f5386d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0399h f5387e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5388c;

    static {
        int i10 = 0;
        f5386d = new C0399h(i10, 0);
        f5387e = new C0399h(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0399h(int i10, int i11) {
        super(i10);
        this.f5388c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5388c) {
            case 0:
                return new C0068l(new PathMeasure());
            default:
                return Unit.INSTANCE;
        }
    }
}
