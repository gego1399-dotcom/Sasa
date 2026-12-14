package M0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import kotlin.collections.CollectionsKt;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final C0596o f9948a = new C0596o(CollectionsKt.emptyList(), null);

    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, Object obj, PointerInputEventHandler pointerInputEventHandler) {
        return interfaceC4837r.d(new SuspendPointerInputElement(obj, null, pointerInputEventHandler, 6));
    }
}
