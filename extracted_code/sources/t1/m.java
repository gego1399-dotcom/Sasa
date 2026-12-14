package t1;

import S0.u0;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import q0.InterfaceC4623f;

/* loaded from: classes3.dex */
public final class m extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f55070c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f55071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.a f55072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4623f f55073f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f55074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f55075h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, Function1 function1, androidx.compose.runtime.a aVar, InterfaceC4623f interfaceC4623f, int i10, View view) {
        super(0);
        this.f55070c = context;
        this.f55071d = function1;
        this.f55072e = aVar;
        this.f55073f = interfaceC4623f;
        this.f55074g = i10;
        this.f55075h = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyEvent.Callback callback = this.f55075h;
        Intrinsics.b(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        return new q(this.f55070c, this.f55071d, this.f55072e, this.f55073f, this.f55074g, (u0) callback).getLayoutNode();
    }
}
