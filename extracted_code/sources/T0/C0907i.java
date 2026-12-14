package T0;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: T0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0907i implements InterfaceC0924q0 {

    /* renamed from: a, reason: collision with root package name */
    public final ClipboardManager f15379a;

    public C0907i(Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f15379a = (ClipboardManager) systemService;
    }
}
