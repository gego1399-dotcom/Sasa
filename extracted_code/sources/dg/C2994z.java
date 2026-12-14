package dg;

import com.google.android.gms.tasks.OnFailureListener;
import com.incognia.internal.V2;
import com.incognia.internal.toE;
import tc.InterfaceC4869e;

/* renamed from: dg.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C2994z implements OnFailureListener, InterfaceC4869e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V2 f42611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ toE f42612b;

    public /* synthetic */ C2994z(V2 v22, toE toe) {
        this.f42611a = v22;
        this.f42612b = toe;
    }

    @Override // tc.InterfaceC4869e
    public void b() {
        V2.W(this.f42611a, this.f42612b);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        V2.b(this.f42611a, this.f42612b, exc);
    }
}
