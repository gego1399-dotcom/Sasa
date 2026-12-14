package e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: e0.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3143v0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43772c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogC3145w0 f43773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3143v0(DialogC3145w0 dialogC3145w0, int i10) {
        super(1);
        this.f43772c = i10;
        this.f43773d = dialogC3145w0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f43772c) {
            case 0:
                DialogC3145w0 dialogC3145w0 = this.f43773d;
                if (dialogC3145w0.f43785f.f43255b) {
                    dialogC3145w0.f43784e.invoke();
                }
                return Unit.INSTANCE;
            default:
                DialogC3145w0 dialogC3145w02 = this.f43773d;
                dialogC3145w02.show();
                return new H9.k(8, dialogC3145w02);
        }
    }
}
