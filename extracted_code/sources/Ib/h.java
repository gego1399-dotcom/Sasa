package Ib;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* loaded from: classes3.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f7761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LifecycleFragment f7762b;

    public h(Intent intent, LifecycleFragment lifecycleFragment) {
        this.f7761a = intent;
        this.f7762b = lifecycleFragment;
    }

    @Override // Ib.i
    public final void a() {
        Intent intent = this.f7761a;
        if (intent != null) {
            this.f7762b.startActivityForResult(intent, 2);
        }
    }
}
