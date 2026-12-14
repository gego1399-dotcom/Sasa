package Ib;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.I;

/* loaded from: classes3.dex */
public final class g extends i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7757a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f7758b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7759c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7760d;

    public /* synthetic */ g(Intent intent, Object obj, int i10, int i11) {
        this.f7757a = i11;
        this.f7758b = intent;
        this.f7760d = obj;
        this.f7759c = i10;
    }

    @Override // Ib.i
    public final void a() {
        switch (this.f7757a) {
            case 0:
                Intent intent = this.f7758b;
                if (intent != null) {
                    ((Activity) this.f7760d).startActivityForResult(intent, this.f7759c);
                    break;
                }
                break;
            default:
                Intent intent2 = this.f7758b;
                if (intent2 != null) {
                    ((I) this.f7760d).startActivityForResult(intent2, this.f7759c);
                    break;
                }
                break;
        }
    }
}
