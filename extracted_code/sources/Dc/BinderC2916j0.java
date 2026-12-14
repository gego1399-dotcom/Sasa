package dc;

import android.os.Parcel;

/* renamed from: dc.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2916j0 extends c1 implements U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2918k0 f42137a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2916j0(C2918k0 c2918k0) {
        super("com.google.android.gms.tagmanager.internal.ITagManagerLoadContainerCallback");
        this.f42137a = c2918k0;
    }

    @Override // dc.c1
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        ClassLoader classLoader = i1.f42133a;
        V(parcel.readString(), parcel.readInt() != 0);
        return true;
    }

    @Override // dc.U
    public final void V(String str, boolean z5) {
        this.f42137a.f42148d.execute(new androidx.lifecycle.e0(this, z5, str));
    }
}
