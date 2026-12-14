package androidx.lifecycle;

import com.oppwa.mobile.connect.checkout.meta.TransactionResultLiveData;

/* loaded from: classes3.dex */
public final class H implements K {

    /* renamed from: a, reason: collision with root package name */
    public final TransactionResultLiveData f21662a;

    /* renamed from: b, reason: collision with root package name */
    public final com.oppwa.mobile.connect.checkout.dialog.C f21663b;

    /* renamed from: c, reason: collision with root package name */
    public int f21664c = -1;

    public H(TransactionResultLiveData transactionResultLiveData, com.oppwa.mobile.connect.checkout.dialog.C c2) {
        this.f21662a = transactionResultLiveData;
        this.f21663b = c2;
    }

    @Override // androidx.lifecycle.K
    public final void a(Object obj) {
        int i10 = this.f21664c;
        TransactionResultLiveData transactionResultLiveData = this.f21662a;
        if (i10 != transactionResultLiveData.getVersion()) {
            this.f21664c = transactionResultLiveData.getVersion();
            this.f21663b.a(obj);
        }
    }
}
