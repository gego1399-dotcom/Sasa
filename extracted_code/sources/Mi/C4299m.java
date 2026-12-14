package mi;

import android.webkit.ValueCallback;
import kotlin.jvm.functions.Function1;

/* renamed from: mi.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4299m implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f52048b;

    public /* synthetic */ C4299m(int i10, Function1 function1) {
        this.f52047a = i10;
        this.f52048b = function1;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f52047a) {
            case 0:
                A0.a((ai.i) this.f52048b, (Boolean) obj);
                break;
            default:
                A0.a((ai.i) this.f52048b, (String) obj);
                break;
        }
    }
}
