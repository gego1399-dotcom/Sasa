package t1;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class f extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final f f55027d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f55028e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f55029f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55030c;

    static {
        int i10 = 0;
        f55027d = new f(i10, 0);
        f55028e = new f(i10, 1);
        f55029f = new f(i10, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i10, int i11) {
        super(i10);
        this.f55030c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f55030c) {
        }
        return Unit.INSTANCE;
    }
}
