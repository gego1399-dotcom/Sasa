package dg;

import android.content.Context;
import com.incognia.internal.EDm;
import com.incognia.internal.IZZ;
import com.incognia.internal.d7p;

/* renamed from: dg.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2973d implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42558a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f42559b;

    public /* synthetic */ C2973d(Context context, int i10) {
        this.f42558a = i10;
        this.f42559b = context;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42558a) {
            case 0:
                EDm.W(this.f42559b);
                break;
            default:
                IZZ.W(this.f42559b);
                break;
        }
    }
}
