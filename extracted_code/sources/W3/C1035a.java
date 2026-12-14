package W3;

import androidx.lifecycle.V;
import androidx.lifecycle.f0;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import q0.InterfaceC4620c;

/* renamed from: W3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1035a extends f0 {

    /* renamed from: y, reason: collision with root package name */
    public final UUID f17472y;

    /* renamed from: z, reason: collision with root package name */
    public WeakReference f17473z;

    public C1035a(V v10) {
        UUID uuid = (UUID) v10.a("SaveableStateHolder_BackStackEntryKey");
        if (uuid == null) {
            uuid = UUID.randomUUID();
            v10.d("SaveableStateHolder_BackStackEntryKey", uuid);
        }
        this.f17472y = uuid;
    }

    @Override // androidx.lifecycle.f0
    public final void onCleared() {
        super.onCleared();
        WeakReference weakReference = this.f17473z;
        if (weakReference == null) {
            Intrinsics.k("saveableStateHolderRef");
            throw null;
        }
        InterfaceC4620c interfaceC4620c = (InterfaceC4620c) weakReference.get();
        if (interfaceC4620c != null) {
            interfaceC4620c.c(this.f17472y);
        }
        WeakReference weakReference2 = this.f17473z;
        if (weakReference2 != null) {
            weakReference2.clear();
        } else {
            Intrinsics.k("saveableStateHolderRef");
            throw null;
        }
    }
}
