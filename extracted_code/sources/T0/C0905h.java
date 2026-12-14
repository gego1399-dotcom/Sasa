package T0;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import kotlin.Unit;

/* renamed from: T0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0905h implements InterfaceC0922p0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0907i f15377a;

    public C0905h(C0907i c0907i) {
        this.f15377a = c0907i;
    }

    public final C0920o0 a() {
        ClipData primaryClip = this.f15377a.f15379a.getPrimaryClip();
        if (primaryClip != null) {
            return new C0920o0(primaryClip);
        }
        return null;
    }

    public final Unit b(C0920o0 c0920o0) {
        ClipboardManager clipboardManager = this.f15377a.f15379a;
        if (c0920o0 != null) {
            clipboardManager.setPrimaryClip(c0920o0.f15431a);
        } else if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0900e0.a(clipboardManager);
        } else {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
        }
        return Unit.INSTANCE;
    }
}
