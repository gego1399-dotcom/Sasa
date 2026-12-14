package Em;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: Em.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0317w extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4470c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0301f f4471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0317w(InterfaceC0301f interfaceC0301f, int i10) {
        super(1);
        this.f4470c = i10;
        this.f4471d = interfaceC0301f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f4470c) {
            case 0:
                this.f4471d.cancel();
                break;
            default:
                this.f4471d.cancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
